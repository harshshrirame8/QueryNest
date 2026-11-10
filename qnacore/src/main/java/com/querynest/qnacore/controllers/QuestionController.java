package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.UpdateQuestionRequestDTO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @PostMapping("/create")
    public String createQuestion(@AuthenticationPrincipal Jwt jwt) {
        return "Question created successfully";
    }

    @GetMapping("/{id}")
    public String getQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Question details";
    }

    @GetMapping("/list")
    public List<String> getAllQuestionsWithIds(@AuthenticationPrincipal Jwt jwt, @RequestBody List<Long> ids) {
        return List.of("All questions with IDs");
    }

    @DeleteMapping("/{id}")
    public String deleteQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Question deleted successfully";
    }

    @PatchMapping("/{id}")
    public String updateQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestBody UpdateQuestionRequestDTO updateQuestionRequestDTO) {
        return "Question updated successfully";
    }

    @GetMapping("/{id}/answers")
    public List<String> getQuestionAnswers(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestParam(required = false) Integer page, @RequestParam(required = false) Long cursor, @RequestParam(defaultValue = "10") Integer limit) {
        return List.of("Answers for question " + id);
    }
}