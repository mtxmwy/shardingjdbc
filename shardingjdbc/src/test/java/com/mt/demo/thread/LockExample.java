package com.mt.demo.thread;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @Description TODO
 */
public class LockExample {

    private Lock lock = new ReentrantLock();

    public void func(CountDownLatch latch) {
            lock.lock();
        try {
            for (int i = 0; i < 10; i++) {
                try {
                    TimeUnit.MILLISECONDS.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.print(i + " ");
            }
        } finally {
            lock.unlock();
            latch.countDown();
        }


    }
}
