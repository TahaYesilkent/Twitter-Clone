package com.Java_Challenge.Java_Challenge.controller;

import com.Java_Challenge.Java_Challenge.DTO.LoginRequest;
import com.Java_Challenge.Java_Challenge.entity.User;
import com.Java_Challenge.Java_Challenge.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        // AuthService içindeki register metodunu çağırır
        return ResponseEntity.ok(authService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest loginRequest) {
        // AuthService içindeki login metodunu çağırır
        return ResponseEntity.ok(authService.login(loginRequest.getUsername(), loginRequest.getPassword()));
    }
}