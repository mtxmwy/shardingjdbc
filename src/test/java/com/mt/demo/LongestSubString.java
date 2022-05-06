package com.mt.demo;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;

public class LongestSubString {

    public static final int MAX_AMOUNT = 5;
    public static final int MAX_TURN = 5;
    static int threadNo = 1;

    @Test
    public void SalesDemo() {


        Thread thread = null;
        for (int i = 0; i < 2; i++) {
            thread = new Thread(() -> {
                for (int j = 1; j < MAX_TURN; j++) {
                    System.out.println(Thread.currentThread().getName() + ",轮次：" + j);
                }
            }, "RunnableThread" + threadNo++);
            thread.start();
        }
        System.out.println(Thread.currentThread() + "运行结束");
    }

    @Test
    public void test() {
        String s = "cbbd";


        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {

            int len = getLength(s, i, i);
            int len1 = getLength(s, i, i + 1);

            int max = Math.max(len, len1);

            if (max > end - start) {
                start = i - (max - 1) / 2;
                end = i + max / 2;
            }

        }

        System.out.println("start:" + start + " end:" + end + "  " + s.substring(start, end + 1));
    }

    private Integer getLength(String s, int a, int b) {
        int L = a, R = b;
        while (L >= 0 && R < s.length() && s.charAt(L) == s.charAt(R)) {
            L--;
            R++;
        }
        return R - L - 1;
    }

    @Test
    public void test1() {
        String file = "mutong.jpg";

        System.out.println(file.substring(file.lastIndexOf(".")));

        List<String> ProcessTypeList = new ArrayList<>();
        ProcessTypeList.add("DBD");

        System.out.println(Arrays.asList(ProcessKeyEnum.PROXY_ORDER_PROCESS.getKey()).contains(ProcessTypeList));
        System.out.println(Arrays.asList(ProcessKeyEnum.PROXY_ORDER_PROCESS.getKey()).containsAll(ProcessTypeList));
    }

    @Test
    public void test2() {


        Thread thread = null;
        for (int i = 0; i < 2; i++) {
            thread = new Thread(() -> {
                for (int j = 1; j < MAX_TURN; j++) {
                    System.out.println(Thread.currentThread().getName() + ",轮次：" + j);
                }
            }, "RunnableThread" + threadNo++);
            thread.start();
        }
        System.out.println(Thread.currentThread() + "运行结束");
    }

    @Test
    public void Goods() throws InterruptedException {

        System.out.println("商店版本的销售");
        for (int i = 0; i < 2; i++) {
            Thread thread = null;
            thread = new StoreGoods("店员-"+i);
            thread.start();
        }

        Thread.sleep(1000);

        System.out.println("商店版本的销售");

        MallGoods mallGoods = new MallGoods();

        Thread thread = null;
        for (int i = 0; i < 2; i++) {

            thread = new Thread(mallGoods,"商品销售员-"+i);
            thread.start();
        }


        Thread.sleep(1000);
        System.out.println(Thread.currentThread() + "运行结束");
    }

    static class MallGoods implements Runnable {

        private AtomicInteger goodsAmount = new AtomicInteger(MAX_AMOUNT);

        @Override
        public void run() {
            for (int i = 0; i < MAX_AMOUNT; i++) {
                if (this.goodsAmount.get() > 0) {

                    System.out.println(Thread.currentThread().getName() + "卖出一件还剩："+(goodsAmount.decrementAndGet()));
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            System.out.println(Thread.currentThread() + "运行结束");
        }
    }

    static class StoreGoods extends Thread {
        private int goodsAmount = MAX_AMOUNT;

        StoreGoods(String name) {
            super(name);
        }

        @Override
        public void run() {
            for (int i = 0; i < MAX_AMOUNT; i++) {
                if (this.goodsAmount > 0) {
                    try {
                        System.out.println(Thread.currentThread().getName() + "卖出一件还剩：" + (--goodsAmount));
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            System.out.println(Thread.currentThread().getName() + "运行结束");
        }
    }

    public static final int compute_times = 100000000;

    @Test
    public void futureTask() throws InterruptedException {

        ReturnableTask task = new ReturnableTask();
        FutureTask<Long> futureTask = new FutureTask<>(task);
        Thread thread = new Thread(futureTask,"returnableThread");
        thread.start();
        Thread.sleep(500);
        System.out.println(Thread.currentThread().getName() + "让子弹飞一会");
        System.out.println(Thread.currentThread().getName() + "做一点自己的事");
        for (int i = 0; i < compute_times / 2; i++) {
            int j = i* 10000;
        }
        try {
            System.out.println(Thread.currentThread().getName() + "获取并发任务的执行结果" + futureTask.get());
        } catch (ExecutionException e) {
            e.printStackTrace();
        }


    }

    static class ReturnableTask implements Callable<Long> {

        @Override
        public Long call() throws Exception {
            long startTime= System.currentTimeMillis();
            System.out.println(Thread.currentThread().getName() + "线程开始运行");
            Thread.sleep(1000);
            for (int i = 0; i < compute_times; i++) {
                int j= i*10000;
            }
            long used = System.currentTimeMillis() -startTime;
            System.out.println(Thread.currentThread().getName() +"线程运行结束");
            return used;
        }
    }


}
