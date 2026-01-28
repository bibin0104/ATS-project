package bin.boot.recruitmentevaluation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class PeerReview {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reviewerName;
    private String department;
    private int score;

    @Column(name = "comment_text") // DB 컬럼명 매핑
    private String comment;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluation_id")
    private Evaluation evaluation;

    // ▼▼▼ [필수 생성자 추가] ▼▼▼
    public PeerReview(String reviewerName, String department, int score, String comment) {
        this.reviewerName = reviewerName;
        this.department = department;
        this.score = score;
        this.comment = comment;
    }
}