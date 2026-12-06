package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.documents.QuestionDocument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.stereotype.Repository;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

@Repository
public interface QuestionELSRepository extends ElasticsearchRepository<QuestionDocument, Long> {
    @Query("""
        {
          "multi_match": {
            "query": "?0",
            "fields": ["heading^2", "content"],
            "fuzziness": "AUTO",
            "prefix_length":1
          }
        }
        """)
    Page<QuestionDocument> searchByHeadingAndContent(String searchTerm, Pageable pageable);
}
