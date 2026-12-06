package com.querynest.qnacore.services;

import com.querynest.qnacore.adapter.QuestionSearchAdapter;
import com.querynest.qnacore.dtos.QuestionSearchResponseDTO;
import com.querynest.qnacore.entities.documents.QuestionDocument;
import com.querynest.qnacore.repositories.QuestionELSRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class QuestionSearchService {
    private final QuestionELSRepository questionELSRepository;

    public Page<QuestionSearchResponseDTO> searchQuestions(String content, Pageable pageable) {
        System.out.println("Searching for questions with content: " + content);
        long totalDocs = questionELSRepository.count();
        System.out.println("Total documents in Elasticsearch: " + totalDocs);
        Page<QuestionDocument> questionPage = this.questionELSRepository.searchByHeadingAndContent(content , pageable);
        return questionPage.map(QuestionSearchAdapter::toQuestionSearchResponseDTO);
    }
}
