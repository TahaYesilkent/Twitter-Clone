package com.Java_Challenge.Java_Challenge.controller;

import com.Java_Challenge.Java_Challenge.entity.User;
import com.Java_Challenge.Java_Challenge.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;

    // Takip Et / Takipten Çık
    @PostMapping("/{targetUsername}/follow")
    public ResponseEntity<String> followUser(
            @PathVariable String targetUsername,
            @RequestParam String followerUsername) {
        return ResponseEntity.ok(userService.toggleFollow(followerUsername, targetUsername));
    }

    // Profil detaylarını getir (Takipçi sayıları dahil)
    @GetMapping("/{username}")
    public ResponseEntity<User> getUserProfile(@PathVariable String username) {
        return ResponseEntity.ok(userService.getUserInfo(username));
    }
}