package com.querynest.feedworker.repositories;

import com.querynest.feedworker.entities.documents.QuestionDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface QuestionELSRepository extends ElasticsearchRepository<QuestionDocument , Long> {

}
