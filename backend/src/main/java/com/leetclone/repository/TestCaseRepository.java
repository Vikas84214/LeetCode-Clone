
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/TestCaseRepository.java --file-text "package com.leetclone.repository;

import com.leetclone.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestCaseRepository extends JpaRepository<TestCase, Long> {
    List<TestCase> findByProblem_Id(Long problemId);
    List<TestCase> findByProblem_IdAndIsSample(Long problemId, Boolean isSample);
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/repository/TestCaseRepository.java