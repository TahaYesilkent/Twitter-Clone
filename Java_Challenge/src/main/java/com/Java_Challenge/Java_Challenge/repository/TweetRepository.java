package com.Java_Challenge.Java_Challenge.repository;

import com.Java_Challenge.Java_Challenge.entity.Tweet;
import com.Java_Challenge.Java_Challenge.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Set;

public interface TweetRepository extends JpaRepository<Tweet, Long> {
    List<Tweet> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Tweet> findAllByOrderByCreatedAtDesc();

    // Takip edilenlerin ve kullanıcının kendi tweetlerini çeken Timeline sorgusu
    @Query("SELECT t FROM Tweet t WHERE t.user IN :following OR t.user.username = :username ORDER BY t.createdAt DESC")
    List<Tweet> findTimelineTweets(@Param("following") Set<User> following, @Param("username") String username);
}