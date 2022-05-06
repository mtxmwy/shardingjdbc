package com.mt.demo.rabbitmq.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.UnsupportedEncodingException;

@Log4j2
@Component
public class BasicConsumer {
    @Autowired
    private ObjectMapper objectMapper;


    @RabbitListener(queues = "${mq.basic.info.queue.name}",containerFactory = "singleListenerContainer")
    public void consumeMsg(@Payload byte[] msg){
        try {
            String message = new String(msg, "utf-8");
            log.info("消费消息：{}",message);
        } catch (UnsupportedEncodingException e) {
            log.error("消费发生异常：",e.fillInStackTrace());
        }

    }
}
