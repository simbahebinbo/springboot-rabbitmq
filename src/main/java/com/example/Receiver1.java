package com.example;

import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "hello1", containerFactory="firstFactory")
public class Receiver1 {

    @RabbitHandler
    public void process(String hello) {
        System.out.println("Receiver first hello1 : " + hello);
    }

}
