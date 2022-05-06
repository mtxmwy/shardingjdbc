package com.mt.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mt.demo.rabbitmq.entity.EventInfo;
import com.mt.demo.rabbitmq.publisher.BasicPublisher;
import com.mt.demo.rabbitmq.publisher.ModelPublisher;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest
@RunWith(SpringRunner.class)
public class RabbitmqTest {

    @Autowired
    BasicPublisher basicPublisher;

    @Autowired
    ObjectMapper objectMapper;


    @Autowired
    ModelPublisher modelPublisher;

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
}
