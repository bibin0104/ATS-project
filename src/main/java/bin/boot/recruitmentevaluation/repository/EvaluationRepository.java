package bin.boot.recruitmentevaluation.repository;

import bin.boot.recruitmentevaluation.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // 리스트 기능을 쓰기 위해 추가됨

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {

    // 1. 이름으로 검색하는 기능 ("김철수" 검색하면 김철수 서류 다 가져와!)
    List<Evaluation> findByApplicantNameContaining(String keyword);

    // 2. 진행 단계로 검색하는 기능 ("면접" 단계인 사람만 다 가져와!)
    List<Evaluation> findByCurrentStage(String stage);
}