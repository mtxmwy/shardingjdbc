package com.mt.demo.leetcode;

import org.junit.Test;

public class leetcode122 {
    
    @Test
    public void test(){
        int[] arr = {7,1,5,3,6,4};
       // int[] arr = {1,5,1,5,1,5};
        int[] arr2 = {1,2,7,3,5}; // 1+5+2


        System.out.println(maxProfit2(arr));
        System.out.println(maxProfit2(arr2));
    }

    public int maxProfit(int[] prices) {
        int max=0,min=prices[0];
        for (int i = 1; i < prices.length; i++) {
            min = Math.min(prices[i],min);
            max = Math.max(prices[i] - min,max);
        }
        return max;

    }

    public int maxProfit2(int[] prices) {
        int max = 0;
        for (int i = 0; i < prices.length-1; i++) {
            if(prices[i+1]>prices[i]){
                max += prices[i+1] - prices[i];
            }
        }
        return max;
    }
}
