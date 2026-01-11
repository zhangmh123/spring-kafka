package com.demo.streamproducer;

import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

@Service
public class MyProducer {
    private final StreamBridge streamBridge;

    public MyProducer(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public void sendMessage(String message) {
        // "producer-out-0" is the binding name used in your YML
        streamBridge.send("producer-out-0", message);
    }
}