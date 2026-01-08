package com.Java_Challenge.Java_Challenge.service;

import com.Java_Challenge.Java_Challenge.entity.Tweet;
import com.Java_Challenge.Java_Challenge.entity.User;
import com.Java_Challenge.Java_Challenge.repository.TweetRepository;
import com.Java_Challenge.Java_Challenge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TweetService {
    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;

    @Transactional
    public void deleteTweet(Long id, String username) {
        Tweet tweet = tweetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tweet bulunamadı"));

        // 1. Yetki Kontrolü
        if (!tweet.getUser().getUsername().equalsIgnoreCase(username.trim())) {
            throw new RuntimeException("Bu tweeti silme yetkiniz yok!");
        }

        // 2. Bu tweet'e bağlı RETWEET'leri (Child kayıtlar) bul ve sil
        // Orijinal tweet silinmeden önce bunlar temizlenmelidir (FK Constraint)
        List<Tweet> dependentRetweets = tweetRepository.findAll().stream()
                .filter(t -> t.getParentTweet() != null && t.getParentTweet().getId().equals(id))
                .toList();

        if (!dependentRetweets.isEmpty()) {
            tweetRepository.deleteAll(dependentRetweets);
        }

        // 3. Beğeni (ManyToMany) ilişkilerini temizle
        // Bazı veritabanlarında JoinTable kayıtları silmeyi engelleyebilir
        tweet.getLikes().clear();
        tweetRepository.save(tweet);

        // 4. Tweet'i sil (Yorumlar Tweet.java'daki CascadeType.ALL sayesinde otomatik silinir)
        tweetRepository.delete(tweet);
    }

    public List<Tweet> getTimeline(String username) {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
        return tweetRepository.findTimelineTweets(user.getFollowing(), username);
    }

    public Tweet saveTweet(String content, String username) {
        User user = userRepository.findByUsernameIgnoreCase(username).orElseThrow();
        Tweet tweet = new Tweet();
        tweet.setContent(content);
        tweet.setUser(user);
        tweet.setCreatedAt(LocalDateTime.now());
        return tweetRepository.save(tweet);
    }

    public Tweet likeTweet(Long tweetId, String username) {
        Tweet tweet = tweetRepository.findById(tweetId).orElseThrow();
        User user = userRepository.findByUsernameIgnoreCase(username).orElseThrow();
        if (tweet.getLikes().stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(username))) {
            tweet.getLikes().removeIf(u -> u.getUsername().equalsIgnoreCase(username));
        } else {
            tweet.getLikes().add(user);
        }
        return tweetRepository.save(tweet);
    }

    public Tweet retweet(Long tweetId, String username) {
        Tweet originalTweet = tweetRepository.findById(tweetId).orElseThrow();
        User user = userRepository.findByUsernameIgnoreCase(username.trim()).orElseThrow();
        Tweet retweet = new Tweet();
        retweet.setContent("");
        retweet.setUser(user);
        retweet.setParentTweet(originalTweet);
        retweet.setCreatedAt(LocalDateTime.now());
        return tweetRepository.save(retweet);
    }

    public List<Tweet> getTweetsByUsername(String username) {
        return tweetRepository.findAllByOrderByCreatedAtDesc().stream()
                .filter(t -> t.getUser().getUsername().equalsIgnoreCase(username))
                .toList();
    }
}