
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/TestCase.java --file-text "package com.leetclone.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = \"test_cases\")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class TestCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = \"problem_id\", nullable = false)
    @JsonIgnore
    private Problem problem;

    @Column(columnDefinition = \"TEXT\")
    private String input;

    @Column(name = \"expected_output\", columnDefinition = \"TEXT\")
    private String expectedOutput;

    @Column(name = \"is_sample\")
    private Boolean isSample = false;
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/TestCase.java