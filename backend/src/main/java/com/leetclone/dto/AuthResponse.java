
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/AuthResponse.java --file-text "package com.leetclone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class AuthResponse {
    private String token;
    private Long userId;
    private String username;
    private String email;
    private String role;
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/AuthResponse.java