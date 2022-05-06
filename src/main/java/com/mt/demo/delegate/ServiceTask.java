package com.mt.demo.delegate;

import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.Expression;
import org.activiti.engine.delegate.JavaDelegate;

public class ServiceTask implements JavaDelegate {
    private Expression text1;

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        System.out.println("serviceTask已经执行已经执行！");

        String value1 = (String) text1.getValue(delegateExecution);

        System.out.println(value1);

        delegateExecution.setVariable("var1", new StringBuffer(value1).reverse().toString());
    }

}
