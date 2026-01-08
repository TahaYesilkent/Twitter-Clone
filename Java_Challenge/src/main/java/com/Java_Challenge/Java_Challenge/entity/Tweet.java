package com.Java_Challenge.Java_Challenge.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tweets")
@Data
@EqualsAndHashCode(exclude = {"likes", "parentTweet", "comments"})
public class Tweet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 280, nullable = false)
    private String content;

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnoreProperties({"tweets", "following", "followers"})
    private User user;

    @ManyToOne
    @JoinColumn(name = "parent_tweet_id")
    @JsonIgnoreProperties({"parentTweet", "likes", "comments", "user"})
    private Tweet parentTweet;

    @ManyToMany
    @JoinTable(
            name = "tweet_likes",
            joinColumns = @JoinColumn(name = "tweet_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @JsonIgnoreProperties({"tweets", "following", "followers"})
    private Set<User> likes = new HashSet<>();

    // orphanRemoval = true: Tweet silindiğinde ona bağlı yorumlar da silinir
    @OneToMany(mappedBy = "tweet", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("tweet")
    private List<Comment> comments = new ArrayList<>();
}