package bin.boot.recruitmentevaluation.repository;

import bin.boot.recruitmentevaluation.entity.EvaluationCriteria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluationCriteriaRepository extends JpaRepository<EvaluationCriteria, Long> {
    // "단계(stage)"가 일치하는 항목들만 찾아줘!
    List<EvaluationCriteria> findAllByStage(String stage);
}