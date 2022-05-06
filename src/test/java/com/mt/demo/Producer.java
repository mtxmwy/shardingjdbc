package com.mt.demo;

public class Producer extends Subject {

    public void invade(){
        System.out.println("厂家说：商品已到货");
        // 通知所有观察者
        notifyObserver();
    }
}
