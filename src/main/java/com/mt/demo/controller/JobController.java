package com.mt.demo.controller;

import com.mt.demo.task.PayRecordTask;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.configuration.DuplicateJobException;
import org.springframework.batch.core.configuration.JobRegistry;
import org.springframework.batch.core.configuration.support.ReferenceJobFactory;
import org.springframework.batch.core.explore.JobExplorer;
import org.springframework.batch.core.launch.support.SimpleJobOperator;
import org.springframework.batch.support.PropertiesConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.PostConstruct;
import java.util.Properties;
import java.util.Set;

@RestController
@RequestMapping(value = "job")
@Slf4j
public class JobController {

    private Long executePayRecordId;
    @Autowired
    private SimpleJobOperator jobOperator;

    @Autowired
    private Job migratePayRecordJob;
    @Autowired
    private JobRegistry registry;
    @Autowired
    private PayRecordTask task;

    @Autowired
    private JobExplorer jobExplorer;

    @PostMapping(value = "migratePayRecordJob")
    @SneakyThrows
    public ResponseEntity<String> migratePayRecordJob() {
        task.migratePayRecord();
        return ResponseEntity.ok("操作成功！");
    }

    @PostConstruct
    public void registry() throws DuplicateJobException {
        ReferenceJobFactory factory = new ReferenceJobFactory(migratePayRecordJob);
        registry.register(factory);
    }

    @PostMapping(value = "restartJob")
    @SneakyThrows
    public ResponseEntity<String> restartJob() {
        Assert.notNull(executePayRecordId, "执行id不能为空！");
        jobOperator.restart(executePayRecordId);
        log.info("请求到了");
        return ResponseEntity.ok("操作成功");
    }

    @PostMapping(value = "splitPayRecord")
    @SneakyThrows
    public ResponseEntity<String> splitPayRecord() {
        task.splitPayRecord();
        return ResponseEntity.ok("操作成功！");
    }

    @PostMapping(value = "startJob")
    @SneakyThrows
    public ResponseEntity<String> startJob() {
        Properties properties = new Properties();
        properties.put("minId", "20");
        properties.put("maxId", "50");
        executePayRecordId = jobOperator.start("migratePayRecordJob", PropertiesConverter.propertiesToString(properties));
        return ResponseEntity.ok("操作成功");
    }

    @PostMapping(value = "stopJob/{jobId}")
    @SneakyThrows
    public ResponseEntity<String> stopJob(@PathVariable("jobId") Long jobId) {
        Set<JobExecution> jobExecutionsSet= jobExplorer.findRunningJobExecutions("processJob");
        for (JobExecution jobExecution:jobExecutionsSet) {
            System.err.println("job status : "+ jobExecution.getStatus());
            if (jobExecution.getStatus()== BatchStatus.STARTED|| jobExecution.getStatus()== BatchStatus.STARTING || jobExecution.getStatus()== BatchStatus.STOPPING){
                jobOperator.stop(jobExecution.getId());
                System.out.println("###########Stopped#########");
            }
        }
        executePayRecordId = jobId;
        Assert.notNull(executePayRecordId, "执行id不能为空！");
        jobOperator.stop(executePayRecordId);
        return ResponseEntity.ok("操作成功");
    }

}
