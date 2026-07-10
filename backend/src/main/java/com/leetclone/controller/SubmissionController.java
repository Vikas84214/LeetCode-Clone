
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/SubmissionController.java --file-text "package com.leetclone.controller;

import com.leetclone.dto.RunRequest;
import com.leetclone.dto.SubmissionRequest;
import com.leetclone.entity.Submission;
import com.leetclone.entity.User;
import com.leetclone.repository.SubmissionRepository;
import com.leetclone.service.Judge0Service;
import com.leetclone.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(\"/api\")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;
    private final Judge0Service judge0Service;
    private final SubmissionRepository submissionRepository;

    @PostMapping(\"/run\")
    public ResponseEntity<?> run(@RequestBody RunRequest req) {
        Map<String, Object> result = judge0Service.execute(req.getLanguage(), req.getCode(), req.getStdin());
        return ResponseEntity.ok(result);
    }

    @PostMapping(\"/submissions\")
    public ResponseEntity<?> submit(@AuthenticationPrincipal User user, @RequestBody SubmissionRequest req) {
        if (user == null) return ResponseEntity.status(401).body(Map.of(\"error\", \"Unauthorized\"));
        Submission s = submissionService.submit(user, req);
        return ResponseEntity.ok(toMap(s));
    }

    @GetMapping(\"/submissions/me\")
    public List<Map<String, Object>> mySubmissions(@AuthenticationPrincipal User user) {
        if (user == null) return List.of();
        return submissionRepository.findTop50ByUser_IdOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toMap).toList();
    }

    @GetMapping(\"/submissions/problem/{problemId}\")
    public List<Map<String, Object>> byProblem(@PathVariable Long problemId) {
        return submissionRepository.findTop50ByProblem_IdOrderByCreatedAtDesc(problemId)
                .stream().map(this::toMap).toList();
    }

    private Map<String, Object> toMap(Submission s) {
        Map<String, Object> m = new HashMap<>();
        m.put(\"id\", s.getId());
        m.put(\"problemId\", s.getProblem().getId());
        m.put(\"problemTitle\", s.getProblem().getTitle());
        m.put(\"username\", s.getUser().getUsername());
        m.put(\"language\", s.getLanguage());
        m.put(\"status\", s.getStatus());
        m.put(\"passedTests\", s.getPassedTests());
        m.put(\"totalTests\", s.getTotalTests());
        m.put(\"runtimeMs\", s.getRuntimeMs());
        m.put(\"memoryKb\", s.getMemoryKb());
        m.put(\"output\", s.getOutput());
        m.put(\"code\", s.getCode());
        m.put(\"createdAt\", s.getCreatedAt());
        return m;
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/SubmissionController.java