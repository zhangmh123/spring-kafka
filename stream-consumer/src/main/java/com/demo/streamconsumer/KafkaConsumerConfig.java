package com.demo.streamconsumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class KafkaConsumerConfig {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumerConfig.class);

    // Data model using Java 25 Record
    public record User(String id, String name) {}

    @Bean
    public Consumer<User> receiveMessage() {
        return user -> {
            System.out.println("Processing message for userId:" + user.id());
            // Your business logic here
        };
    }

    @Bean
    public Consumer<String> receiveNotification() {
        return notification -> {
            log.info("Processing notification: {}", notification);
            // Your business logic here
        };
    }

    // Data model using Java 25 Record
    public record Notification(String userId, String content) {}

    @Bean
    public Consumer<Notification> receiveNotification2() {
        return notification -> {
            log.info("Processing notification2 with id: {}, content: {}", notification.userId, notification.content);
            // Your business logic here
        };
    }
}