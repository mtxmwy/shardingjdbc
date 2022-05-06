package com.mt.demo.model;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class Sum {

    private Integer id;

    private Map<Integer,SumDetail> list;
}
