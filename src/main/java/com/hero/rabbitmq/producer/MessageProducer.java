package com.hero.rabbitmq.producer;

import com.hero.rabbitmq.config.RabbitConfig;
import com.hero.rabbitmq.domain.MessagePayLoad;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageProducer {
    private final RabbitTemplate rabbitTemplate;

    public void send(MessagePayLoad data) {
        log.info("Publishing message on Exchange: {}", data);

        // We send the object to Exchange using the MAIN_QUEUE as the routing key
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.MAIN_QUEUE, data);
    }
}