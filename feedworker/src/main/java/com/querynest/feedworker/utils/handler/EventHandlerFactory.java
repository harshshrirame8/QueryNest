package com.querynest.feedworker.utils.handler;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class EventHandlerFactory {
    private final Map<String, EventHandler> handlers;

    public EventHandlerFactory(List<EventHandler> handlerList) {
        handlers = handlerList.stream()
                .collect(Collectors.toMap(
                        EventHandler::getEventType,
                        Function.identity()
                ));
    }

    public  EventHandler getEventHandler(String eventType) {
        EventHandler handler = handlers.get(eventType);
        if (handler == null) {
            throw new IllegalArgumentException("No handler found for event type: " + eventType);
        }
        return handler;
    }
}
