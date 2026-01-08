package com.Java_Challenge.Java_Challenge.controller;

import com.Java_Challenge.Java_Challenge.DTO.TweetRequest;
import com.Java_Challenge.Java_Challenge.entity.Tweet;
import com.Java_Challenge.Java_Challenge.repository.TweetRepository;
import com.Java_Challenge.Java_Challenge.service.TweetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tweet")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class TweetController {

    private final TweetService tweetService;
    private final TweetRepository tweetRepository; // Eksik olan repository eklendi

    @GetMapping("/all")
    public ResponseEntity<List<Tweet>> getAllTweets(@RequestParam(required = false) String username) {
        // Username gelmemişse veya veritabanında o an yoksa hata vermek yerine her şeyi getir
        if (username != null && !username.trim().isEmpty()) {
            try {
                return ResponseEntity.ok(tweetService.getTimeline(username));
            } catch (Exception e) {
                // Kullanıcı bulunamazsa genel akışı döndür, 400 fırlatma!
                return ResponseEntity.ok(tweetRepository.findAllByOrderByCreatedAtDesc());
            }
        }
        return ResponseEntity.ok(tweetRepository.findAllByOrderByCreatedAtDesc());
    }

    @PostMapping
    public ResponseEntity<Tweet> createTweet(@RequestBody TweetRequest request) {
        Tweet savedTweet = tweetService.saveTweet(request.getContent(), request.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTweet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTweet(@PathVariable Long id, @RequestParam String username) {
        tweetService.deleteTweet(id, username);
        return ResponseEntity.ok("Tweet başarıyla silindi.");
    }

    @PostMapping("/{id}/like/{username}")
    public ResponseEntity<Tweet> likeTweet(@PathVariable Long id, @PathVariable String username) {
        return ResponseEntity.ok(tweetService.likeTweet(id, username));
    }

    @PostMapping("/{id}/retweet/{username}")
    public ResponseEntity<Tweet> retweet(@PathVariable Long id, @PathVariable String username) {
        return ResponseEntity.ok(tweetService.retweet(id, username));
    }

    @GetMapping("/user/{username}")
    public ResponseEntity<List<Tweet>> getUserTweets(@PathVariable String username) {
        return ResponseEntity.ok(tweetService.getTweetsByUsername(username));
    }
}