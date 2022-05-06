package com.mt.demo;

import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.RandomUtil;
import org.junit.Test;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class CreateThreadPoolDemo {

    @Test
    public void testSubmit(){
        ScheduledExecutorService pool = Executors.newScheduledThreadPool(2);
        Future<Integer> future = pool.submit(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return RandomUtil.randomInt(200, 300);
            }
        });
        try {
            Integer result = future.get();
            System.out.println("结果："+result);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        pool.shutdown();


    }


    static public class SimpleThreadFactory implements ThreadFactory{

        static AtomicInteger threadNo = new AtomicInteger(1);

        @Override
        public Thread newThread(Runnable r) {
            String threadName = "simpleThread-" + threadNo.get();
            System.out.println("创建一个线程，名称为："+threadName);
            threadNo.incrementAndGet();

            Thread thread = new Thread(r,threadName);
            //设置为守护线程
            thread.setDaemon(true);
            return thread;
        }
    }

    @Test
    public void testThreadFactory(){
        ExecutorService pool = Executors.newFixedThreadPool(2,new SimpleThreadFactory());
        for (int i = 0; i < 5; i++) {
            pool.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println("任务："+Thread.currentThread().getName());
                }
            });
        }

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        pool.shutdown();
    }

    @Test
    public void testThreadPoolExecutor(){
        //ThreadUtil.
    }
}
