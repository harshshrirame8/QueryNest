package com.querynest.qnacore.controllers;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.oauth2.jwt.Jwt;

@RestController
@RequestMapping("/view")
public class ViewController {

    @PutMapping("/{id}")
    public String markQuestionAsViewed(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Viewed";
    }
}
