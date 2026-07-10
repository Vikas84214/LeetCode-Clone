
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/Contest.java --file-text "package com.leetclone.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = \"contests\")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Contest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = \"TEXT\")
    private String description;

    @Column(name = \"start_time\", nullable = false)
    private Instant startTime;

    @Column(name = \"end_time\", nullable = false)
    private Instant endTime;

    @ManyToMany
    @JoinTable(
        name = \"contest_problems\",
        joinColumns = @JoinColumn(name = \"contest_id\"),
        inverseJoinColumns = @JoinColumn(name = \"problem_id\")
    )
    private Set<Problem> problems = new HashSet<>();

    @Column(name = \"created_at\")
    private Instant createdAt = Instant.now();
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/Contest.java