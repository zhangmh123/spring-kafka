package com.demo.streamconsumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class KafkaConsumerConfig {

    // Data model using Java 25 Record
    public record User(String id, String name) {}

    @Bean
    public Consumer<User> receiveMessage() {
        return user -> {
            System.out.println("Processing message for userId:" + user.id());
            // Your business logic here
        };
    }
}