Now the services (Judge0 client, AI review, Auth, Submission) and controllers:
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/service/Judge0Service.java --file-text "package com.leetclone.service;

import com.leetclone.util.LanguageMap;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class Judge0Service {

    @Value(\"${app.judge0.url}\")
    private String judge0Url;

    public Map<String, Object> execute(String language, String sourceCode, String stdin) {
        WebClient client = WebClient.builder().baseUrl(judge0Url).build();

        Map<String, Object> body = new HashMap<>();
        body.put(\"language_id\", LanguageMap.getId(language));
        body.put(\"source_code\", encode(sourceCode));
        body.put(\"stdin\", encode(stdin == null ? \"\" : stdin));

        try {
            @SuppressWarnings(\"unchecked\")
            Map<String, Object> resp = client.post()
                    .uri(uriBuilder -> uriBuilder.path(\"/submissions\")
                            .queryParam(\"base64_encoded\", \"true\")
                            .queryParam(\"wait\", \"true\")
                            .build())
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (resp == null) return Map.of(\"status\", Map.of(\"description\", \"No response\"));
            return decodeResponse(resp);
        } catch (Exception e) {
            Map<String, Object> err = new HashMap<>();
            err.put(\"status\", Map.of(\"description\", \"Judge0 error: \" + e.getMessage()));
            err.put(\"stdout\", null);
            err.put(\"stderr\", e.getMessage());
            return err;
        }
    }

    private String encode(String s) {
        return Base64.getEncoder().encodeToString(s.getBytes());
    }

    private String decode(Object v) {
        if (v == null) return null;
        try {
            return new String(Base64.getDecoder().decode(v.toString()));
        } catch (Exception e) {
            return v.toString();
        }
    }

    private Map<String, Object> decodeResponse(Map<String, Object> resp) {
        Map<String, Object> out = new HashMap<>(resp);
        if (resp.get(\"stdout\") != null) out.put(\"stdout\", decode(resp.get(\"stdout\")));
        if (resp.get(\"stderr\") != null) out.put(\"stderr\", decode(resp.get(\"stderr\")));
        if (resp.get(\"compile_output\") != null) out.put(\"compile_output\", decode(resp.get(\"compile_output\")));
        if (resp.get(\"message\") != null) out.put(\"message\", decode(resp.get(\"message\")));
        return out;
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/service/Judge0Service.java