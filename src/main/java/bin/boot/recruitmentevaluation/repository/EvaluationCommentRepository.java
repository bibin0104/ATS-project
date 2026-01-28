package bin.boot.recruitmentevaluation.repository;

import bin.boot.recruitmentevaluation.entity.EvaluationComment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluationCommentRepository extends JpaRepository<EvaluationComment, Long> {
}
