
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/AuthRequest.java --file-text "package com.leetclone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class AuthRequest {
    private String username;
    private String email;
    private String password;
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/AuthRequest.java