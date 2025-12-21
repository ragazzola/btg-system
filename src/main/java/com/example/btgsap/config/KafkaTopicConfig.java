package com.example.btgsap.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.kafka.config.TopicBuilder;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic processOrderTopic() {
        return TopicBuilder.name("process-order-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic createOrderTopic() {
        return TopicBuilder.name("create-order-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }
}