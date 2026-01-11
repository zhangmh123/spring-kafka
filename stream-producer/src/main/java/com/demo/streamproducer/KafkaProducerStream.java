package com.demo.streamproducer;

import com.demo.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;

import java.util.Random;
import java.util.UUID;
import java.util.function.Supplier;

@Configuration
public class KafkaProducerStream {
    private static final Logger log = LoggerFactory.getLogger(KafkaProducerStream.class);

    @Bean
    public Supplier<User> produceMessage(){
        return () ->  {
            var user = new User(UUID.randomUUID().toString(), "Jack");
            log.info("Send user for userId: {}", user.id());
            return user;
        };
    }

    // Data model using Java 25 Record
    public record Notification(String userId, String content) {}

    @Bean
    public Supplier<Message<String>> produceNotification(){
        Random random = new Random();
        return () ->  {
            var id = "notification" + random.nextInt(20);
            var status = random.nextBoolean() ? "Notification started" : "Notification completed";
            var notification = new Notification(id, status);
            log.info("Send Notification : {}", notification.userId);
            return MessageBuilder.withPayload(notification.userId + ":" + notification.content)
                    .setHeader(KafkaHeaders.KEY, notification.userId().getBytes())
                    .setHeader(MessageHeaders.CONTENT_TYPE, MediaType.TEXT_PLAIN)
                    .build();
        };
    }

    @Bean
    public Supplier<Message<Notification>> produceNotification2(){
        Random random = new Random();
        return () ->  {
            var id = "notification" + random.nextInt(20);
            var status = random.nextBoolean() ? "Notification started" : "Notification completed";
            var notification = new Notification(id, status);
            log.info("Send Notification2 : {}", notification.userId);
            return MessageBuilder.withPayload(notification)
                    .setHeader(KafkaHeaders.KEY, notification.userId().getBytes())
                    .setHeader(MessageHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .build();
        };
    }
}
