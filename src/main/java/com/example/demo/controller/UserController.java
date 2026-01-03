package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AuthRequest;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Signup
    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody UserDto dto) {
        UserDto saved = userService.signup(dto, dto.getName());
        return ResponseEntity.ok(saved);
    }

    // Signin
    @PostMapping("/signin")
    public ResponseEntity<String> signin(@RequestBody AuthRequest req) {
        User user = userService.login(req);
        return ResponseEntity.ok("Logged in successfully: " + user.getEmail());
    }
}
