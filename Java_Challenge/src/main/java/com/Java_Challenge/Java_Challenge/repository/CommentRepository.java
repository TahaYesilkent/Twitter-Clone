package com.Java_Challenge.Java_Challenge.repository;

import com.Java_Challenge.Java_Challenge.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTweetIdOrderByCreatedAtDesc(Long tweetId);
}