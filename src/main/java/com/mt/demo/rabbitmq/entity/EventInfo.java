package com.mt.demo.rabbitmq.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

@Data
@ToString
@AllArgsConstructor
public class EventInfo implements Serializable {

    private Integer id;
    private String module;
    private String name;
    private String desc;

    public EventInfo(){}
}
