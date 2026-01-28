package bin.boot.recruitmentevaluation.controller;

import bin.boot.recruitmentevaluation.entity.EvaluationCriteria;
import bin.boot.recruitmentevaluation.repository.EvaluationCriteriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/criteria") // 여기로 오세요!
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") // 리액트 접속 허용
public class EvaluationCriteriaController {

    private final EvaluationCriteriaRepository repository;

    // 예: http://localhost:8080/criteria/서류 -> 서류 평가 항목들 리턴
    @GetMapping("/{stage}")
    public List<EvaluationCriteria> getCriteriaByStage(@PathVariable String stage) {
        return repository.findAllByStage(stage);
    }
}