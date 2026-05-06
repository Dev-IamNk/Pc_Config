package com.nk.pc_customise.service;

import com.nk.pc_customise.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private JwtUtil jwtUtil;

    public void validate(String token) {

        if (token == null || !token.startsWith("Bearer ")) {
            throw new RuntimeException("Missing token");
        }

        String jwt = token.substring(7);

        if (!jwtUtil.validateToken(jwt)) {
            throw new RuntimeException("Invalid token");
        }
    }

    public String getEmail(String token) {
        return jwtUtil.extractEmail(token.substring(7));
    }
}