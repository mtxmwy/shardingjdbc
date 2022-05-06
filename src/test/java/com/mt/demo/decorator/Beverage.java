package com.mt.demo.decorator;

import java.math.BigDecimal;

public abstract class Beverage {
    String description = "Unknown Beverage";
    abstract BigDecimal cost();
    public String getDescription(){

        return description;
    }
}
