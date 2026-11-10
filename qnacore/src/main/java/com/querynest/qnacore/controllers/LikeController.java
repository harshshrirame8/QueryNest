package com.querynest.qnacore.controllers;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/like")
public class LikeController {

    @PostMapping("/question/{id}")
    public String likeQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Question liked successfully";
    }

    @PostMapping("/answer/{id}")
    public String likeAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Answer liked successfully";
    }
}
