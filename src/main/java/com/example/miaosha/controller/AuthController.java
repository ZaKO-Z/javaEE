package com.example.miaosha.controller;

import com.example.miaosha.dto.AuthDtos;
import com.example.miaosha.model.User;
import com.example.miaosha.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public AuthDtos.UserResponse register(@Valid @RequestBody AuthDtos.RegisterRequest req) {
        User user = userService.register(req.username(), req.password(), req.phone());
        return new AuthDtos.UserResponse(user.getId(), user.getUsername(), user.getPhone());
    }

    @PostMapping("/login")
    public AuthDtos.UserResponse login(@Valid @RequestBody AuthDtos.LoginRequest req) {
        User user = userService.login(req.username(), req.password());
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }
        return new AuthDtos.UserResponse(user.getId(), user.getUsername(), user.getPhone());
    }
}


