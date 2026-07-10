
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/service/AiReviewService.java --file-text "package com.leetclone.service;

import com.leetclone.dto.AiReviewRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class AiReviewService {

    @Value(\"${app.openai.api-key}\")
    private String apiKey;

    @Value(\"${app.openai.model}\")
    private String model;

    public String review(AiReviewRequest req) {
        if (apiKey == null || apiKey.isBlank()) {
            return \"AI review disabled. Set OPENAI_API_KEY in backend .env to enable AI-powered code review.\";
        }

        String systemPrompt = \"You are an expert software engineer performing a code review for a competitive programming problem. \" +
                \"Provide concise, actionable feedback covering: correctness, time & space complexity (Big-O), potential edge cases, \" +
                \"code style, and 1-2 concrete suggestions to improve. Use markdown with clear sections.\";

        String userPrompt = \"Problem: \" + safe(req.getProblemTitle()) + \"\n\n\" +
                \"Description:\n\" + safe(req.getProblemDescription()) + \"\n\n\" +
                \"Language: \" + safe(req.getLanguage()) + \"\n\n\" +
                \"Code:\n```\" + safe(req.getLanguage()) + \"\n\" + safe(req.getCode()) + \"\n```\n\n\" +
                \"Please review the above code.\";

        Map<String, Object> body = Map.of(
                \"model\", model,
                \"messages\", List.of(
                        Map.of(\"role\", \"system\", \"content\", systemPrompt),
                        Map.of(\"role\", \"user\", \"content\", userPrompt)
                ),
                \"temperature\", 0.3
        );

        try {
            WebClient client = WebClient.builder()
                    .baseUrl(\"https://api.openai.com/v1\")
                    .defaultHeader(\"Authorization\", \"Bearer \" + apiKey)
                    .build();

            @SuppressWarnings(\"unchecked\")
            Map<String, Object> resp = client.post()
                    .uri(\"/chat/completions\")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (resp == null) return \"No response from AI provider.\";
            @SuppressWarnings(\"unchecked\")
            List<Map<String, Object>> choices = (List<Map<String, Object>>) resp.get(\"choices\");
            if (choices == null || choices.isEmpty()) return \"AI returned no output.\";
            @SuppressWarnings(\"unchecked\")
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get(\"message\");
            return String.valueOf(message.get(\"content\"));
        } catch (Exception e) {
            return \"AI review failed: \" + e.getMessage();
        }
    }

    private String safe(String s) { return s == null ? \"\" : s; }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/service/AiReviewService.java