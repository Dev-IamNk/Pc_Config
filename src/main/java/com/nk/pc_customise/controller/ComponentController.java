package com.nk.pc_customise.controller;

import com.nk.pc_customise.model.Component;
import com.nk.pc_customise.service.AuthService;
import com.nk.pc_customise.service.ComponentService;
import com.nk.pc_customise.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/components")
public class ComponentController {

    @Autowired
    private ComponentService componentService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    // 🔐 ADMIN: Add component
    @PostMapping("/add")
    public Component add(@RequestHeader("Authorization") String token,
                         @RequestBody Component component) {

        authService.validate(token);

        // simple admin check
        String email = authService.getEmail(token);
        userService.checkAdmin(email);

        return componentService.add(component);
    }

    // 👤 USER: View all components
    @GetMapping("/all")
    public List<Component> getAll(@RequestHeader("Authorization") String token) {

        authService.validate(token);

        return componentService.getAll();
    }

    // filter by type
    @GetMapping("/type/{type}")
    public List<Component> getByType(@RequestHeader("Authorization") String token,
                                      @PathVariable String type) {

        authService.validate(token);

        return componentService.getByType(type);
    }

    // 🔐 ADMIN: delete component
    @DeleteMapping("/{id}")
    public String delete(@RequestHeader("Authorization") String token,
                         @PathVariable Long id) {

        authService.validate(token);

        String email = authService.getEmail(token);
        userService.checkAdmin(email);

        componentService.delete(id);

        return "Deleted successfully";
    }
}