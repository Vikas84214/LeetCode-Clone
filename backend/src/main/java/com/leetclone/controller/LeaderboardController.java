
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/LeaderboardController.java --file-text "package com.leetclone.controller;

import com.leetclone.entity.User;
import com.leetclone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(\"/api/leaderboard\")
@RequiredArgsConstructor
public class LeaderboardController {

    private final UserRepository userRepository;

    @GetMapping
    public List<Map<String, Object>> global() {
        return userRepository.findTop50ByOrderByRatingDesc().stream()
                .map(u -> {
                    Map<String, Object> m = new java.util.HashMap<>();
                    m.put(\"username\", u.getUsername());
                    m.put(\"rating\", u.getRating());
                    m.put(\"totalSolved\", u.getTotalSolved());
                    return m;
                })
                .toList();
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/LeaderboardController.java