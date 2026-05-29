package com.hero.rabbitmq.consumer;

import com.hero.rabbitmq.config.RabbitConfig;
import com.hero.rabbitmq.domain.MessagePayLoad;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class Consumer {
    @RabbitListener(queues = {RabbitConfig.MAIN_QUEUE})
    public void receive(@Payload MessagePayLoad message) {
        log.info("Received message {}", message);

        if (message.getId() == 999) {
            throw new RuntimeException("Simulated error.");
        }

        delay();
    }
    private void delay() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
