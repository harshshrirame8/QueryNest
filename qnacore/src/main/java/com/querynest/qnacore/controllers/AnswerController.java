package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.*;
import com.querynest.qnacore.services.AnswerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/answer")
public class AnswerController {
    AnswerService answerService;

    public AnswerController(AnswerService answerService){
        this.answerService = answerService;
    }

    @PostMapping("/create")
    public ResponseEntity<AnswerResponseDTO> createAnswer(@AuthenticationPrincipal Jwt jwt, @RequestBody AnswerRequestDTO createAnswerRequestDTO) {
        return ResponseEntity.ok(this.answerService.createAnswer(jwt.getClaim("id"), createAnswerRequestDTO));
    }

    @GetMapping("/list")
    public ResponseEntity<List<AnswerResponseDTO>> getAllAnswers(@AuthenticationPrincipal Jwt jwt, @RequestBody List<Long> ids) {
        return ResponseEntity.ok(this.answerService.getAllAnswers(ids));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnswerResponseDTO> getAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return ResponseEntity.ok(this.answerService.getAnswerById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GenericResponseDTO> deleteAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.answerService.deleteAnswerById(id, jwt.getClaim("id"));
        return ResponseEntity.ok().body(new GenericResponseDTO(200, "Answer deleted successfully"));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AnswerResponseDTO> updateAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestBody AnswerRequestDTO answerRequestDTO) {
        return ResponseEntity.ok().body(this.answerService.updateAnswerById(answerRequestDTO ,  jwt.getClaim("id"), id));
    }
    
    @GetMapping("/{id}/comments")
    public ResponseEntity<CommentsForAnswerCommentResponseDTO> getCommentsForAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestParam(required = false) Long cursorId , @RequestParam(defaultValue = "10") Integer limit){
        return ResponseEntity.ok().body(this.answerService.getCommentsForAnswer(id, cursorId, limit));
    }
}
