package com.mt.demo.leetcode;

import org.junit.Test;

public class leetcode55 {
    
    @Test
    public void test(){
        //int[] nums = {2,3,1,1,4};
        int[] nums = {3,2,1,0,4};
        System.out.println(canJump(nums));
    }

    public boolean canJump(int[] nums) {
        for(int i=nums.length-1;i>0;i--){
            boolean flag = false;
            for(int j=i-1;j>=0;j--){
                if(nums[j] >=i-j){
                    flag = true;
                    break;
                }
            }
            if(!flag){
                return false;
            }

        }
        return true;
    }
}
