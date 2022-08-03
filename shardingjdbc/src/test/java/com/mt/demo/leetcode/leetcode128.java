package com.mt.demo.leetcode;

import java.util.HashSet;
import java.util.Set;

public class leetcode128 {

    public static void main(String[] args) {

    }


    public static int longestConsecutive(int[] nums) {

        int longest = 0;

        Set<Integer> numsSet = new HashSet<>();

        for(int num:nums){
            numsSet.add(num);
        }

        for (Integer num:numsSet){
            if(!numsSet.contains(num-1)){
                int currentNum = num;
                int currentLong = 1;
                while(numsSet.contains(currentNum+1)){
                    currentNum++;
                    currentLong++;
                }
                longest = Math.max(longest,currentLong);
            }
        }
        return longest;
    }

}
