package com.querynest.feedworker.repositories;

import com.querynest.feedworker.entities.feed.FeedEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedEntryRepository extends JpaRepository<FeedEntry, Long> {
}
