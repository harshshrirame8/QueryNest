package com.querynest.feedworker.utils.scheduled;

import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.entities.outbox.OutBoxEventWrapper;
import com.querynest.feedworker.producers.KafkaFeedEventProducer;
import com.querynest.feedworker.repositories.OutBoxRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OutBoxReader {
    private final OutBoxRepository repository;
    private final KafkaFeedEventProducer kafkaFeedEventProducer;

    @Scheduled(fixedRate = 600000)
    public void pushOutBoxEventsInKafka(){
        List<OutBoxEventWrapper> outBoxEventWrappers = this.repository.getAllEventsGrouped();
        for (OutBoxEventWrapper outBoxEventWrapper : outBoxEventWrappers) {
            EventType eventType = outBoxEventWrapper.getEventType();
            String payload = outBoxEventWrapper.getPayload();
            this.kafkaFeedEventProducer.publishFeedEvent(eventType,payload);
        }
    }
}
