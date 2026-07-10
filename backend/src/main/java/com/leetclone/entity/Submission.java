
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/Submission.java --file-text "package com.leetclone.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = \"submissions\")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Submission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = \"user_id\", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = \"problem_id\", nullable = false)
    private Problem problem;

    @Column(nullable = false)
    private String language;

    @Column(columnDefinition = \"TEXT\", nullable = false)
    private String code;

    @Column(nullable = false)
    private String status; // ACCEPTED, WRONG_ANSWER, TIME_LIMIT, RUNTIME_ERROR, COMPILE_ERROR

    @Column(name = \"passed_tests\")
    private Integer passedTests = 0;

    @Column(name = \"total_tests\")
    private Integer totalTests = 0;

    @Column(name = \"runtime_ms\")
    private Integer runtimeMs;

    @Column(name = \"memory_kb\")
    private Integer memoryKb;

    @Column(columnDefinition = \"TEXT\")
    private String output;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = \"contest_id\")
    private Contest contest;

    @Column(name = \"created_at\")
    private Instant createdAt = Instant.now();
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/Submission.java