package bin.boot.recruitmentevaluation.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class EvaluationScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // score_id

    // Evaluation 테이블과 연결 (N:1 관계)
    @ManyToOne
    @JoinColumn(name = "evaluation_id")
    private Evaluation evaluation;

    // Criteria 테이블과 연결 (N:1 관계)
    @ManyToOne
    @JoinColumn(name = "criteria_id")
    private EvaluationCriteria criteria;

    private Integer score; // 실제 점수
}
