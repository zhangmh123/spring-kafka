package com.demo.producer;

import com.demo.dto.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class ProducerController {

    private final KafkaTemplate<String, User> kafkaTemplate;

    @PostMapping("/send")
    public ResponseEntity<User> sendMessage(@RequestBody User user){
        for (int i = 0; i < 100000; i++) {
            kafkaTemplate.send("my-topic", "user-" + i, user);
        }
        return ResponseEntity.ok(user);
    }
}
