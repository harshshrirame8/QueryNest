package com.querynest.feedworker.repositories;

import com.querynest.feedworker.entities.outbox.OutBoxEvent;
import com.querynest.feedworker.entities.outbox.OutBoxEventWrapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OutBoxRepository extends JpaRepository<OutBoxEvent,Long> {
    @Query(value = "SELECT DISTINCT ON (event_type , entity_id) event_type , entity_id, payload FROM outbox_events ORDER BY event_type, entity_id, created_at DESC;" , nativeQuery = true)
    List<OutBoxEventWrapper> getAllEventsGrouped();

    @Modifying
    @Query(value = "DELETE FROM outbox_events WHERE event_type = :eventType AND entity_id = :entityId", nativeQuery = true)
    void deleteByEntityIdAndEventType(Long entityId, String eventType);
}