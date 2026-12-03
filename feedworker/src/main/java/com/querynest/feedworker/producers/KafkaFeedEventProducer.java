package com.querynest.feedworker.producers;

import com.querynest.feedworker.entities.outbox.EventType;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import static com.querynest.feedworker.utils.consts.KafkaConsts.FEED_EVENT_TOPIC;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
@Slf4j
public class KafkaFeedEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper mapper;

    public void publishFeedEvent(EventType eventType, String payload) {
        this.kafkaTemplate.send(FEED_EVENT_TOPIC , eventType.name() , eventType.parse(payload,mapper))
                .whenComplete((result , err) -> {
                    if(err != null)
                        log.error("Unable to publish {}: {}", eventType.toString(), err.getMessage());
                });
    }
}
