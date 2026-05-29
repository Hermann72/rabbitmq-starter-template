package com.hero.rabbitmq.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String MAIN_QUEUE = "hero.main.queue";
    public static final String DLQ_QUEUE = "hero.main.dlq"; // Dead Letter Queue
    public static final String EXCHANGE = "hero.main.exchange";

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }
    @Bean
    public Queue mainQueue() {
        return QueueBuilder.durable(MAIN_QUEUE)
                .withArgument("x-dead-letter-exchange", "") // DLX by default
                .withArgument("x-dead-letter-routing-key", DLQ_QUEUE)
                .build();
    }
    @Bean
    public Queue deadLetterQueue() {
        return new Queue(DLQ_QUEUE);
    }
    @Bean
    public Binding binding() {
        return BindingBuilder.bind(mainQueue()).to(exchange()).with(MAIN_QUEUE);
    }
}
