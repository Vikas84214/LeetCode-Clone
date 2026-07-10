
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/ProblemController.java --file-text "package com.leetclone.controller;

import com.leetclone.entity.Problem;
import com.leetclone.entity.TestCase;
import com.leetclone.repository.ProblemRepository;
import com.leetclone.repository.TestCaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(\"/api/problems\")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemRepository problemRepository;
    private final TestCaseRepository testCaseRepository;

    @GetMapping
    public List<Map<String, Object>> list() {
        return problemRepository.findAll().stream().map(p -> {
            Map<String, Object> m = new HashMap<>();
            m.put(\"id\", p.getId());
            m.put(\"title\", p.getTitle());
            m.put(\"difficulty\", p.getDifficulty());
            m.put(\"tags\", p.getTags());
            return m;
        }).toList();
    }

    @GetMapping(\"/{id}\")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return problemRepository.findById(id).<ResponseEntity<?>>map(p -> {
            List<TestCase> samples = testCaseRepository.findByProblem_IdAndIsSample(id, true);
            Map<String, Object> m = new HashMap<>();
            m.put(\"id\", p.getId());
            m.put(\"title\", p.getTitle());
            m.put(\"description\", p.getDescription());
            m.put(\"difficulty\", p.getDifficulty());
            m.put(\"tags\", p.getTags());
            m.put(\"timeLimitMs\", p.getTimeLimitMs());
            m.put(\"memoryLimitKb\", p.getMemoryLimitKb());
            m.put(\"starterCodePython\", p.getStarterCodePython());
            m.put(\"starterCodeJava\", p.getStarterCodeJava());
            m.put(\"starterCodeCpp\", p.getStarterCodeCpp());
            m.put(\"starterCodeJs\", p.getStarterCodeJs());
            m.put(\"sampleTests\", samples.stream().map(t -> Map.of(
                    \"input\", t.getInput() == null ? \"\" : t.getInput(),
                    \"expectedOutput\", t.getExpectedOutput() == null ? \"\" : t.getExpectedOutput()
            )).toList());
            return ResponseEntity.ok(m);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/ProblemController.java