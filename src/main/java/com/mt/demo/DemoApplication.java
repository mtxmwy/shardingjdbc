package com.mt.demo;

import com.mt.demo.config.MigrateConfig;
import com.sun.glass.ui.Application;
import net.javacrumbs.shedlock.spring.annotation.EnableSchedulerLock;
import org.activiti.spring.SpringProcessEngineConfiguration;
import org.activiti.spring.boot.SecurityAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class} )
@MapperScan("com.mt.demo.dao")
@EnableBatchProcessing
@EnableConfigurationProperties(value = {MigrateConfig.class})
@EnableScheduling
@EnableSchedulerLock(defaultLockAtMostFor = "30s")
public class DemoApplication {

	public static void main(String[] args) {
//		SpringApplication app = new CustomSpringApplication();
//		app.setLogStartupInfo(false);
//		app.setApplicationStartup(new BufferingApplicationStartup(2048));
//		app.run(DemoApplication.class, args);

		SpringApplication.run(DemoApplication.class, args);
//		ApplicationContext ac = new FileSystemXmlApplicationContext("applicationContext.xml");
//		ac.getBean("userService");
	}

}
