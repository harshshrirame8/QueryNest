package com.querynest.qnacore.controllers;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FollowController {
    @PostMapping("/follow/user/{id}")
    public String followUser(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "User followed successfully";
    }

    @PostMapping("/unfollow/user/{id}")
    public String unfollowUser(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "User unfollowed successfully";
    }

    @PostMapping("/follow/tag/{id}")
    public String followTag(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Tag followed successfully";
    }

    @PostMapping("/unfollow/tag/{id}")
    public String unfollowTag(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Tag unfollowed successfully";
    }
}
