package com.querynest.qnacore.controllers;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/feed")
public class FeedController {
    @GetMapping
    public List<String> getFeed(@AuthenticationPrincipal Jwt jwt) {
        return List.of("Feed data 1", "Feed data 2");
    }
}
