Now the controllers and data seeder:
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/AuthController.java --file-text "package com.leetclone.controller;

import com.leetclone.dto.AuthRequest;
import com.leetclone.dto.AuthResponse;
import com.leetclone.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(\"/api/auth\")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping(\"/register\")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        try {
            AuthResponse resp = authService.register(req);
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(\"error\", e.getMessage()));
        }
    }

    @PostMapping(\"/login\")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            AuthResponse resp = authService.login(req);
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(Map.of(\"error\", e.getMessage()));
        }
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/controller/AuthController.java