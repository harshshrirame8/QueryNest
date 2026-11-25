package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.AnswerRequestDTO;
import com.querynest.qnacore.dtos.AnswerResponseDTO;
import com.querynest.qnacore.dtos.CommentResponseDTO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/answer")
public class AnswerController {

    @PostMapping("/create")
    public AnswerResponseDTO createAnswer(@AuthenticationPrincipal Jwt jwt, AnswerRequestDTO createAnswerRequestDTO) {
        return new AnswerResponseDTO();
    }

    @GetMapping("/list")
    public List<AnswerResponseDTO> getAllAnswers(@AuthenticationPrincipal Jwt jwt, @RequestBody List<Long> ids) {
        return List.of(new AnswerResponseDTO());
    }

    @GetMapping("/{id}")
    public AnswerResponseDTO getAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return new AnswerResponseDTO();
    }

    @DeleteMapping("/{id}")
    public String deleteAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Answer deleted successfully";
    }

    @PatchMapping("/{id}")
    public AnswerResponseDTO updateAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestBody AnswerRequestDTO updateAnswerRequestDTO) {
        return new AnswerResponseDTO();
    }
    
    @GetMapping("/{id}/comments")
    public List<CommentResponseDTO> getCommentsForAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestParam(required = false) Long cursor, @RequestParam(defaultValue = "10") Integer limit){
        return null;
    }
}
