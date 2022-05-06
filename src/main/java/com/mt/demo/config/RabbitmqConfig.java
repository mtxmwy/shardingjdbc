package com.mt.demo.config;

import com.alibaba.druid.sql.visitor.functions.Bin;
import jdk.nashorn.internal.ir.ReturnNode;
import lombok.extern.log4j.Log4j2;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.amqp.SimpleRabbitListenerContainerFactoryConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
@Log4j2
public class RabbitmqConfig {
    //自动自动装配rabbitmq的链接工厂实例
    @Autowired
    private CachingConnectionFactory connectionFactory;

    //自动装配消息监听器所在的容器工厂配置类实例
    @Autowired
    private SimpleRabbitListenerContainerFactoryConfigurer factoryConfigurer;

    //定义读取配置文件的环境变量实例
    @Autowired
    private Environment environment;

    private static final String ROUTING_NAME="mq.basic.info.routing.key.name";


    /**
     * @Description: 下面为单一消费者实例配置
     * @Author:      mutong
     * @CreateDate:  2021/4/6 10:44
     * @UpdateUser:  mutong
     * @UpdateDate:  2021/4/6 10:44
     */
    @Bean(name ="singleListenerContainer")
    public SimpleRabbitListenerContainerFactory listenerContainer(){
        //定义消息监听器所在的容器工厂
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        //设置容器工厂所用的实例
        factory.setConnectionFactory(connectionFactory);
        //设置消息在传输中的格式，在这里采用JSON的格式进行传输
        factory.setMessageConverter(new Jackson2JsonMessageConverter());

        //设置并发消费者实例的初始数量。
        factory.setConcurrentConsumers(1);
        factory.setMaxConcurrentConsumers(1);
        factory.setPrefetchCount(1);
        return factory;
    }

    @Bean(name ="multiListenerContainer")
    public SimpleRabbitListenerContainerFactory multiListenerContainer(){
        //定义消息监听器所在的容器工厂
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        //设置容器工厂所用的实例
        factoryConfigurer.configure(factory,connectionFactory);
        //设置消息在传输中的格式，在这里采用JSON的格式进行传输
        factory.setMessageConverter(new Jackson2JsonMessageConverter());

        //设置消息的确认消费模式。none表示不需要确认消费
        factory.setAcknowledgeMode(AcknowledgeMode.NONE);

        //设置并发消费者实例的初始数量。
        factory.setConcurrentConsumers(10);
        factory.setMaxConcurrentConsumers(15);
        factory.setPrefetchCount(10);
        return factory;
    }

    @Bean
    public RabbitTemplate rabbitTemplate(){
        //设置发送消息后进行确认
        connectionFactory.setPublisherConfirms(true);
        //发送消息后返回确认消息
        connectionFactory.setPublisherReturns(true);

        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);

        rabbitTemplate.setMandatory(true);

        rabbitTemplate.setConfirmCallback(new RabbitTemplate.ConfirmCallback() {
            @Override
            public void confirm(CorrelationData correlationData, boolean ack, String cause) {
                log.info("发送消息成功：correlationData({}),ack({}),cause({})",correlationData,ack,cause);
            }
        });

        rabbitTemplate.setReturnCallback(new RabbitTemplate.ReturnCallback() {
            @Override
            public void returnedMessage(Message message, int replyCode, String replyText, String exchange,
                                        String routingKey) {
                log.info("消息丢失：exchange（{}）,route({}),replyCode({}),replyText({}),message:{}",exchange,routingKey,
                        replyCode,replyText,message);
            }
        });
        return rabbitTemplate;
    }

    //direct

    @Bean(name = "basicQueue")
    public Queue basicQueue(){
        return new Queue(environment.getProperty("mq.basic.info.queue.name"),true);
    }

    @Bean
    public DirectExchange basicExchange(){
        return new DirectExchange(environment.getProperty("mq.basic.info.exchange.name"),true,false);
    }

    @Bean
    public Binding basicBinding(){
        return BindingBuilder.bind(basicQueue()).to(basicExchange()).with(environment.getProperty(ROUTING_NAME));
    }

    //fanoutExchange
    //创建队列1
    @Bean(name = "fanoutQueueOne")
    public Queue fanoutQueueOne(){
        return new Queue(environment.getProperty("mq.fanout.queue.one.name"),true);
    }

    //创建队列2
    @Bean(name = "fanoutQueueTwo")
    public Queue fanoutQueueTwo(){
        return new Queue(environment.getProperty("mq.fanout.queue.two.name"),true);
    }

    //创建交换机-fanoutExchange
    @Bean
    public FanoutExchange fanoutExchange(){
        return new FanoutExchange(environment.getProperty("mq.fanout.exchange.name"),true,false);
    }

    @Bean
    public Binding fanoutBindingOne(){
        return BindingBuilder.bind(fanoutQueueOne()).to(fanoutExchange());
    }

    @Bean
    public Binding fanoutBindTwo(){
        return BindingBuilder.bind(fanoutQueueTwo()).to(fanoutExchange());
    }


}
