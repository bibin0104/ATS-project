package bin.boot.recruitmentevaluation.service;

import bin.boot.recruitmentevaluation.dto.EvaluationDto;
import bin.boot.recruitmentevaluation.entity.*;
import bin.boot.recruitmentevaluation.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final EvaluationCriteriaRepository criteriaRepository;
    private final AiService aiService;

    // 전체 목록 조회
    public List<Evaluation> getAllEvaluations() { return evaluationRepository.findAll(); }

    // [추가된 기능] ID로 한 명 조회하기 (이게 없어서 404가 떴던 겁니다!)
    public Evaluation getEvaluationById(Long id) {
        return evaluationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 지원자가 없습니다."));
    }

    // 등록
    public Evaluation createEvaluation(EvaluationDto dto) {
        Evaluation evaluation = new Evaluation();
        updateEvaluationData(evaluation, dto);

        evaluation.setFinalResult("HOLD");
        evaluation.setDocumentScore(0);
        evaluation.setInterviewScore(0);
        evaluation.setAveragePeerScore(0.0);
        evaluation.setTotalScore(0);
        evaluation.setCurrentStage(dto.getCurrentStage() != null ? dto.getCurrentStage() : "서류");

        if (dto.getComment() != null && !dto.getComment().isEmpty()) {
            EvaluationComment comment = new EvaluationComment(dto.getComment());
            comment.setEvaluation(evaluation);
            evaluation.getComments().add(comment);
        }
        return evaluationRepository.save(evaluation);
    }

    // [핵심] 최종 집계 및 AI 분석
    public Evaluation conductFinalAnalysis(Long id) {
        Evaluation eval = evaluationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("지원자가 없습니다."));

        // 1. 동료 평가 멘트 수집
        String peerComments = eval.getPeerReviews().stream()
                .map(r -> "- " + r.getComment() + " (점수: " + r.getScore() + ")")
                .collect(Collectors.joining("\n"));

        if (peerComments.isEmpty()) peerComments = "동료 평가 코멘트 없음";

        // 2. AI 데이터 준비
        String dataForAi = String.format("""
                - 지원자: %s
                - 서류 점수: %d점
                - 인터뷰 점수: %d점
                - 동료 평가 평균: %.1f점
                
                [동료 평가 코멘트 목록]
                %s
                """,
                eval.getApplicantName(),
                eval.getDocumentScore(),
                eval.getInterviewScore(),
                eval.getAveragePeerScore(),
                peerComments
        );

        // 3. AI 분석 요청
        String aiReport = aiService.generateFinalReport(dataForAi);

        // 4. 결과 저장
        eval.setAiSummary(aiReport);

        return evaluationRepository.save(eval);
    }

    public Evaluation updateEvaluation(Long id, EvaluationDto dto) {
        Evaluation evaluation = evaluationRepository.findById(id).orElseThrow();
        updateEvaluationData(evaluation, dto);
        recalculateTotal(evaluation);
        return evaluationRepository.save(evaluation);
    }

    public void deleteEvaluation(Long id) { evaluationRepository.deleteById(id); }

    public void saveScoreDetails(Long evaluationId, List<Map<String, Object>> detailsData) {
        Evaluation evaluation = evaluationRepository.findById(evaluationId).orElseThrow();
        evaluation.getDetails().clear();
        int sum = 0;
        for (Map<String, Object> data : detailsData) {
            Long criteriaId = Long.valueOf(String.valueOf(data.get("criteriaId")));
            int score = Integer.parseInt(String.valueOf(data.get("score")));
            EvaluationCriteria criteria = criteriaRepository.findById(criteriaId).orElse(null);
            if(criteria != null) {
                evaluation.getDetails().add(new EvaluationDetail(evaluation, criteria, score));
                sum += score;
            }
        }
        if("서류".equals(evaluation.getCurrentStage())) evaluation.setDocumentScore(sum);
        else if("인터뷰".equals(evaluation.getCurrentStage())) evaluation.setInterviewScore(sum);
        recalculateTotal(evaluation);
        evaluationRepository.save(evaluation);
    }

    public void savePeerReview(Long evaluationId, Map<String, Object> payload) {
        Evaluation evaluation = evaluationRepository.findById(evaluationId).orElseThrow();
        String reviewer = (String) payload.get("reviewerName");
        String dept = (String) payload.get("department");
        int score = Integer.parseInt(String.valueOf(payload.get("score")));
        String comment = (String) payload.get("comment");

        PeerReview review = new PeerReview(reviewer, dept, score, comment);
        review.setEvaluation(evaluation);
        evaluation.getPeerReviews().add(review);

        double avg = evaluation.getPeerReviews().stream().mapToInt(PeerReview::getScore).average().orElse(0.0);
        avg = Math.round(avg * 10) / 10.0;
        evaluation.setAveragePeerScore(avg);

        recalculateTotal(evaluation);
        evaluationRepository.save(evaluation);
    }

    private void recalculateTotal(Evaluation evaluation) {
        int doc = evaluation.getDocumentScore() != null ? evaluation.getDocumentScore() : 0;
        int inter = evaluation.getInterviewScore() != null ? evaluation.getInterviewScore() : 0;
        double peer = evaluation.getAveragePeerScore() != null ? evaluation.getAveragePeerScore() : 0;
        evaluation.setTotalScore(doc + inter + (int)peer);
    }

    private void updateEvaluationData(Evaluation eval, EvaluationDto dto) {
        if(dto.getDocEvaluator() != null) eval.setDocEvaluator(dto.getDocEvaluator());
        if(dto.getIntEvaluator() != null) eval.setIntEvaluator(dto.getIntEvaluator());
        if(dto.getApplicantName() != null) eval.setApplicantName(dto.getApplicantName());
        if(dto.getCurrentStage() != null) eval.setCurrentStage(dto.getCurrentStage());
        if(dto.getFinalResult() != null) eval.setFinalResult(dto.getFinalResult());
        if(dto.getPhoneNumber() != null) eval.setPhoneNumber(dto.getPhoneNumber());
        if(dto.getEmail() != null) eval.setEmail(dto.getEmail());
        if(dto.getTechStack() != null) eval.setTechStack(dto.getTechStack());
        if(dto.getPortfolioUrl() != null) eval.setPortfolioUrl(dto.getPortfolioUrl());
        if(dto.getResumeContent() != null) eval.setResumeContent(dto.getResumeContent());
    }
}