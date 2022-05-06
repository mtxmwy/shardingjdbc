package com.mt.demo.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description TODO
 */

public class DelayQueueRabbitConfig {
  /*  //死信队列
    public static final String DLX_QUEUE = "queue.dlx";

    //死信交换机
    public static final String DLX_EXCHANGE = "exchange.dlx";

    //死信路由键
    public static final String DLX_ROUTING_KEY = "routingkey.dlx";

    //死信队列
    public static final String ORDER_QUEUE = "queue.order";

    //死信交换机
    public static final String ORDER_EXCHANGE = "exchange.order";

    //死信路由键
    public static final String ORDER_ROUTING_KEY = "routingkey.order";

    @Bean
    public Queue dlxQueue(){
        return new Queue(DLX_QUEUE,true);
    }

    @Bean
    public Exchange dlxExchange(){
        return new DirectExchange(DLX_EXCHANGE,true,false);
    }

    @Bean
    Binding bindingDLX(){
        return BindingBuilder.bind(dlxQueue()).to(dlxExchange()).with(DLX_ROUTING_KEY).noargs();
    }

    @Bean
    public Queue orderQueue(){
        Map<String, Object> params = new HashMap<>();
        params.put("x-dead-letter-exchange", DLX_EXCHANGE);
        params.put("x-dead-letter-routing-key", DLX_ROUTING_KEY);
        return new Queue(ORDER_QUEUE,true,false,false,params);
    }

    *//**
     * 订单交换机
     **//*
    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE, true, false);
    }
    *//**
     * 把订单队列和订单交换机绑定在一起
     **//*
    @Bean
    public Binding orderBinding() {
        return BindingBuilder.bind(orderQueue()).to(orderExchange()).with(ORDER_ROUTING_KEY);
    }
*/

}
