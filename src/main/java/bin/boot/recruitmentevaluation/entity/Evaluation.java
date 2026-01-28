package bin.boot.recruitmentevaluation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore; // 1. 이 줄이 꼭 있어야 합니다!
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Evaluation {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 담당자 정보
    private String docEvaluator;
    private String intEvaluator;

    private String applicantName;
    private String currentStage;
    private String finalResult;

    private String phoneNumber;
    private String email;
    private String techStack;
    private String portfolioUrl;
    @Column(length = 4000)
    private String resumeContent;

    private Integer documentScore = 0;
    private Integer interviewScore = 0;
    private Double averagePeerScore = 0.0;
    private Integer totalScore = 0;

    // [추가] AI 요약 내용을 저장할 공간
    @Column(length = 2000) // 글자가 길 수 있으니 넉넉하게!
    private String aiSummary;

    @CreationTimestamp
    private LocalDateTime createdAt;


    @OneToMany(mappedBy = "evaluation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EvaluationDetail> details = new ArrayList<>();

    @OneToMany(mappedBy = "evaluation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PeerReview> peerReviews = new ArrayList<>();

    @OneToMany(mappedBy = "evaluation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EvaluationComment> comments = new ArrayList<>();
}