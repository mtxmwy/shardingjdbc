package com.mt.demo.thread;

import java.util.concurrent.Callable;

/**
 * @Description TODO
 */
public class MyCallable implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        return 11;
    }
}
