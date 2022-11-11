package com.mt.test.pattern;

import com.crazymakercircle.util.Logger;

/**
 * @Description TODO
 */
public class Main {

    public static void main(String[] args) {
        ProxyCondition condition =
                ProxyCondition.builder().bAddition(true).bFinance(false).bPromotion(true).discount(true).build();

        ChainOfResponsibilityClient client = new ChainOfResponsibilityClient();
        Result result = client.execute(condition);
        Logger.info("是否自动审核：{}, msg:{}",result.isAutoAudit(),result.getInfo());
    }
}
