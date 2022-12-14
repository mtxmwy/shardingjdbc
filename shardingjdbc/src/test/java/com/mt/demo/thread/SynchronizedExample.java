package com.mt.demo.thread;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 */
public class SynchronizedExample {

    public void func1(CountDownLatch latch) {
        synchronized (SynchronizedExample.class) {
            for (int i = 0; i < 10; i++) {
                try {
                    TimeUnit.MILLISECONDS.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.print(i + " ");
            }
            latch.countDown();
        }
    }
}
