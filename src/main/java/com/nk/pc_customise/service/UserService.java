package com.nk.pc_customise.service;

import com.nk.pc_customise.config.JwtUtil;
import com.nk.pc_customise.dto.LoginRequest;
import com.nk.pc_customise.dto.RegisterRequest;
import com.nk.pc_customise.model.Role;
import com.nk.pc_customise.model.User;
import com.nk.pc_customise.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    

    public User register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // 🔐 encrypt password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // default role
        user.setRole(Role.User);

        return userRepository.save(user);
    }
public void checkAdmin(String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (!user.getRole().equals(Role.Admin)) {
        throw new RuntimeException("Access denied: Admin only");
    }
}
@Autowired
private JwtUtil jwtUtil;

public String login(LoginRequest request) {

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        throw new RuntimeException("Invalid credentials");
    }

    return jwtUtil.generateToken(user.getEmail());
}
}