package com.mt.test.pattern;

import com.crazymakercircle.util.Logger;

import java.util.Objects;

/**
 * @Description TODO
 */
public class AddtionAudit implements AutoAudit {
    @Override
    public Result deal(Chain chain) {
        ProxyCondition proxyCondition = chain.autoAudit();
        if(proxyCondition.getBAddition().equals(true)){
            return new Result(true,"无附加条件，判断结束，自动审核");
        }
        return new Result(false,"有附加条件，无法自动审核");
    }
}
