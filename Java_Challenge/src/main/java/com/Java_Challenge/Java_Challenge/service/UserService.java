package com.Java_Challenge.Java_Challenge.service;

import com.Java_Challenge.Java_Challenge.entity.User;
import com.Java_Challenge.Java_Challenge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public String toggleFollow(String followerUsername, String targetUsername) {
        if (followerUsername.equalsIgnoreCase(targetUsername)) {
            return "Kendini takip edemezsin!";
        }

        User follower = userRepository.findByUsernameIgnoreCase(followerUsername)
                .orElseThrow(() -> new RuntimeException("Takipçi bulunamadı"));
        User target = userRepository.findByUsernameIgnoreCase(targetUsername)
                .orElseThrow(() -> new RuntimeException("Takip edilecek kullanıcı bulunamadı"));

        // Takip listesinde var mı kontrol et
        if (follower.getFollowing().contains(target)) {
            follower.getFollowing().remove(target);
            userRepository.save(follower);
            return "Unfollowed";
        } else {
            follower.getFollowing().add(target);
            userRepository.save(follower);
            return "Followed";
        }
    }

    public User getUserInfo(String username) {
        return userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }
}