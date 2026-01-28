package bin.boot.recruitmentevaluation.repository;
import bin.boot.recruitmentevaluation.entity.EvaluationScore;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluationScoreRepository extends JpaRepository<EvaluationScore, Long> {
}
