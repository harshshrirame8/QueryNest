package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.GenericResponseDTO;
import com.querynest.qnacore.services.LikeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<GenericResponseDTO> likeQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.likeService.likeQuestion(jwt.getClaim("id"), id);
        return ResponseEntity.ok().body(new GenericResponseDTO(HttpStatus.OK.value(), "Question liked successfully"));
    }

    @PostMapping("/like/answer/{id}")
    public ResponseEntity<GenericResponseDTO> likeAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.likeService.likeAnswer(jwt.getClaim("id"), id);
        return ResponseEntity.ok().body(new GenericResponseDTO(HttpStatus.OK.value(), "Answer liked successfully"));
    }

    @PostMapping("/dislike/question/{id}")
    public ResponseEntity<GenericResponseDTO> dislikeQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.likeService.dislikeQuestion(jwt.getClaim("id"), id);
        return ResponseEntity.ok().body(new GenericResponseDTO(HttpStatus.OK.value(), "Question disliked successfully"));
    }

    @PostMapping("/dislike/answer/{id}")
    public ResponseEntity<GenericResponseDTO> dislikeAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.likeService.dislikeAnswer(jwt.getClaim("id"), id);
        return ResponseEntity.ok().body(new GenericResponseDTO(HttpStatus.OK.value(), "Answer disliked successfully"));
    }
}
