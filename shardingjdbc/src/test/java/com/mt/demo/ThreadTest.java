package com.mt.demo;

import org.junit.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static com.mt.demo.ThreadTest.name.PRODUCT;

/**
 * @Description TODO
 */
public class ThreadTest {

    private volatile boolean enable = false;

    class game implements Runnable{

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                for (int i = 0; i < 9000000; i++) {
                    try {
                        TimeUnit.SECONDS.sleep(1);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println(i +"xxx:"+enable );
                }
            }
        }
    }


    @Test
    public void test(){
        for (int i = 0; i < 5 ; i++) {
            if(i==2){
                break;
            }
            System.out.println(i+"");
        }

        int[] nums = {1,5,1};
        int i = nums.length -2;

        while (i>=0 && nums[i] > nums[i+1]){
            i--;
        }


        if(i>=0){
            int j= nums.length -1;
            while (j>=0 && nums[i] > nums[j]){
                j--;
            }
            int t = nums[i];
            nums[i] = nums[j];
            nums[j] = t;
        }

        System.out.println("i:"+i);
        Arrays.sort(nums,i+1,nums.length);

        if(i<0){
            Arrays.sort(nums,i+1,nums.length);
        }
    }

    public static enum name{
        ORDER(1,"ORDER"),
        PRODUCT(2,"PRO"),
        CANCEL(3,"CAN");
        private Integer code;
        private String value;

        name(Integer code, String value) {
            this.code = code;
            this.value = value;
        }
    }

    public static enum order{
        ORDER,
        PRODUCT,
        CANCEL;

        order() {
        }
    }

    private void changeEnable(){
        enable = true;
    }
}
