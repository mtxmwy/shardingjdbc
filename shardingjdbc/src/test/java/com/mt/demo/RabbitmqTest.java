package com.mt.demo;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mt.demo.constants.RabbitMqConstant;
import com.mt.demo.rabbitmq.entity.EventInfo;
import com.mt.demo.rabbitmq.publisher.BasicPublisher;
import com.mt.demo.rabbitmq.publisher.ModelPublisher;
import com.mt.demo.utils.RabbitMqUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest
@RunWith(SpringRunner.class)
@ActiveProfiles(value = "dev")
public class RabbitmqTest {

    @Autowired
    BasicPublisher basicPublisher;

    @Autowired
    ObjectMapper objectMapper;


    @Autowired
    ModelPublisher modelPublisher;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    public void test() throws Exception{
        String msg = "这是一串字符创";
        basicPublisher.sendMsg(msg);
    }


    @Test
    public void test2() throws Exception{
        EventInfo info = new EventInfo(1,"增删查改模块","基于fanoutExchage的消息模型","消息模型");
        modelPublisher.sendMsg(info);
    }


    @Test
    public void testRoutingkey() throws Exception{
        //发送MQ
        EventInfo info = new EventInfo(1,"增删查改模块","基于fanoutExchage的消息模型","消息模型");
        String msg = JSON.toJSONString(info);
        RabbitMqUtil.sendMessage(rabbitTemplate, RabbitMqConstant.EXCHANGE_SYNC_ORDER_TO_OLD_ERP,
                RabbitMqConstant.test_routing_key, msg);
    }
}
