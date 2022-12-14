package com.mt.demo.thread;

import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 */
public class ThreadLocalExample {

    public static void main(String[] args) {

        ThreadLocal threadLocal = new ThreadLocal();

        Thread thread = new Thread(() -> {
            threadLocal.set(1);
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("t1" + threadLocal.get());

            threadLocal.remove();
        });

        Thread thread2 = new Thread(() -> {
            threadLocal.set(2);

            System.out.println("t2" + threadLocal.get());

            threadLocal.remove();
        });

        thread.start();
        thread2.start();

        System.out.println(threadLocal.get());

    }
}
