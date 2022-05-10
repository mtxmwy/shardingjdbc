package com.mt.demo.controller;

import com.mt.demo.event.updateOrder2H5MallEvent;
import com.mt.demo.model.ModelVaild;
import com.mt.demo.service.Person;
import com.mt.demo.service.SayService;
import com.mt.demo.tenant.TenantContextHolder;
import com.mt.demo.vo.InQueryAllScheduleVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;
import org.apache.shardingsphere.infra.hint.HintManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Async;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RestController
@Slf4j
public class HelloController {
    @Resource(name = "personB")
    Person person;

    @Autowired
    ApplicationEventPublisher publisher;

    @RequestMapping("/hello/first")
    public Object first(){
        return person.sayHello();
    }

    @RequestMapping("/doError")
    public Object error(){
        return 1/0;
    }

    @RequestMapping("/info")
    public Object getPerson(@RequestParam("id") Integer id){
        return person.getInfoById(id);
    }

    @RequestMapping("/infos")
    public Object getPersonById(@RequestParam("id") Integer id){

        return person.updateUserInfo(id);
    }


    @RequestMapping("/selectByName")
    public Object selectByName(@RequestParam("id") Integer id,@RequestParam("name") String name){

        return person.selectByName(id,name);
    }

    @RequestMapping("/testTransactionThrowExcep")
    public Object testTransactionThrowExcep(){
        return person.testTransactionThrowExcep();
    }


    @Autowired
    List<SayService> sayServiceList;

    @GetMapping("test")
    public void test() {
        log.info("====================");
        sayServiceList.forEach(SayService::say);
    }


    @GetMapping("async")
    public void async() {
        log.info("=========async===========");
       dothing();
    }

    @Async
    public void dothing(){
        log.info("dothind()");
    }

    @GetMapping("publisher")
    public void publisher() {
        log.info("=========publisher===========");
        publisher.publishEvent(new updateOrder2H5MallEvent("order1",1));

    }


    @GetMapping("transactional/publisher")
    @Transactional
    public void transactional() throws InterruptedException {
        log.info("=========publisher===========");
        person.updateUserInfo(1);
        publisher.publishEvent(new updateOrder2H5MallEvent("order1",1));
        TimeUnit.SECONDS.sleep(5);


    }

    @PostMapping("/schedule-list")
    public void scheduleList(@Validated @RequestBody  InQueryAllScheduleVo inQueryAllScheduleVo, BindingResult result) throws Exception {
        if(result.hasErrors()){
            log.info(result.getFieldError().getDefaultMessage());
            return;
        }
        StringBuilder sb=new StringBuilder();
        int[] nums = {1,2};
        for(int i=0;i<nums.length;i++){
            sb.append(nums[i]);
        }

        log.info(inQueryAllScheduleVo.toString());
    }

    @PostMapping("/model")
    public void javaModel(@Validated @RequestBody ModelVaild modelVaild, BindingResult result) throws Exception {
        if(result.hasErrors()){
            log.info("错误："+result.getFieldError().getDefaultMessage());
            return;
        }

    }



}
