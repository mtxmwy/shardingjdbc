package com.mt.demo.thread;

/**
 * @Description TODO
 */
public class ThreadUnsafeExample {

    private int count = 0 ;

    public void add(){
        count++;
    }

    public int get(){
        return count;
    }

}
