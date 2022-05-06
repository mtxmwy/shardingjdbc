package com.mt.demo.leetcode;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

public class leetcode3 {

    @Test
    public void test(){
        System.out.println(lengthOfLongestSubstring("abcabcbb"));
    }

    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int index=0;
        Map<String,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            String sub = s.substring(i,i+1);
            if(null == map.get(sub)){
                map.put(sub,i);
                index++;
                if(index>max){
                    max=index;
                }
                continue;
            }
            i=map.get(sub);
            map.clear();
            index=0;
        }
        return max;
    }
}
