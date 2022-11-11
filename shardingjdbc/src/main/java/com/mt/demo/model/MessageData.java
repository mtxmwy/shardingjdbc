package com.mt.demo.model;

import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author create by Linyus on 2018/10/31
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MessageData implements Serializable {
    private static final long serialVersionUID = -171729417887323381L;

    /**
     * 交换机
     */
    private String exchange;
    /**
     * 路由键
     */
    private String routingKey;
    /**
     * 队列名称
     */
    private String queue;
    /**
     * 发送内容
     */
    private String data;

    /**
     * 发送标志
     */
    private Boolean send;

    /**
     * 来源id
     */
    private Long sourceId;


    /**
     * 租户ID
     */
    private Integer tenantId;

    @Override
    public String toString() {
        return JSONUtil.toJsonStr(this);
    }

    public MessageData(String exchange, String routingKey, String queue, String data, Integer tenantId) {
        this.exchange = exchange;
        this.routingKey = routingKey;
        this.queue = queue;
        this.data = data;
        this.tenantId = tenantId;
    }


    public MessageData(String exchange, String routingKey, String queue, String data, Long sourceId, Integer tenantId) {
        this.exchange = exchange;
        this.routingKey = routingKey;
        this.queue = queue;
        this.data = data;
        this.sourceId = sourceId;
        this.tenantId = tenantId;
    }

}