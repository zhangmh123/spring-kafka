package com.demo.springcloudfunction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Function;

@SpringBootApplication
public class SpringCloudFunctionApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringCloudFunctionApplication.class, args);
    }

    @Bean
    public Function<String, String> uppercase() {
        return value -> value.toUpperCase();
    }

    // Data model using Java Record
    public record UserRequest(String name) {}
    public record UserResponse(String message) {}

    @Bean
    public Function<UserRequest, UserResponse> greet() {
        return request -> new UserResponse("Hello, " + request.name() + "!");
    }
}
