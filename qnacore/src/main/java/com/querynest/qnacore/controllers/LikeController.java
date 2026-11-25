package com.querynest.qnacore.controllers;

import com.querynest.qnacore.services.LikeService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
public class LikeController {
    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @PostMapping("/like/question/{id}")
    public Boolean likeQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return this.likeService.likeQuestion(jwt.getClaim("id"), id);
    }

    @PostMapping("/like/answer/{id}")
    public Boolean likeAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return this.likeService.likeAnswer(jwt.getClaim("id"), id);
    }

    @PostMapping("/dislike/question/{id}")
    public Boolean dislikeQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return this.likeService.dislikeQuestion(jwt.getClaim("id"), id);
    }

    @PostMapping("/dislike/answer/{id}")
    public Boolean dislikeAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return this.likeService.dislikeAnswer(jwt.getClaim("id"), id);
    }
}
