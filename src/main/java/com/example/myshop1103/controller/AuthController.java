package com.example.myshop1103.controller;

import com.example.myshop1103.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password) {

        userService.register(username, password);
        return "redirect:login";
    }

    @GetMapping("/login")
    public String login() {
        return "/login";
    }
}
