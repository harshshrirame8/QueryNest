package com.querynest.feedworker.entities.documents;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

@Getter
@Setter
@Document(indexName = "questions_search")
@Setting(settingPath = "elasticsearch-settings.json")
public class QuestionDocument {
    @Id
    Long questionId;

    Long authorId;

    @Field(type = FieldType.Text)
    String authorName;

    @Field(type = FieldType.Text , analyzer = "compound_tech_analyzer" , searchAnalyzer = "compound_tech_analyzer")
    String heading;

    @Field(type = FieldType.Text , analyzer = "compound_tech_analyzer" , searchAnalyzer = "compound_tech_analyzer")
    String content;
}
