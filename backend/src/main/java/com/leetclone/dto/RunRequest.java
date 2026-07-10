
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/RunRequest.java --file-text "package com.leetclone.dto;

import lombok.Data;

@Data
public class RunRequest {
    private String language;
    private String code;
    private String stdin;
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/RunRequest.java