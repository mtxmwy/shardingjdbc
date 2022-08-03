package com.mt.demo.controller;

import com.mt.demo.config.XDelayedMessageConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description TODO
 */

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private RabbitTemplate rabbitTemplate;


//    @GetMapping("/sendMsg")
//    public String sendMessage(){
//        send("延迟消息睡10秒",10000+"");
//        send("延迟消息睡2秒",2000+"");
//        send("延迟消息睡5秒",5000+"");
//        return "ok";
//    }
//
//    private void send(String msg,String delayTime){
//        rabbitTemplate.convertAndSend(ORDER_EXCHANGE,ORDER_ROUTING_KEY,msg,message -> {
//            message.getMessageProperties().setExpiration(delayTime);
//            return message;
//        });
//    }

    @GetMapping("/sendManyMessage")
    public String sendManyMessage(){

        send("延迟消息睡10秒",10000);
        send("延迟消息睡2秒",2000);
        send("延迟消息睡5秒",5000);
        return "ok";
    }

    private void send(String msg, Integer delayTime){
        //将消息携带路由键值
        rabbitTemplate.convertAndSend(
                XDelayedMessageConfig.DELAYED_EXCHANGE,
                XDelayedMessageConfig.ROUTING_KEY,
                msg,
                message->{
                    message.getMessageProperties().setDelay(delayTime);
                    return message;
                });
    }
}
