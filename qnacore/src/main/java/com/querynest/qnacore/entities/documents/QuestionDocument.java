package com.querynest.qnacore.entities.documents;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Getter
@Setter
@Document(indexName = "questions_search", createIndex = false)
public class QuestionDocument {
    @Id
    Long questionId;

    Long authorId;

    @Field(type = FieldType.Text)
    String authorName;

    @Field(type = FieldType.Text)
    String heading;

    @Field(type = FieldType.Text)
    String content;
}
