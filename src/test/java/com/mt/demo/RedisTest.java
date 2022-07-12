package com.mt.demo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mt.demo.model.Evection;
import com.mt.demo.model.Fruit;
import com.mt.demo.model.Person;
import com.mt.demo.model.Student;
import lombok.extern.log4j.Log4j2;
import org.activiti.engine.ManagementService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricVariableInstance;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.*;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@SpringBootTest
@RunWith(SpringRunner.class)
@Log4j2
public class RedisTest {

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ManagementService managementService;

    @Test
    public void one(){
        log.info("开始");
        final  String key="redis:template:one:string";
        final String content = "字符创信息";
        ValueOperations valueOperations = redisTemplate.opsForValue();
        valueOperations.set(key,content);
        Object resutl = valueOperations.get(key);
        log.info("取出信息：{}",resutl);
    }

    @Test
    public void two() throws JsonProcessingException {
        log.info("---------开始---------------");

        Evection evection = new Evection();
        evection.setNum(3.0);
        evection.setEvectionName("请假申请");

        ValueOperations valueOperations = redisTemplate.opsForValue();

        final  String key="redis:template:one:string";
        final String content = objectMapper.writeValueAsString(evection);
        valueOperations.set(key,content);
        log.info("写入缓存对象信息：{}" ,evection);

        Object result = valueOperations.get(key);
        if(null != result){
            Evection resultEvc = objectMapper.readValue(result.toString(), Evection.class);
            log.info("读取缓存内容并反序列化的结果：{}",resultEvc);
        }

    }
    @Test
    public void three() throws JsonProcessingException {
        log.info("---------开始StringRedisTemplate---------------");

        final  String key="redis:three";
        final String content = "StringRedisTemplate测试";

        ValueOperations<String, String> stringStringValueOperations = stringRedisTemplate.opsForValue();
        stringStringValueOperations.set(key,content);
        log.info("写入缓存内容：{}" ,content);

        Object result = stringStringValueOperations.get(key);

        log.info("读取内容：{}",result);
    }

    @Test
    public void listtwo(){

        List<Person> list = new ArrayList<>();
        list.add(new Person(1,21,"修罗","debug","火星"));
        list.add(new Person(2,22,"大圣","jack","水帘洞"));
        list.add(new Person(3,23,"盘古","Lee","上古"));

        log.info("构造好的对象：{}",list);

        final String key = "redis:test:2";
        ListOperations listOperations = redisTemplate.opsForList();
        for (Person person : list) {
            listOperations.leftPush(key,person);
        }

        Object res = listOperations.rightPop(key);
        Person resP;
        while (res != null){
            resP = (Person) res;
            log.info("当前数据：{}",resP);
            res = listOperations.rightPop(key);
        }
    }

    @Test
    public void five(){
        List<Student> students = new ArrayList<>();
        List<Fruit> fruits = new ArrayList<>();

        students.add(new Student("10010","debug","大圣"));
        students.add(new Student("10011","jack","修罗"));
        students.add(new Student("10012","sam","上古"));

        fruits.add(new Fruit("apple","红色"));
        fruits.add(new Fruit("orange","橙色"));
        fruits.add(new Fruit("banana","黄色"));

        final String sKey = "redis:test:5";
        final String fKey = "redis:test:6";
        HashOperations hashOperations = redisTemplate.opsForHash();

        for (Student student : students) {
            hashOperations.put(sKey,student.getId(),student);
        }

        for (Fruit fruit : fruits) {
            hashOperations.put(fKey, fruit.getName(),fruit);
        }

        Map<String,Student> sMap = hashOperations.entries(sKey);
        log.info("获取学生对象列表：{}",sMap);
        Map<String,Fruit> fMap = hashOperations.entries(fKey);
        log.info("获取水果对象列表：{}",fMap);
        
        String sFiled = "10012";
        Student s = (Student) hashOperations.get(sKey, sFiled);
        log.info("获取指定的学生对象：{}->{}",sFiled,s);

        String fFiled ="apple";

        Fruit f = (Fruit) hashOperations.get(fKey,fFiled);

        log.info("获取指定的水果对象：{}->{}",fFiled,f);

    }

    @Test
    public void six() throws Exception{
        final String key1= "redis:test:6";
        ValueOperations valueOperations = redisTemplate.opsForValue();
        valueOperations.set(key1,"expire操作",10L, TimeUnit.SECONDS);

        Thread.sleep(5000);

        Boolean existKey1
                = redisTemplate.hasKey(key1);
        Object value = valueOperations.get(key1);
        log.info("等待5秒-判断key是否还存在：{} 对应的值:{}",existKey1,value);

        Thread.sleep(5000);
        existKey1
                = redisTemplate.hasKey(key1);
        value = valueOperations.get(key1);
        log.info("等待5秒-判断key是否还存在：{} 对应的值:{}",existKey1,value);
    }


    @Test
    public void SlowLogTest(){

    }


}
