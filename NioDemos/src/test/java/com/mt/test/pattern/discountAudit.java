package com.mt.test.pattern;

import com.crazymakercircle.util.Logger;

import java.util.Objects;

/**
 * @Description TODO
 */
public class discountAudit implements AutoAudit {
    @Override
    public Result deal(Chain chain) {
        ProxyCondition proxyCondition = chain.autoAudit();
        if(proxyCondition.getDiscount().equals(true)){
            Logger.info("价格大于9折，判断下一个条件");
            return chain.proceed(proxyCondition);
        }
        return new Result(false,"价格小于9折，无法自动审核");
    }

}
