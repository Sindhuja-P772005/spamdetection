package com.example.spamdetection.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.spamdetection.model.Message;
import com.example.spamdetection.service.SpamService;

@RestController
@RequestMapping("/spam")
public class SpamController {

    @Autowired
    private SpamService spamService;

    @PostMapping("/check")
    public String checkSpam(@RequestBody Message message) {

        String result = spamService.checkSpam(message.getMessage());

        return result;
    }
}