package com.mt.demo.listener;

import lombok.extern.log4j.Log4j2;
import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.TaskListener;

@Log4j2
public class MyTaskListen implements TaskListener {
    @Override
    public void notify(DelegateTask delegateTask) {
        log.info(delegateTask.getId() + " name:"+delegateTask.getName());
        if ( "出差申请".equals(delegateTask.getName()) && "create".equals(delegateTask.getEventName())) {
            //指派任务负责人
            delegateTask.setAssignee("张三");
        }else {
            delegateTask.setAssignee("李四");
        }
    }
}
