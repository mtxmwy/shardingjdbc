package com.mt.demo.leetcode;

import org.junit.Test;

import java.util.Arrays;

/**
 * @Description TODO
 */
public class leetcode215 {
    @Test
    public void test(){
        int[] nums = {3,2,3,1,2,4,5,5,6};
        qsort(nums,0,nums.length-1);
        Arrays.stream(nums).forEach(i-> System.out.println(i));
    }


    private void qsort(int[] nums,int left,int right){
        if(left >= right){
            return;
        }
        int index = getIndex(nums,left,right);
        qsort(nums,left,index-1);
        qsort(nums,index+1,right);
    }

    private int getIndex(int[] nums,int left,int right){

        int mid = nums[left];
        while(left<right){
            while(left<right && nums[right] >= mid){
                right--;
            }
            nums[left] = nums[right];
            while(left<right && nums[left]<=mid){
                left++;
            }
            nums[right] = nums[left];
        }
        nums[left] = mid;
        return left;
    }
}
