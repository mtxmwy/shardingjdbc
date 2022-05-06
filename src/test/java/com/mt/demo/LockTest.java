package com.mt.demo;

import org.junit.Test;

import java.util.concurrent.locks.ReentrantLock;

public class LockTest {

    @Test
    public void test(){
        ReentrantLock lock = new ReentrantLock(true);

        lock.lock();

        try {

        }finally {
            lock.unlock();
        }
    }

    @Test
    public void test2(){
        System.out.println(isPerfectSquare(808201));
    }


    public boolean isPerfectSquare(int num) {
        int small = num/2;
        int large = num;
        if(num * num == num) return true;
        while(small <= large){
            if(small * small == num){
                return true;
            }
            if(0 <= (large/2) * (large/2) && (large/2) * (large/2) <= num){
                int compare = small;
                while(compare < large){
                    if(compare * compare == num){
                        System.out.println("compare:"+compare + " num:"+num);
                        return true;
                    }
                    compare++;
                }
                return false;
            }
            small = small / 2;
            large = large / 2;

        }
        return false;
    }
}
