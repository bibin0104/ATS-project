package bin.boot.recruitmentevaluation.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EvaluationDto {
    // ▼▼▼ [변경] 담당자 분리 ▼▼▼
    private String docEvaluator;
    private String intEvaluator;

    private String applicantName;
    private String currentStage;
    private String finalResult;
    private String comment;

    private String phoneNumber;
    private String email;
    private String techStack;
    private String portfolioUrl;
    private String resumeContent;

    private Integer documentScore;
    private Integer interviewScore;
    private Double averagePeerScore;
    private Integer totalScore;
}