
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/ContestRepository.java --file-text "package com.leetclone.repository;

import com.leetclone.entity.Contest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContestRepository extends JpaRepository<Contest, Long> {
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/ContestRepository.java