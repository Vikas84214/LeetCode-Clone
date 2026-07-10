
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/SubmissionRepository.java --file-text "package com.leetclone.repository;

import com.leetclone.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findTop50ByUser_IdOrderByCreatedAtDesc(Long userId);
    List<Submission> findTop50ByProblem_IdOrderByCreatedAtDesc(Long problemId);
    List<Submission> findByContest_IdOrderByCreatedAtDesc(Long contestId);
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/SubmissionRepository.java