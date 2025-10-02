package com.bibliotecaprestamosms.service;

import com.bibliotecaprestamosms.config.RabbitConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ServicioRabbitProducer {

    private final RabbitTemplate rabbitTemplate;

    public ServicioRabbitProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(String orderMessage) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE_NAME,
                RabbitConfig.ROUTING_KEY,
                orderMessage
        );
        System.out.println(" Mensaje enviado con Rabbit: " + orderMessage);
    }
}
