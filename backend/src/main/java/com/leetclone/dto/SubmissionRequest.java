
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/SubmissionRequest.java --file-text "package com.leetclone.dto;

import lombok.Data;

@Data
public class SubmissionRequest {
    private Long problemId;
    private String language;
    private String code;
    private Long contestId; // optional
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/SubmissionRequest.java