
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/Problem.java --file-text "package com.leetclone.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = \"problems\")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Problem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = \"TEXT\")
    private String description;

    @Column(nullable = false)
    private String difficulty; // EASY, MEDIUM, HARD

    @Column(columnDefinition = \"TEXT\")
    private String tags; // comma-separated

    @Column(name = \"time_limit_ms\")
    private Integer timeLimitMs = 2000;

    @Column(name = \"memory_limit_kb\")
    private Integer memoryLimitKb = 256000;

    @Column(name = \"starter_code_python\", columnDefinition = \"TEXT\")
    private String starterCodePython;

    @Column(name = \"starter_code_java\", columnDefinition = \"TEXT\")
    private String starterCodeJava;

    @Column(name = \"starter_code_cpp\", columnDefinition = \"TEXT\")
    private String starterCodeCpp;

    @Column(name = \"starter_code_js\", columnDefinition = \"TEXT\")
    private String starterCodeJs;

    @Column(name = \"created_at\")
    private Instant createdAt = Instant.now();

    @OneToMany(mappedBy = \"problem\", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestCase> testCases = new ArrayList<>();
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/Problem.java