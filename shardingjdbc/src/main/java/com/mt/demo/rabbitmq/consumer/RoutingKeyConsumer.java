package com.mt.demo.rabbitmq.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mt.demo.constants.RabbitMqConstant;
import com.rabbitmq.client.Channel;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class RoutingKeyConsumer {
    @Autowired
    private ObjectMapper objectMapper;



    @RabbitListener(bindings = @QueueBinding(value = @Queue(value = RabbitMqConstant.QUEUE_SYNC_ORDER_TO_OLD_ERP_FOR_CJD, durable = "true"),
            exchange = @Exchange(value = RabbitMqConstant.EXCHANGE_SYNC_ORDER_TO_OLD_ERP, durable = "true", type = "direct"), key =
            RabbitMqConstant.test_routing_key))
    public void consumeFanoutMsgOne(Channel channel, Message message){
        try {
            String json = new String(message.getBody());
            log.info("==>test从保存引用关系发送消息，接收参与活动的订单 {}", json);
        } catch (Exception e) {
            log.error("消费发生异常：",e.fillInStackTrace());
        }

    }

}
