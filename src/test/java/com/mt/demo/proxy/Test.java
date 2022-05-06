package com.mt.demo.proxy;

public class Test {
    public static void main(String[] args) {
        MyHandler obj = (MyHandler) new MyProxy().MyProxy(new defaultProxy());
        obj.say("mt");
    }
}
