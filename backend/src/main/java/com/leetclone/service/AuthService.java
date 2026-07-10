
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/service/AuthService.java --file-text "package com.leetclone.service;

import com.leetclone.dto.AuthRequest;
import com.leetclone.dto.AuthResponse;
import com.leetclone.entity.User;
import com.leetclone.repository.UserRepository;
import com.leetclone.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse register(AuthRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException(\"Email already in use\");
        }
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new RuntimeException(\"Username already taken\");
        }
        User u = User.builder()
                .username(req.getUsername())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(\"USER\")
                .totalSolved(0)
                .rating(1200)
                .build();
        u = userRepository.save(u);
        String token = jwtUtil.generateToken(u.getId(), u.getEmail(), u.getRole());
        return new AuthResponse(token, u.getId(), u.getUsername(), u.getEmail(), u.getRole());
    }

    public AuthResponse login(AuthRequest req) {
        User u = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException(\"Invalid email or password\"));
        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) {
            throw new RuntimeException(\"Invalid email or password\");
        }
        String token = jwtUtil.generateToken(u.getId(), u.getEmail(), u.getRole());
        return new AuthResponse(token, u.getId(), u.getUsername(), u.getEmail(), u.getRole());
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/service/AuthService.java