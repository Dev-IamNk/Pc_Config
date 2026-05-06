package com.nk.pc_customise.controller;

import com.nk.pc_customise.model.Build;
import com.nk.pc_customise.service.AuthService;
import com.nk.pc_customise.service.BuildService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/builds")
public class BuildController {

    @Autowired
    private BuildService buildService;

    @Autowired
    private AuthService authService;

    // 🧩 Create PC Build
    @PostMapping("/create")
    public Build create(@RequestHeader("Authorization") String token,
                        @RequestParam String name,
                        @RequestBody List<Long> componentIds) {

        authService.validate(token);

        String email = authService.getEmail(token);

        return buildService.createBuild(email, name, componentIds);
    }

    // 👤 Get user builds
    @GetMapping("/my")
    public List<Build> getMyBuilds(@RequestHeader("Authorization") String token) {

        authService.validate(token);

        String email = authService.getEmail(token);

        return buildService.getUserBuilds(email);
    }
}