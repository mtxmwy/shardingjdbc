package com.mt.demo.model;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Description TODO
 */
@Data

public class ProxyAmountOrder{

    // = "承接单号")
    private String orderNo;
    // = "订单金额")
    private BigDecimal totalPrice;

    // = "应收金额")
    private BigDecimal actualPrice;

}
