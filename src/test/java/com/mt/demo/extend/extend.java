package com.mt.demo.extend;

import java.util.HashSet;
import java.util.Set;

public class extend {
    public static void main(String[] args) {
//        C c = (C)new B();
//        System.out.println(""+c);

        int[] nums ={1};
        System.out.println(missingNumber(nums));
    }

    public static int missingNumber(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }

        for(int j=1;j<=n;j++){
            if(!set.contains(j)){
                return j;
            }
        }
        return -1;
    }
}
