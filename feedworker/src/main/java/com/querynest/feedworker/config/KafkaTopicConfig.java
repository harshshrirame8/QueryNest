package com.querynest.feedworker.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import static com.querynest.feedworker.utils.consts.KafkaConsts.FEED_EVENT_TOPIC;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic feedEventsTopic() {
        return TopicBuilder.name(FEED_EVENT_TOPIC)
                .partitions(2)
                .replicas(1)
                .build();
    }
}
