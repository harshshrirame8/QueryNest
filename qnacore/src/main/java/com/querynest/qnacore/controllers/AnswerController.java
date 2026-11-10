package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.CreateAnswerRequestDTO;
import com.querynest.qnacore.dtos.UpdateAnswerRequestDTO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/answer")
public class AnswerController {

    @PostMapping("/create")
    public String createAnswer(@AuthenticationPrincipal Jwt jwt, CreateAnswerRequestDTO createAnswerRequestDTO) {
        return "Answer created successfully";
    }

    @GetMapping("/list")
    public List<String> getAllAnswers(@AuthenticationPrincipal Jwt jwt, @RequestBody List<Long> ids) {
        return List.of("All answers");
    }

    @GetMapping("/{id}")
    public String getAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Answer details";
    }

    @DeleteMapping("/{id}")
    public String deleteAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Answer deleted successfully";
    }

    @PatchMapping("/{id}")
    public String updateAnswer(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestBody UpdateAnswerRequestDTO updateAnswerRequestDTO) {
        return "Answer updated successfully";
    }
    
    @GetMapping("/{id}/comments")
    public List<String> getAnswerComments(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id,  @RequestParam(required = false) Long cursor, @RequestParam(defaultValue = "10") Integer limit){
        return List.of("Comments for answer " + id);
    }
}
