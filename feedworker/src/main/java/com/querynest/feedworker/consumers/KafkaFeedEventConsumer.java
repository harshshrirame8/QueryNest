package com.querynest.feedworker.consumers;

import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.utils.handler.EventHandler;
import com.querynest.feedworker.utils.handler.EventHandlerFactory;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static com.querynest.feedworker.utils.consts.KafkaConsts.FEED_EVENT_TOPIC;

@Service
@RequiredArgsConstructor
public class KafkaFeedEventConsumer {
    private final EventHandlerFactory eventHandlerFactory;

    @KafkaListener(topics = FEED_EVENT_TOPIC, groupId = "${feedworker.consumer.groupid:feed-consumers}")
    public void consumeFeedEventMessages(ConsumerRecord<String, Object> record){
        EventJSON eventJSON = (EventJSON) record.value();
        EventHandler eventHandler = eventHandlerFactory.getEventHandler(record.key());
        eventHandler.handle(eventJSON);
    }

}
