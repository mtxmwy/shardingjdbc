package com.mt.demo.leetcode;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

public class leetcode169 {
    @Test
    public void tess() {
      //  int[] nums = {3,2,3};
        int[] nums = {2,2,1,1,1,2,2};
        System.out.println(majorityElement(nums));
    }

    public int majorityElement(int[] nums) {
        Map<Integer, Integer> maps = countNums(nums);
        for (Map.Entry<Integer, Integer> entry : maps.entrySet()) {
            System.out.println("key:"+entry.getKey() +" value:"+entry.getValue());
            if(entry.getValue() > nums.length / 2){
                return entry.getKey();
            }
        }
        return 0;
    }

    private Map<Integer, Integer> countNums(int[] nums) {

        Map<Integer,Integer> maps = new HashMap<>();
        for (int num : nums) {
            if(!maps.containsKey(num)){
                maps.put(num,1);
            }else{
                maps.put(num,maps.get(num)+1);
            }
        }
        return maps;
    }
}
