package com.mt.demo.thread;

import java.util.concurrent.*;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @Description TODO
 */


public class Conditions {

    Lock lock = new ReentrantLock();
    Condition c1 = lock.newCondition();
    Condition c2 = lock.newCondition();
    Condition c3 = lock.newCondition();


    private int count = 0;

    ArrayBlockingQueue abq = new ArrayBlockingQueue(1);
    LinkedBlockingQueue lbq = new LinkedBlockingQueue();

    ExecutorService executors = Executors.newCachedThreadPool();
    ExecutorService fixed = Executors.newFixedThreadPool(1);


    public static void main(String[] args) throws InterruptedException {
        Conditions s = new Conditions();
        Thread threadA = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                s.loopA();
            }

        });

        Thread threadB = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                s.loopB();
            }

        });

        Thread threadC = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                s.loopC();
            }
        });


        threadB.start();
        threadC.start();
        TimeUnit.SECONDS.sleep(1);
        threadA.start();
        threadA.join();
        threadB.join();
        threadC.join();
    }

    public void loopA() {
        try {
            lock.lock();

            if (count < 100) {
                System.out.println("ThreadName:"+Thread.currentThread().getName()+"--"+count);
                count++;
                c2.signal();
            } else {
                Thread.currentThread().interrupt();
            }
            c1.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }

    }

    public void loopB() {
        try {
            lock.lock();
            c2.await();
            if (count < 100) {
                System.out.println("ThreadName:"+Thread.currentThread().getName()+"--"+count);
                count++;
                c3.signal();
            } else {
                Thread.currentThread().interrupt();
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }

    }

    public void loopC() {
        try {
            lock.lock();
            c3.await();
            if (count < 100) {
                System.out.println("ThreadName:"+Thread.currentThread().getName()+"--"+count);
                count++;
                c1.signal();
            } else {
                Thread.currentThread().interrupt();
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }

    }


}
