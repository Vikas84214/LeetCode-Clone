
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/util/LanguageMap.java --file-text "package com.leetclone.util;

import java.util.Map;

public class LanguageMap {
    // Judge0 language IDs
    public static final Map<String, Integer> JUDGE0 = Map.of(
            \"python\", 71,     // Python 3.8.1
            \"java\", 62,       // Java 13.0.1
            \"cpp\", 54,        // C++ (GCC 9.2.0)
            \"c\", 50,          // C (GCC 9.2.0)
            \"javascript\", 63, // JavaScript (Node.js 12.14.0)
            \"typescript\", 74, // TypeScript
            \"go\", 60,         // Go
            \"csharp\", 51,     // C# (Mono)
            \"ruby\", 72,       // Ruby
            \"rust\", 73        // Rust
    );

    public static Integer getId(String lang) {
        if (lang == null) return 71;
        return JUDGE0.getOrDefault(lang.toLowerCase(), 71);
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/util/LanguageMap.java