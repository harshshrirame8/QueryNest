package com.querynest.feedworker.adapter;

import com.querynest.feedworker.entities.Question;
import com.querynest.feedworker.entities.documents.QuestionDocument;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionDocumentAdapter {
    public static QuestionDocument toQuestionDocument(Long authorId, Long questionId, String heading, String content, String authorName){
        QuestionDocument questionDocument = new QuestionDocument();
        questionDocument.setAuthorId(authorId);
        questionDocument.setAuthorName(authorName);
        questionDocument.setContent(content);
        questionDocument.setHeading(heading);
        questionDocument.setQuestionId(questionId);
        return questionDocument;
    }
}
