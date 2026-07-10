
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/security/JwtAuthFilter.java --file-text "package com.leetclone.security;

import com.leetclone.entity.User;
import com.leetclone.repository.UserRepository;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        String header = req.getHeader(\"Authorization\");
        if (header != null && header.startsWith(\"Bearer \")) {
            String token = header.substring(7);
            try {
                Claims claims = jwtUtil.parse(token);
                Long userId = Long.parseLong(claims.getSubject());
                String role = claims.get(\"role\", String.class);
                Optional<User> uo = userRepository.findById(userId);
                if (uo.isPresent() && SecurityContextHolder.getContext().getAuthentication() == null) {
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            uo.get(), null,
                            List.of(new SimpleGrantedAuthority(\"ROLE_\" + role))
                    );
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            } catch (Exception ignored) { }
        }
        chain.doFilter(req, res);
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/security/JwtAuthFilter.java