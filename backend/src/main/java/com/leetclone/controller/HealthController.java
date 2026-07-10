
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/HealthController.java --file-text "package com.leetclone.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(\"/api\")
public class HealthController {
    @GetMapping(\"/health\")
    public Map<String, Object> health() {
        return Map.of(\"status\", \"ok\", \"service\", \"leetcode-clone-backend\");
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/HealthController.java