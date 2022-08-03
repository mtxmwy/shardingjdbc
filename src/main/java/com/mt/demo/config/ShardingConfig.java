package com.mt.demo.config;

import com.alibaba.druid.pool.DruidDataSource;
import com.mt.demo.utils.shardingarithmetic.HintShardingKeyAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.mapping.DatabaseIdProvider;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.shardingsphere.driver.api.ShardingSphereDataSourceFactory;
import org.apache.shardingsphere.infra.config.algorithm.ShardingSphereAlgorithmConfiguration;
import org.apache.shardingsphere.sharding.api.config.ShardingRuleConfiguration;
import org.apache.shardingsphere.sharding.api.config.rule.ShardingTableRuleConfiguration;
import org.apache.shardingsphere.sharding.api.config.strategy.sharding.HintShardingStrategyConfiguration;
import org.apache.shardingsphere.sharding.api.config.strategy.sharding.NoneShardingStrategyConfiguration;
import org.apache.shardingsphere.sharding.api.config.strategy.sharding.StandardShardingStrategyConfiguration;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer;
import org.mybatis.spring.boot.autoconfigure.MybatisAutoConfiguration;
import org.mybatis.spring.boot.autoconfigure.MybatisProperties;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ResourceLoader;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.*;

/**
 * @Description TODO
 */
@Slf4j
@Configuration
public class ShardingConfig extends MybatisAutoConfiguration {


    private final MultipleDbConfig multipleDbConfig;


    public ShardingConfig(MybatisProperties properties, ObjectProvider<Interceptor[]> interceptorsProvider, ResourceLoader resourceLoader, ObjectProvider<DatabaseIdProvider> databaseIdProvider, ObjectProvider<List<ConfigurationCustomizer>> configurationCustomizersProvider,
                          MultipleDbConfig multipleDbConfig) {
        super(properties, interceptorsProvider, resourceLoader, databaseIdProvider, configurationCustomizersProvider);
        this.multipleDbConfig = multipleDbConfig;
    }




    @Bean("shardingDataSource")
    public DataSource getDataSource() throws SQLException {
        // 配置真实数据源
        Map<String, MultipleDbConfig.DbSource> dbs = multipleDbConfig.getDatasources();
        Map<String, DataSource> dataSourceMap = new HashMap<>(dbs.size());
        for (String dbName : dbs.keySet()) {
            MultipleDbConfig.DbSource dbConfig = dbs.get(dbName);
            DruidDataSource dataSource = new DruidDataSource();
            dataSource.setDriverClassName("com.mysql.jdbc.Driver");
            dataSource.setUrl(dbConfig.getUrl());
            dataSource.setUsername(dbConfig.getUsername());
            dataSource.setPassword(dbConfig.getPassword());
            dataSourceMap.put(dbName, dataSource);
        }

        // 配置分片规则
        ShardingRuleConfiguration shardingRuleConfig = new ShardingRuleConfiguration();

        // 遍历表的固定映射：表table1到数据源db0访问，表table2到数据源db1访问
        Map<String, String> rules = multipleDbConfig.getRules();
        for (final String table : rules.keySet()) {
            // 配置添加 t_order 表规则
            final String actualDataNodes =  rules.get(table);
            ShardingTableRuleConfiguration ShardingTableRuleConfiguration = new ShardingTableRuleConfiguration(table,
                    actualDataNodes);
            ShardingTableRuleConfiguration.setTableShardingStrategy(new StandardShardingStrategyConfiguration("create_time",
                    "customTableSharding"));
            shardingRuleConfig.getTables().add(ShardingTableRuleConfiguration);
        }

        // 配置 sharding_table 表的访问，需要自定义实现分库和分表算法
//        ShardingTableRuleConfiguration ShardingTableRuleConfiguration = new ShardingTableRuleConfiguration("user",
//                "ds$->{1..2}.user_20$->{20..22}");
//        ShardingTableRuleConfiguration.setTableShardingStrategy(new StandardShardingStrategyConfiguration("create_time",
//                "customTableSharding"));

        Map<String, String> tables = multipleDbConfig.getTables();
        for (String hintTable : tables.keySet()) {
            final String actualDataNodes =  tables.get(hintTable);
            ShardingTableRuleConfiguration ShardingTableRuleConfiguration = new ShardingTableRuleConfiguration(hintTable,
                    actualDataNodes);
            ShardingTableRuleConfiguration.setTableShardingStrategy(new HintShardingStrategyConfiguration("customDbSharding"));
            shardingRuleConfig.getTables().add(ShardingTableRuleConfiguration);
        }


        shardingRuleConfig.setDefaultDatabaseShardingStrategy(new HintShardingStrategyConfiguration("customDbSharding"));



        // 配置分库算法
        Properties dbShardingAlgorithmProps = new Properties();
        dbShardingAlgorithmProps.setProperty("strategy", "HINT");
        dbShardingAlgorithmProps.setProperty("algorithmClassName", "com.mt.demo.utils.shardingarithmetic.CustomDbSharding");
        shardingRuleConfig.getShardingAlgorithms().put("customDbSharding", new ShardingSphereAlgorithmConfiguration("CLASS_BASED", dbShardingAlgorithmProps));

        // 配置分表算法
        Properties tableShardingAlgorithmProps = new Properties();
        tableShardingAlgorithmProps.setProperty("strategy", "standard");
        tableShardingAlgorithmProps.setProperty("algorithmClassName", "com.mt.demo.utils.shardingarithmetic.CustomTableSharding");
        shardingRuleConfig.getShardingAlgorithms().put("customTableSharding", new ShardingSphereAlgorithmConfiguration("CLASS_BASED", tableShardingAlgorithmProps));

        // 开启Sql日志
        final Properties properties = new Properties();
        properties.setProperty("sql-show", "true");

        // 创建 ShardingSphereDataSource
        return ShardingSphereDataSourceFactory.createDataSource(dataSourceMap, Collections.singleton(shardingRuleConfig), properties);
    }

    @Override
    @Bean("sqlSessionFactory")
    public SqlSessionFactory sqlSessionFactory(@Qualifier("dataSource")DataSource dataSource) throws Exception {
        return super.sqlSessionFactory(getDataSource());
    }

    @Override
    @Bean("sqlSessionTemplate")
    public SqlSessionTemplate sqlSessionTemplate(@Qualifier("sqlSessionFactory")SqlSessionFactory sqlSessionFactory) {
        return super.sqlSessionTemplate(sqlSessionFactory);
    }

}
