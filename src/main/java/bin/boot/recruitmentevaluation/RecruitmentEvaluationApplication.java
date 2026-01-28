package bin.boot.recruitmentevaluation;

import bin.boot.recruitmentevaluation.entity.EvaluationCriteria;
import bin.boot.recruitmentevaluation.repository.EvaluationCriteriaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RecruitmentEvaluationApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecruitmentEvaluationApplication.class, args);
    }

    // 서버가 켜질 때 초기 데이터를 자동으로 넣어주는 설정
    @Bean
    public CommandLineRunner initData(EvaluationCriteriaRepository repository) {
        return args -> {
            // 데이터가 하나도 없을 때만 실행 (중복 생성 방지)
            if (repository.count() == 0) {

                // 1. [서류 전형] 평가 기준 (총 20점: 5점 x 4개)
                repository.save(new EvaluationCriteria("학력/전공 적합성", "서류", 5));
                repository.save(new EvaluationCriteria("경력 기술서 분석", "서류", 5));
                repository.save(new EvaluationCriteria("자격증 및 어학 능력", "서류", 5));
                repository.save(new EvaluationCriteria("자기소개서 충실도", "서류", 5));

                // 2. [인터뷰 전형] 평가 기준 (총 20점: 5점 x 4개)
                repository.save(new EvaluationCriteria("직무 전문성/이해도", "인터뷰", 5));
                repository.save(new EvaluationCriteria("문제 해결 능력", "인터뷰", 5));
                repository.save(new EvaluationCriteria("의사소통 및 협업 태도", "인터뷰", 5));
                repository.save(new EvaluationCriteria("조직 문화 적합성", "인터뷰", 5));

                System.out.println("✅ [초기 설정 완료] 평가 기준 항목(서류4/면접4)이 생성되었습니다.");
            }
        };
    }
}
