package com.mt.test.pattern;

import com.crazymakercircle.util.Logger;

/**
 * @Description TODO
 */
public class FinanceAudit implements AutoAudit {
    @Override
    public Result deal(Chain chain) {
        ProxyCondition proxyCondition = chain.autoAudit();
        if(proxyCondition.getBFinance().equals(true)){
            Logger.info("未有财税业务，判断下一个条件");
            return chain.proceed(proxyCondition);
        }
        return new Result(false,"含有财税业务，无法自动审核");
    }
}
