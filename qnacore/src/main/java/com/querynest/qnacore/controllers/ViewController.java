package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.GenericResponseDTO;
import com.querynest.qnacore.services.FeedService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<GenericResponseDTO> markQuestionAsViewed(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.feedService.markQuestionAsViewed(jwt.getClaim("id"), id);
        return ResponseEntity.ok(new GenericResponseDTO(HttpStatus.OK.value(), "Question marked as viewed"));
    }
}
