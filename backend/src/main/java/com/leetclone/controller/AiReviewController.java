
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/AiReviewController.java --file-text "package com.leetclone.controller;

import com.leetclone.dto.AiReviewRequest;
import com.leetclone.service.AiReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(\"/api/ai\")
@RequiredArgsConstructor
public class AiReviewController {

    private final AiReviewService aiReviewService;

    @PostMapping(\"/review\")
    public Map<String, Object> review(@RequestBody AiReviewRequest req) {
        String content = aiReviewService.review(req);
        return Map.of(\"review\", content);
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/AiReviewController.java