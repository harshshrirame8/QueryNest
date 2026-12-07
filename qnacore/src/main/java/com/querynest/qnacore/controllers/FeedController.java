package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.QuestionResponseDTO;
import com.querynest.qnacore.services.FeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/feed")
@RequiredArgsConstructor
public class FeedController {
    private final FeedService feedService;

    @GetMapping
    public ResponseEntity<List<QuestionResponseDTO>> getFeed(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok().body(this.feedService.getFeedForUser(jwt.getClaim("id")));
    }
}
