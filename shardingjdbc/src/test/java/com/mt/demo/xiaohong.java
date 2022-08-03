package com.mt.demo;

public class xiaohong implements Observer {
    @Override
    public String getName() {
        return "小红";
    }

    @Override
    public void update(String msg) {
        System.out.println(getName() + "收到通知：" + msg);
    }
}
