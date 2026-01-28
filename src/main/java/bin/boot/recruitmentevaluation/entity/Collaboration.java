package bin.boot.recruitmentevaluation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor
public class Collaboration {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 어떤 지원자에 대한 협업 요청인지 연결
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluation_id")
    @JsonIgnore // 무한 참조 방지
    private Evaluation evaluation;

    private String requesterName; // 요청자 (예: 김면접관)
    private String assigneeName;  // 담당자 (예: 이팀장)
    private String content;       // 요청 내용 (예: 포트폴리오 다시 봐주세요)
    private String status;        // 상태 (REQUESTED, COMPLETED 등)

    private LocalDateTime createdAt = LocalDateTime.now();
}