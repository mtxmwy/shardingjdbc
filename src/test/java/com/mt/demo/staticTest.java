package com.mt.demo;

import org.junit.Test;

public class staticTest {

    private static Integer num = 1;

    public static void main(String[] args) {
        staticTest v1 = new staticTest();
        v1.num++;
        staticTest v2 = new staticTest();
        v2.num++;
        num++;
        System.out.println(num);
    }
}
