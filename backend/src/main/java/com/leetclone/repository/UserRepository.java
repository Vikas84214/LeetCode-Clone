Now the repositories, DTOs, security, services, and controllers:
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/UserRepository.java --file-text "package com.leetclone.repository;

import com.leetclone.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    List<User> findTop50ByOrderByRatingDesc();
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/UserRepository.java