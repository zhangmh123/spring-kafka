package com.demo.streamproducer;

import com.demo.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
}
