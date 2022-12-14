package com.mt.demo.thread;

import org.junit.Test;

import java.util.concurrent.*;

/**
 * @Description TODO
 */
public class ThreadDemo {

    public static void main(String[] args) {
        int threadSize = 1000;

        ThreadUnsafeExample example = new ThreadUnsafeExample();

        CountDownLatch countDownLatch = new CountDownLatch(threadSize);

        ExecutorService executorService = Executors.newCachedThreadPool();
        for (int i = 0; i < threadSize; i++) {
            executorService.execute(() -> {
                example.add();
                countDownLatch.countDown();
            });
        }

        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        executorService.shutdown();
        System.out.println(example.get());

    }

    @Test
    public void CallableTest() throws ExecutionException, InterruptedException {
        MyCallable callable = new MyCallable();

        FutureTask<Integer> ft = new FutureTask<>(callable);

        Thread thread = new Thread(ft);
        thread.start();
        System.out.println(ft.get());

    }

    @Test
    public void lockTest() throws InterruptedException {
        LockExample lockExample = new LockExample();

        ExecutorService executorService = Executors.newCachedThreadPool();
        CountDownLatch countDownLatch = new CountDownLatch(2);
        executorService.execute(() -> lockExample.func(countDownLatch));
        executorService.execute(() -> lockExample.func(countDownLatch));

        countDownLatch.await();


    }

    @Test
    public void syncTest() throws InterruptedException {
        SynchronizedExample e2 = new SynchronizedExample();
        SynchronizedExample e1 = new SynchronizedExample();

        ExecutorService executorService = Executors.newCachedThreadPool();
        CountDownLatch countDownLatch = new CountDownLatch(2);
        executorService.execute(() -> e1.func1(countDownLatch));
        executorService.execute(() -> e2.func1(countDownLatch));

        countDownLatch.await();


    }
}
