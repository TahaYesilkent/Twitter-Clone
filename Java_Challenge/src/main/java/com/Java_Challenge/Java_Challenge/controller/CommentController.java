package com.Java_Challenge.Java_Challenge.controller;

import com.Java_Challenge.Java_Challenge.entity.Comment;
import com.Java_Challenge.Java_Challenge.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/comment")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class CommentController {

    private final CommentService commentService;

    // SADECE BU METOD KALSIN (Map kullanan modern versiyon)
    @PostMapping("/{tweetId}")
    public ResponseEntity<Comment> addComment(
            @PathVariable Long tweetId,
            @RequestParam String username,
            @RequestBody Map<String, String> body) {

        String content = body.get("content");
        return ResponseEntity.ok(commentService.addComment(tweetId, username, content));
    }

    @GetMapping("/{tweetId}")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long tweetId) {
        return ResponseEntity.ok(commentService.getCommentsByTweet(tweetId));
    }
}