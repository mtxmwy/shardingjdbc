package com.mt.demo.abstractTest;

import java.util.HashMap;
import java.util.Map;

public class test {

    private static Map<String,PaymentAbstact> map = new HashMap<>();
    static {
        map.put(PromotionKey.LIJIAN,new chinaumsPayment());
        map.put(PromotionKey.FANXIAN,new posPayment());
    }

    public static void main(String[] args) {
        String type = PromotionKey.LIJIAN;
        PaymentAbstact paymentAbstact = map.get(type);
        paymentAbstact.posAccount();

    }



    private interface PromotionKey{
        String LIJIAN="LIJIAN";
        String FANXIAN="FANXIAN";
    }
}
