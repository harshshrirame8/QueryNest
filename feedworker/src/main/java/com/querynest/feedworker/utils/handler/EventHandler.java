package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EventJSON;

public interface EventHandler {
    String getEventType();
    void handle(EventJSON eventJSON);
}
