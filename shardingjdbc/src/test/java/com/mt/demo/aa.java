package com.mt.demo;

public interface aa {

    void sayHello();

    default void hh(){
        System.out.println("hh");
    }
}
