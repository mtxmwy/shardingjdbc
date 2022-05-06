package com.mt.demo;

import org.springframework.boot.SpringApplication;

public class CustomSpringApplication extends SpringApplication {
    @Override
    protected void logStartupInfo(boolean isRoot) {
        System.out.println("mt");
        super.logStartupInfo(isRoot);
    }
}
