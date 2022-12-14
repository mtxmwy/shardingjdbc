package com.mt.demo.mapstruct;

import org.junit.Test;

import java.math.BigDecimal;

/**
 * @Description TODO
 */
public class mapstructTest {

    @Test
    public void test(){

        Person person = new Person();
        person.setDescribe("测试");
        person.setAge(18);
        person.setName("张三");
        person.setHeight(170.5);
        person.setSource(new BigDecimal("100"));

        PersonDTO dto = PersonMapper.INSTANCT.conver(person);
        System.out.println(dto);
    }

    @Test
    public void testAdd(){
        byte a = 3;
        byte b = 4;


        b += a;

        System.out.println(b);
    }

    @Test
    public void testClone(){
        Teacher origin = new Teacher("tony", 11);
        System.out.println(origin.getName());
        Teacher clone = (Teacher) origin.clone();
        System.out.println(clone.getName());
        clone.setName("clone");
        System.out.println(origin.getName());
        System.out.println(clone.getName());
    }


    private static <T extends Number> double add(T a,T b){
        return a.doubleValue() + b.doubleValue();
    }
}
