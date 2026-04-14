package com.example.spamdetection.service;

import org.springframework.stereotype.Service;

@Service
public class SpamService {

    public String checkSpam(String message) {

        String msg = message.toLowerCase();

        if (msg.contains("win") || msg.contains("lottery") || msg.contains("free") || msg.contains("money")) {
            return "Spam ❌";
        } else {
            return "Not Spam ✅";
        }
    }
}