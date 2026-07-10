
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/User.java --file-text "package com.leetclone.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = \"users\")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role = \"USER\";

    @Column(name = \"total_solved\")
    private Integer totalSolved = 0;

    @Column(name = \"rating\")
    private Integer rating = 1200;

    @Column(name = \"created_at\")
    private Instant createdAt = Instant.now();

    @OneToMany(mappedBy = \"user\", cascade = CascadeType.ALL)
    private Set<Submission> submissions = new HashSet<>();
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/entity/User.java