package com.mt.demo;

import org.activiti.spring.boot.SecurityAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
@MapperScan("com.mt.demo.dao")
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
