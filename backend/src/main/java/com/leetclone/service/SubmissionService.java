
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/service/SubmissionService.java --file-text "package com.leetclone.service;

import com.leetclone.dto.SubmissionRequest;
import com.leetclone.entity.*;
import com.leetclone.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final ProblemRepository problemRepository;
    private final TestCaseRepository testCaseRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;
    private final Judge0Service judge0Service;

    @Transactional
    public Submission submit(User user, SubmissionRequest req) {
        Problem problem = problemRepository.findById(req.getProblemId())
                .orElseThrow(() -> new RuntimeException(\"Problem not found\"));

        List<TestCase> tests = testCaseRepository.findByProblem_Id(problem.getId());

        int passed = 0;
        int total = tests.size();
        int maxRuntimeMs = 0;
        int maxMemoryKb = 0;
        String finalStatus = \"ACCEPTED\";
        StringBuilder outputBuf = new StringBuilder();

        if (tests.isEmpty()) {
            // no test cases; just run once with empty stdin
            Map<String, Object> r = judge0Service.execute(req.getLanguage(), req.getCode(), \"\");
            finalStatus = mapStatus(r);
            outputBuf.append(String.valueOf(r.get(\"stdout\")));
        } else {
            for (TestCase tc : tests) {
                Map<String, Object> r = judge0Service.execute(req.getLanguage(), req.getCode(), tc.getInput());
                String status = mapStatus(r);
                String actual = trim(String.valueOf(r.getOrDefault(\"stdout\", \"\")));
                String expected = trim(tc.getExpectedOutput());

                Object timeObj = r.get(\"time\");
                Object memObj = r.get(\"memory\");
                if (timeObj != null) {
                    try { maxRuntimeMs = Math.max(maxRuntimeMs, (int)(Double.parseDouble(timeObj.toString()) * 1000)); } catch (Exception ignored) {}
                }
                if (memObj != null) {
                    try { maxMemoryKb = Math.max(maxMemoryKb, Integer.parseInt(memObj.toString())); } catch (Exception ignored) {}
                }

                if (!\"ACCEPTED\".equals(status)) {
                    finalStatus = status;
                    outputBuf.append(\"Test \").append(passed + 1).append(\": \").append(status).append(\"\n\");
                    if (r.get(\"stderr\") != null) outputBuf.append(r.get(\"stderr\")).append(\"\n\");
                    if (r.get(\"compile_output\") != null) outputBuf.append(r.get(\"compile_output\")).append(\"\n\");
                    break;
                }
                if (!actual.equals(expected)) {
                    finalStatus = \"WRONG_ANSWER\";
                    outputBuf.append(\"Test \").append(passed + 1).append(\": Wrong Answer\n\");
                    outputBuf.append(\"Expected: \").append(expected).append(\"\n\");
                    outputBuf.append(\"Got: \").append(actual).append(\"\n\");
                    break;
                }
                passed++;
            }
        }

        Contest contest = null;
        if (req.getContestId() != null) {
            contest = contestRepository.findById(req.getContestId()).orElse(null);
        }

        Submission sub = Submission.builder()
                .user(user)
                .problem(problem)
                .language(req.getLanguage())
                .code(req.getCode())
                .status(finalStatus)
                .passedTests(passed)
                .totalTests(total)
                .runtimeMs(maxRuntimeMs)
                .memoryKb(maxMemoryKb)
                .output(outputBuf.toString())
                .contest(contest)
                .build();
        sub = submissionRepository.save(sub);

        // Update user stats on accepted (simple: increment; not deduping)
        if (\"ACCEPTED\".equals(finalStatus)) {
            user.setTotalSolved(user.getTotalSolved() + 1);
            user.setRating(user.getRating() + 10);
            userRepository.save(user);
        }
        return sub;
    }

    private String mapStatus(Map<String, Object> r) {
        Object statusObj = r.get(\"status\");
        if (statusObj instanceof Map<?, ?> m) {
            Object id = m.get(\"id\");
            Object desc = m.get(\"description\");
            String d = desc == null ? \"\" : desc.toString();
            if (\"3\".equals(String.valueOf(id)) || \"Accepted\".equalsIgnoreCase(d)) return \"ACCEPTED\";
            if (d.toLowerCase().contains(\"time\")) return \"TIME_LIMIT\";
            if (d.toLowerCase().contains(\"compil\")) return \"COMPILE_ERROR\";
            if (d.toLowerCase().contains(\"runtime\")) return \"RUNTIME_ERROR\";
            if (d.toLowerCase().contains(\"wrong\")) return \"WRONG_ANSWER\";
            return d.toUpperCase().replace(' ', '_');
        }
        return \"UNKNOWN\";
    }

    private String trim(String s) { return s == null ? \"\" : s.trim(); }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/service/SubmissionService.java