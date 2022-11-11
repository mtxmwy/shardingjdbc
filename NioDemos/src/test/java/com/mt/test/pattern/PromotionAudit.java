package com.mt.test.pattern;

import com.crazymakercircle.util.Logger;

/**
 * @Description TODO
 */
public class PromotionAudit implements AutoAudit {
    @Override
    public Result deal(Chain chain) {
        ProxyCondition proxyCondition = chain.autoAudit();
        if(proxyCondition.getBPromotion().equals(true)){
            Logger.info("未参与活动，判断下一个条件");
            return chain.proceed(proxyCondition);
        }
        return new Result(false,"参与了活动，无法自动审核");
    }

}
