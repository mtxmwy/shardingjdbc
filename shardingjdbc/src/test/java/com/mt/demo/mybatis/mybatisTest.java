package com.mt.demo.mybatis;

import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionManager;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.sql.Statement;
import java.util.List;

/**
 * @Description TODO
 */
@SpringBootTest
@RunWith(SpringRunner.class)
public class mybatisTest {

    @Autowired
    SqlSession sqlSession;

    @Test
    public void test(){

        List<Object> objects = sqlSession.selectList("select * from test2");
        System.out.println(objects.size());


    }
}
