package com.mt.test.pattern;

import java.util.List;

/**
 * @Description TODO
 */
public class RealAutoAudit implements AutoAudit.Chain {

    private ProxyCondition condition;

    private List<AutoAudit> autoAuditList;

    private int index;

    public RealAutoAudit(ProxyCondition condition, List<AutoAudit> autoAuditList, int index) {
        this.condition = condition;
        this.autoAuditList = autoAuditList;
        this.index = index;
    }

    @Override
    public ProxyCondition autoAudit() {
        return condition;
    }

    @Override
    public Result proceed(ProxyCondition proxyCondition) {

        Result proceed = null;
        if(autoAuditList.size() > index){
            RealAutoAudit realAutoAudit = new RealAutoAudit(proxyCondition,autoAuditList,index+1);
            AutoAudit autoAudit = autoAuditList.get(index);
            proceed = autoAudit.deal(realAutoAudit);

        }
        return proceed;
    }
}
