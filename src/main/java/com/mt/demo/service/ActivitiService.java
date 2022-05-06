package com.mt.demo.service;

import com.mt.demo.model.Evection;
import lombok.extern.log4j.Log4j2;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Log4j2
public class ActivitiService {
    @Autowired
    private RuntimeService runtimeService;
    @Autowired
    private TaskService taskService;
    /**
     * start activiti process
     *
     * @return instance id
     */
    public String start() {
        ProcessInstance instance = runtimeService.startProcessInstanceByKey("gwEvection");

        return instance.getId();
    }

    public String startByVar() {
        Evection evection = new Evection();
        evection.setNum(3.0);
        Map<String,Object> variablesMap = new HashMap<>();
        variablesMap.put("evection",evection);
        ProcessInstance instance = runtimeService.startProcessInstanceByKey("myProject",variablesMap);

        return instance.getId();
    }
    /**
     * get user task list
     *
     * @param uid
     * @return user task list
     */
    public List<Task> getTask(String uid) {
        List<Task> tasks = taskService.createTaskQuery().taskAssignee(uid).list();
        return tasks;
    }

    public void getActivityId(String proInsId) {
        ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(proInsId).singleResult();
        if (null != processInstance) {
            log.info("该流程实例" + proInsId + "正在运行...  " + "当前活动的任务:" + processInstance.getActivityId());
        } else {
            log.info("当前的流程实例" + proInsId + " 已经结束！");
        }
    }

    public void completeTask(String taskId) {
        taskService.complete(taskId);
        log.info(taskId.concat("当前任务执行完毕"));
    }

    public void completeTaskByNum(String taskId) {
        Evection evection = new Evection();
        evection.setNum(2.0);
        Map<String,Object> variablesMap = new HashMap<>();
        variablesMap.put("evection",evection);
        taskService.complete(taskId,variablesMap);
        log.info(taskId.concat("当前任务执行完毕"));
    }

    public void delTask(String taskId){
        taskService.deleteTask(taskId);
        log.info(String.format("当前%s任务已经被删除",taskId));
    }
}
