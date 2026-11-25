package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.QuestionResponseDTO;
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
    public List<QuestionResponseDTO> getFeed(@AuthenticationPrincipal Jwt jwt) {
        return null;
    }
}
