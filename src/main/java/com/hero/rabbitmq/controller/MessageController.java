package com.hero.rabbitmq.controller;

import com.hero.rabbitmq.domain.MessagePayLoad;
import com.hero.rabbitmq.producer.MessageProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageProducer producer;

    @PostMapping
    public ResponseEntity<String> publish(@RequestBody MessagePayLoad data) {
        producer.send(data);
        return ResponseEntity.ok("Message sent to RabbitMQ asynchronously");
    }
}
