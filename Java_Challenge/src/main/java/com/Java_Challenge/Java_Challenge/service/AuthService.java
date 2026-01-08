package com.Java_Challenge.Java_Challenge.service;

import com.Java_Challenge.Java_Challenge.DTO.RegisterRequest;
import com.Java_Challenge.Java_Challenge.entity.User;
import com.Java_Challenge.Java_Challenge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public User register(User user) {
        // Şifreyi veritabanına kaydetmeden önce mutlaka şifrele!
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        // Düz şifre ile şifreli halini karşılaştır
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Hatalı şifre");
        }
        return user;
    }
}