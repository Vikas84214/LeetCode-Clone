
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/ContestController.java --file-text "package com.leetclone.controller;

import com.leetclone.entity.Contest;
import com.leetclone.entity.Problem;
import com.leetclone.entity.Submission;
import com.leetclone.repository.ContestRepository;
import com.leetclone.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping(\"/api/contests\")
@RequiredArgsConstructor
public class ContestController {

    private final ContestRepository contestRepository;
    private final SubmissionRepository submissionRepository;

    @GetMapping
    public List<Map<String, Object>> list() {
        return contestRepository.findAll().stream().map(this::toSummary).toList();
    }

    @GetMapping(\"/{id}\")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return contestRepository.findById(id).<ResponseEntity<?>>map(c -> {
            Map<String, Object> m = new HashMap<>(toSummary(c));
            m.put(\"problems\", c.getProblems().stream().map(p -> Map.of(
                    \"id\", p.getId(),
                    \"title\", p.getTitle(),
                    \"difficulty\", p.getDifficulty()
            )).toList());
            return ResponseEntity.ok(m);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(\"/{id}/leaderboard\")
    public List<Map<String, Object>> contestLeaderboard(@PathVariable Long id) {
        List<Submission> subs = submissionRepository.findByContest_IdOrderByCreatedAtDesc(id);
        // group by user, count distinct accepted problems
        Map<String, Set<Long>> solved = new HashMap<>();
        Map<String, Integer> subsCount = new HashMap<>();
        for (Submission s : subs) {
            String u = s.getUser().getUsername();
            subsCount.merge(u, 1, Integer::sum);
            if (\"ACCEPTED\".equals(s.getStatus())) {
                solved.computeIfAbsent(u, k -> new HashSet<>()).add(s.getProblem().getId());
            }
        }
        return solved.entrySet().stream()
                .map(e -> {
                    Map<String, Object> row = new HashMap<>();
                    row.put(\"username\", e.getKey());
                    row.put(\"solved\", e.getValue().size());
                    row.put(\"submissions\", subsCount.getOrDefault(e.getKey(), 0));
                    return row;
                })
                .sorted((a, b) -> Integer.compare((int) b.get(\"solved\"), (int) a.get(\"solved\")))
                .collect(Collectors.toList());
    }

    private Map<String, Object> toSummary(Contest c) {
        Map<String, Object> m = new HashMap<>();
        m.put(\"id\", c.getId());
        m.put(\"title\", c.getTitle());
        m.put(\"description\", c.getDescription());
        m.put(\"startTime\", c.getStartTime());
        m.put(\"endTime\", c.getEndTime());
        m.put(\"problemCount\", c.getProblems() == null ? 0 : c.getProblems().size());
        return m;
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/ContestController.java