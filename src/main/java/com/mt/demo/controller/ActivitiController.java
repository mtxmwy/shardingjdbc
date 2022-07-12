package com.mt.demo.controller;

import com.mt.demo.constants.CommonConstants;
import com.mt.demo.model.TaskRepresentation;
import com.mt.demo.service.ActivitiService;
import com.mt.demo.tenant.TenantContextHolder;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.ProcessEngines;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.task.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.ContentHandler;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "activiti")
public class ActivitiController {
    @Autowired
    private ActivitiService service;
    @RequestMapping(value = "deploy", method = RequestMethod.GET)
    public String deploy() {
        ProcessEngine processEngine = ProcessEngines.getDefaultProcessEngine();
        if(TenantContextHolder.getTenantId() == CommonConstants.TENANT_ID_1){
            Deployment deployment = processEngine.getRepositoryService().createDeployment().addClasspathResource("processes/gwEvection.bpmn").deploy();

            System.out.println("部署ID:" + deployment.getId());
            System.out.println("部署名称:" + deployment.getName());
        }
        if(TenantContextHolder.getTenantId() == CommonConstants.TENANT_ID_2){
            Deployment deployment = processEngine.getRepositoryService().createDeployment().addClasspathResource("processes/test.bpmn").deploy();

            System.out.println("部署ID:" + deployment.getId());
            System.out.println("部署名称:" + deployment.getName());
        }

        return "陈宫";
    }


    @RequestMapping(value = "start", method = RequestMethod.GET)
    public String start() {

        return service.start();
    }

    @RequestMapping(value = "startByVar", method = RequestMethod.GET)
    public String startByVar() {
        return service.startByVar();
    }

    @RequestMapping(value = "task", method = RequestMethod.GET)
    public List<TaskRepresentation> getTask(@RequestParam(value = "uid") String uid) {
        List<Task> tasks = service.getTask(uid);
        List<TaskRepresentation> dtos = new ArrayList<>();
        for (Task task : tasks) {
            dtos.add(new TaskRepresentation(task.getId(), task.getName()));
        }
        return dtos;
    }

    @RequestMapping(value = "task/del",method = RequestMethod.GET)
    public void taskDelById(@RequestParam(value = "id") String id){
        service.delTask(id);
    }

    @RequestMapping(value = "state",method = RequestMethod.GET)
    public void getProcessInstanceState(@RequestParam(value = "id") String id){
        service.getActivityId(id);
    }

    @RequestMapping(value = "task/complete",method = RequestMethod.GET)
    public void completeTask(@RequestParam(value = "id") String taskId){
        service.completeTask(taskId);
    }

    @RequestMapping(value = "task/complete/num",method = RequestMethod.GET)
    public void completeTaskByNum(@RequestParam(value = "id") String taskId){
        service.completeTaskByNum(taskId);
    }

    @RequestMapping(value = "task/history",method = RequestMethod.GET)
    public void history(){
        service.history();
    }
}
