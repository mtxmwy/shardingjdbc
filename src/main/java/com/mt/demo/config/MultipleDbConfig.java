package com.mt.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Data
@Configuration
@ConfigurationProperties(prefix = "shardingsphere")
public class MultipleDbConfig {

    private Map<String, DbSource> datasources;
    private Map<String, String> rules;
    private Map<String, String> tables;

    @Data
    public static class DbSource {
        private String url;
        private String username;
        private String password;
    }
}
