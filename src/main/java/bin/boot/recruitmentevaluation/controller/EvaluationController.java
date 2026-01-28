package bin.boot.recruitmentevaluation.controller;

import bin.boot.recruitmentevaluation.dto.EvaluationDto;
import bin.boot.recruitmentevaluation.entity.Evaluation;
import bin.boot.recruitmentevaluation.service.EvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/evaluation")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class EvaluationController {

    private final EvaluationService evaluationService;

    // 1. 목록 조회
    @GetMapping("/list")
    public List<Evaluation> list() {
        return evaluationService.getAllEvaluations();
    }

    // 2. 등록
    @PostMapping("/create")
    public Evaluation create(@RequestBody EvaluationDto dto) {
        return evaluationService.createEvaluation(dto);
    }

    // 3. 수정
    @PutMapping("/update/{id}")
    public Evaluation update(@PathVariable Long id, @RequestBody EvaluationDto dto) {
        return evaluationService.updateEvaluation(id, dto);
    }

    // 4. 삭제
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        evaluationService.deleteEvaluation(id);
    }

    // 5. 상세 점수 저장
    @PostMapping("/{id}/score-details")
    public String saveDetails(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        evaluationService.saveScoreDetails(id, (List<Map<String, Object>>) payload.get("details"));
        return "상세 점수가 저장되었습니다.";
    }

    // 6. 동료 평가 저장
    @PostMapping("/{id}/peer-review")
    public String savePeerReview(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        evaluationService.savePeerReview(id, payload);
        return "동료 평가가 등록되었습니다.";
    }

    // 7. 최종 집계 및 AI 리포트 생성
    @PostMapping("/{id}/finalize")
    public Evaluation finalizeEvaluation(@PathVariable Long id) {
        return evaluationService.conductFinalAnalysis(id);
    }

    // [수정됨] 8. 상세 조회 (Service를 통해 가져옵니다!)
    @GetMapping("/{id}")
    public Evaluation getEvaluationById(@PathVariable Long id) {
        return evaluationService.getEvaluationById(id);
    }
}