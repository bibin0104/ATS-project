package bin.boot.recruitmentevaluation.repository;

import bin.boot.recruitmentevaluation.entity.Collaboration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollaborationRepository extends JpaRepository<Collaboration, Long> {
}