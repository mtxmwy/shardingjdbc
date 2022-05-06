package com.mt.demo.rabbitmq.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mt.demo.rabbitmq.entity.EventInfo;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.UnsupportedEncodingException;

@Log4j2
@Component
public class ModelConsumer {
    @Autowired
    private ObjectMapper objectMapper;


    @RabbitListener(queues = "${mq.fanout.queue.one.name}",containerFactory = "singleListenerContainer")
    public void consumeFanoutMsgOne(@Payload byte[] msg){
        try {
            EventInfo info = objectMapper.readValue(msg, EventInfo.class);
            log.info("fanoutExchange-one-消费消息：{}",info);
        } catch (Exception e) {
            log.error("消费发生异常：",e.fillInStackTrace());
        }

    }

    @RabbitListener(queues = "${mq.fanout.queue.two.name}",containerFactory = "singleListenerContainer")
    public void consumeFanoutMsgtwo(@Payload byte[] msg){
        try {
            EventInfo info = objectMapper.readValue(msg, EventInfo.class);
            log.info("fanoutExchange-two-消费消息：{}",info);
        } catch (Exception e) {
            log.error("消费发生异常：",e.fillInStackTrace());
        }

    }
}
