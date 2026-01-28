package bin.boot.recruitmentevaluation.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class EvaluationCriteria {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;      // 항목 이름 (예: 성실성)
    private String stage;     // 단계 (서류 / 인터뷰)
    private int maxScore;     // 최대 점수 (예: 5)

    public EvaluationCriteria(String name, String stage, int maxScore) {
        this.name = name;
        this.stage = stage;
        this.maxScore = maxScore;
    }
}