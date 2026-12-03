package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.GenericResponseDTO;
import com.querynest.qnacore.services.FollowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FollowController {

    FollowService followService;

    public FollowController(FollowService followService) {
        this.followService = followService;
    }

    @PostMapping("/follow/user/{id}")
    public ResponseEntity<GenericResponseDTO> followUser(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.followService.followUser(jwt.getClaim("id"), id);
        return ResponseEntity.ok(new GenericResponseDTO(HttpStatus.OK.value(), "User "+id+" followed successfully"));
    }

    @PostMapping("/unfollow/user/{id}")
    public ResponseEntity<GenericResponseDTO> unfollowUser(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.followService.unfollowUser(jwt.getClaim("id"), id);
        return ResponseEntity.ok(new GenericResponseDTO(HttpStatus.OK.value(), "User "+id+" unfollowed successfully"));
    }

    @PostMapping("/follow/tag/{id}")
    public ResponseEntity<GenericResponseDTO> followTag(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.followService.followTag(jwt.getClaim("id"), id);
        return ResponseEntity.ok(new GenericResponseDTO(HttpStatus.OK.value(), "Tag "+id+" followed successfully"));
    }

    @PostMapping("/unfollow/tag/{id}")
    public ResponseEntity<GenericResponseDTO> unfollowTag(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.followService.unfollowTag(jwt.getClaim("id"), id);
        return ResponseEntity.ok(new GenericResponseDTO(HttpStatus.OK.value(), "Tag "+id+" unfollowed successfully"));
    }
}
