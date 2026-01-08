package com.Java_Challenge.Java_Challenge.service;

import com.Java_Challenge.Java_Challenge.entity.Comment;
import com.Java_Challenge.Java_Challenge.entity.Tweet;
import com.Java_Challenge.Java_Challenge.entity.User;
import com.Java_Challenge.Java_Challenge.repository.CommentRepository;
import com.Java_Challenge.Java_Challenge.repository.TweetRepository;
import com.Java_Challenge.Java_Challenge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;

    public Comment addComment(Long tweetId, String username, String content) {
        Tweet tweet = tweetRepository.findById(tweetId).orElseThrow();
        User user = userRepository.findByUsernameIgnoreCase(username).orElseThrow();

        Comment comment = new Comment();
        comment.setTweet(tweet);
        comment.setUser(user);
        comment.setContent(content);
        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsByTweet(Long tweetId) {
        return commentRepository.findByTweetIdOrderByCreatedAtDesc(tweetId);
    }
}