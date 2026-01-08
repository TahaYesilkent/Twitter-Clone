package com.Java_Challenge.Java_Challenge.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Data
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnoreProperties("tweets")
    private User user;

    @ManyToOne
    @JoinColumn(name = "tweet_id", nullable = false)
    @JsonIgnoreProperties({"likes", "user"}) // Döngüyü önlemek için
    private Tweet tweet;
}