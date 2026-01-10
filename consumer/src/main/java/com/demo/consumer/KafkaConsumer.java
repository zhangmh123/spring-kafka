package com.demo.consumer;

import com.demo.dto.User;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "my-topic", groupId = "my-consumer-group")
    public void listen(User user) {
        System.out.println("Received User: " + user.name() + " with ID: " + user.id());
    }
}
