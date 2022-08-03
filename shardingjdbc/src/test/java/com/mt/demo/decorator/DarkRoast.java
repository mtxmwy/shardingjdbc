package com.mt.demo.decorator;

import java.math.BigDecimal;

public class DarkRoast extends Beverage {

    public DarkRoast(){
        description ="DarkRoast";
    }

    @Override
    BigDecimal cost() {
        return new BigDecimal("3.00");
    }
}
