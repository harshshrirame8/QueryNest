package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.AnswersForQuestionDTO;
import com.querynest.qnacore.dtos.GenericResponseDTO;
import com.querynest.qnacore.dtos.QuestionRequestDTO;
import com.querynest.qnacore.dtos.QuestionResponseDTO;
import com.querynest.qnacore.services.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/create")
    public ResponseEntity<QuestionResponseDTO> createQuestion(@AuthenticationPrincipal Jwt jwt, @RequestBody QuestionRequestDTO createQuestionRequestDTO) {
        return ResponseEntity.ok(this.questionService.createQuestion(createQuestionRequestDTO, jwt.getClaim("id")));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionResponseDTO> getQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return ResponseEntity.ok(this.questionService.findQuestionById(id));
    }

    @GetMapping("/list")
    public ResponseEntity<List<QuestionResponseDTO>> getAllQuestionsWithIds(@AuthenticationPrincipal Jwt jwt, @RequestBody List<Long> ids) {
        return ResponseEntity.ok(this.questionService.findAllQuestions(ids));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GenericResponseDTO> deleteQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.questionService.deleteQuestionById(id, jwt.getClaim("id"));
        return ResponseEntity.ok(new GenericResponseDTO(HttpStatus.OK.value(), "Question deleted successfully"));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<QuestionResponseDTO> updateQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestBody QuestionRequestDTO updateQuestionRequestDTO) {
        return ResponseEntity.ok(this.questionService.updateQuestion(id, updateQuestionRequestDTO, jwt.getClaim("id")));
    }

    @GetMapping("/{id}/answers")
    public ResponseEntity<AnswersForQuestionDTO> getAnswersForQuestion(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestParam(required = false) Long cursorId, @RequestParam(required = false) Long cursorCount, @RequestParam(defaultValue = "10") Integer limit) {
        return ResponseEntity.ok(this.questionService.getAnswersForQuestion(id, cursorId, cursorCount, limit));
    }
}