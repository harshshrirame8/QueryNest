package com.querynest.feedworker.entities.outbox;

public interface OutBoxEventWrapper {
    EventType getEventType();
    String getPayload();
}
