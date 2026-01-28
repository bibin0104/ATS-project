package bin.boot.recruitmentevaluation.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
public class AiService {

    private final RestClient restClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AiService() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000);
        factory.setReadTimeout(300000);    // 5분
        // factory.setProxy(java.net.Proxy.NO_PROXY);

        this.restClient = RestClient.builder()
                .requestFactory(factory)
                .build();
    }

    public String generateFinalReport(String evaluationData) {

        // [수정된 프롬프트]
        // 1. "Here is..." 같은 영어 멘트 금지 명령 추가
        // 2. "최종 결과 추천" 섹션 삭제 (요약만 남김)
        String prompt = """
                당신은 인사 담당자입니다. 아래 지원자 데이터를 보고 동료 평가를 요약해주세요.
                
                [지원자 데이터]
                %s
                
                [지시사항]
                1. 동료 평가 내용을 종합하여 핵심 내용을 3줄로 요약할 것.
                2. 'Here is...' 같은 서론이나 인삿말을 절대 쓰지 말 것.
                3. 오직 아래 [출력 양식]에 맞춰서 한국어로 답변할 것.
                
                [출력 양식]
                === 동료 평가 요약 ===
                (여기에 요약 작성)
                """.formatted(evaluationData);

        Map<String, Object> requestBody = Map.of(
                "model", "gemma2:2b",
                "prompt", prompt,
                "stream", false,
                "keep_alive", -1,
                "options", Map.of(
                        "num_ctx", 2048
                )
        );

        try {
            String response = restClient.post()
                    .uri("http://127.0.0.1:11434/api/generate")
                    .body(requestBody)
                    .exchange((request, res) -> {
                        return new String(res.getBody().readAllBytes(), StandardCharsets.UTF_8);
                    });

            JsonNode jsonNode = objectMapper.readTree(response);
            return jsonNode.get("response").asText();

        } catch (Exception e) {
            e.printStackTrace();
            return "AI 분석 실패: " + e.getMessage();
        }
    }
}