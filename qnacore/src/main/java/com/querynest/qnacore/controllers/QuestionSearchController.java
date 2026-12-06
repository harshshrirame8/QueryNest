package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.QuestionSearchRequestDTO;
import com.querynest.qnacore.dtos.QuestionSearchResponseDTO;
import com.querynest.qnacore.services.QuestionSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
public class QuestionSearchController {
    private final QuestionSearchService questionSearchService;

    @GetMapping
    public Page<QuestionSearchResponseDTO> searchQuestion(@AuthenticationPrincipal Jwt jwt, @RequestBody QuestionSearchRequestDTO questionSearchRequestDTO, @PageableDefault(page=0 , size = 10) Pageable pageable) {
        return this.questionSearchService.searchQuestions(questionSearchRequestDTO.getContent() , pageable);
    }
}
