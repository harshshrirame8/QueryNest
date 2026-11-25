package com.querynest.qnacore.controllers;

import com.querynest.qnacore.services.FeedService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.oauth2.jwt.Jwt;

@RestController
@RequestMapping("/view")
public class ViewController {

    FeedService feedService;
    public ViewController(FeedService feedService) {
        this.feedService = feedService;
    }

    @PutMapping("/{id}")
    public Boolean markQuestionAsViewed(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return this.feedService.markQuestionAsViewed(jwt.getClaim("id"), id);
    }
}
