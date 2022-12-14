package com.mt.demo.thread;

import com.mt.demo.leetcode.TreeNode;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 */
public class InterruptExample {

    private static class MyThread1 extends Thread{
        @Override
        public void run() {
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread run");
        }
    }

    public static void main(String[] args) throws InterruptedException {

//        Timer  t = new Timer();
//        t.schedule(new TimerTask() {
//            @Override
//            public void run() {
//                System.out.println("timer:"+ LocalDateTime.now());
//            }
//        },1);
//        TimeUnit.SECONDS.sleep(8);
       // t.cancel();
//        Thread t = new MyThread2();
//        t.start();
//
//        t.interrupt();
//        System.out.println("Main");
//
//        Deque<TreeNode> treeNodes = new LinkedList<>();
//        TreeNode pop = treeNodes.pop();

        Double d = 0.628;
        System.out.println(d);

        short s = 128+1;
        System.out.println(s);
    }


    private static class MyThread2 extends Thread{
        @Override
        public void run() {

            while (!isInterrupted()){
                try {
                    TimeUnit.SECONDS.sleep(2);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Thread run");
            }

        }
    }
}
