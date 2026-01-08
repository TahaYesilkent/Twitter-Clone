package com.Java_Challenge.Java_Challenge.DTO;

import lombok.Data;

@Data
public class TweetRequest {
    private String content;
    private String username; // Küçük harf olduğundan emin ol
}