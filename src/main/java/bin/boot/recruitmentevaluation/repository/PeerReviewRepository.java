package bin.boot.recruitmentevaluation.repository;

import bin.boot.recruitmentevaluation.entity.PeerReview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeerReviewRepository extends JpaRepository<PeerReview, Long> {
}