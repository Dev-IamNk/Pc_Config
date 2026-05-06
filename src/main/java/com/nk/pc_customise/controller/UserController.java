package com.nk.pc_customise.controller;

import com.nk.pc_customise.dto.AuthResponse;
import com.nk.pc_customise.dto.LoginRequest;
import com.nk.pc_customise.dto.RegisterRequest;
import com.nk.pc_customise.model.User;
import com.nk.pc_customise.service.UserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
public User register(@Valid @RequestBody RegisterRequest request) {
    return userService.register(request);
}
    @PostMapping("/login")
public AuthResponse login(@Valid @RequestBody LoginRequest request) {
    String token = userService.login(request);
    return new AuthResponse(token);
}
}