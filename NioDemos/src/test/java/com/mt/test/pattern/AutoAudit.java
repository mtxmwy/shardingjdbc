package com.mt.test.pattern;

/**
 * @Description TODO
 */
public interface AutoAudit {

    Result deal(Chain chain);


    interface Chain{
        ProxyCondition autoAudit();

        Result proceed(ProxyCondition proxyCondition);
    }
}
