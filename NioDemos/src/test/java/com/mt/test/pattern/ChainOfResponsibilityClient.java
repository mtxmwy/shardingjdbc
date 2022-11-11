package com.mt.test.pattern;

import java.awt.geom.PathIterator;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description TODO
 */
public class ChainOfResponsibilityClient {

    private ArrayList<AutoAudit> autoAduitList;

    public ChainOfResponsibilityClient() {

        autoAduitList = new ArrayList<>();
    }

    public void addAutoAduit(AutoAudit autoAudit){
        autoAduitList.add(autoAudit);
    }

    public Result execute(ProxyCondition proxyCondition){
        List<AutoAudit> arrayList = new ArrayList<>();

        arrayList.addAll(autoAduitList);
        arrayList.add(new discountAudit());
        arrayList.add(new FinanceAudit());
        arrayList.add(new PromotionAudit());
        arrayList.add(new AddtionAudit());

        RealAutoAudit realAutoAudit = new RealAutoAudit(proxyCondition,arrayList,0);
        return realAutoAudit.proceed(proxyCondition);
    }
}
