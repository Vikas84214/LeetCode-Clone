
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/AiReviewRequest.java --file-text "package com.leetclone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class AiReviewRequest {
    private String code;
    private String language;
    private String problemTitle;
    private String problemDescription;
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/dto/AiReviewRequest.java