package com.mt.demo.utils;


import com.mt.demo.constants.RabbitMqConstant;
import com.mt.demo.model.MessageData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.mail.SimpleMailMessage;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * @author create by Linyus 2018/10/30 0030 19:19
 */
@Slf4j
public class RabbitMqUtil {

    /**
     * 队列长度
     */
    private static final int QUERY_LENGTH = 1000;
    /**
     * 队列
     */
    private static final BlockingQueue<SimpleMailMessage> queue = new ArrayBlockingQueue<>(QUERY_LENGTH);

    public static final String MSG_REDIS_KEY_PREFIX = "RABBIT_MQ_ERR_MSG:";

    public static final String MSG_SUCCESS_REDIS_KEY_PREFIX = "RABBIT_MQ_SUCCESS_MSG:";

    /**
     * 信息确认/丢弃失败重试次数
     */
    private static final int RETRY_TIME = 1000;



    /**
     * 发送消息  交换机和队列必须有一个不能为空   包含消息来源字段
     *
     * @param rabbitTemplate MQ模板工具
     * @param exchange       交换机
     * @param routingKey     路由key    可以为空
     * @param queue          队列
     * @param msg            消息内容
     * @param sourceId       消息来源
     */
    public static void sendMessage(RabbitTemplate rabbitTemplate, String exchange, String routingKey, String queue, String msg, Long sourceId) {
        ParamUtil.nonNull(msg);
        ParamUtil.nonNull(rabbitTemplate);
        ParamUtil.nonNull(exchange);
        CorrelationData data = new CorrelationData(new MessageData(exchange, routingKey, queue, msg, sourceId, 1).toString());
        MessageProperties messageProperties = new MessageProperties();
        messageProperties.setContentType("application/json");
        Message message = new Message(msg.getBytes(), messageProperties);
        log.info("【开始发送消息】交换机exchange={}, 路由键routingKey={}, 队列queue={}, 来源SourceId={} 消息内容:{}",
                exchange, routingKey, queue, sourceId, subInfo(exchange, msg));
        // 发送消息
        rabbitTemplate.convertAndSend(exchange, routingKey, message, data);
        log.info("【消息发送成功】交换机exchange={}, 路由键routingKey={}, 队列queue={}, 来源SourceId={} 消息内容:{}",
                exchange, routingKey, queue, sourceId, subInfo(exchange, msg));
    }


    /**
     * 发送消息, 不包含消息来源
     *
     * @param rabbitTemplate MQ模板工具
     * @param exchange       交换机
     * @param routingKey     路由key    可以为空
     * @param queue          队列
     * @param msg            消息内容
     */
    public static void sendMessage(RabbitTemplate rabbitTemplate, String exchange, String routingKey, String queue, String msg) {
        sendMessage(rabbitTemplate, exchange, routingKey, queue, msg, null);
    }

    /**
     * 发送信息(包含路由键)
     */
    public static void sendMessage(RabbitTemplate rabbitTemplate, String exchange, String routingKey, String msg) {
        ParamUtil.nonNull(exchange);
        ParamUtil.nonNull(routingKey);
        sendMessage(rabbitTemplate, exchange, routingKey, null, msg, null);
    }


    /**
     * 截取信息
     */
    private static String subInfo(String exchangeOrQueue, String msg) {
        if (RabbitMqConstant.EXCHANGE_SEND_EX_MAIL.equals(exchangeOrQueue) || RabbitMqConstant.QUEUE_ACCESS_EX_MAIL.equals(exchangeOrQueue)) {
            return "";
        }
        return msg != null && msg.length() > 500 ? msg.substring(0, 500) : msg;
    }



}