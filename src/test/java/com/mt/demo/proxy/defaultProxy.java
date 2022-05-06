package com.mt.demo.proxy;

public class defaultProxy implements MyHandler {
    @Override
    public void say(String str) {
        System.out.println(str);
    }
}
