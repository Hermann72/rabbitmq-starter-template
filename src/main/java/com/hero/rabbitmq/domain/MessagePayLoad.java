package com.hero.rabbitmq.domain;

import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessagePayLoad implements Serializable {

    private static final long serialVersionUID = 1L;

    private long id;
    private String message;
    private LocalDateTime createdAt;
}
