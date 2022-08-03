package com.mt.demo.model;

import lombok.Data;

import java.util.Map;

@Data
public class Sum {

    private Integer id;

    private Map<Integer,SumDetail> list;
}
