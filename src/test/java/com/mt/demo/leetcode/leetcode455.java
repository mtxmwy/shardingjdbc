package com.mt.demo.leetcode;

import org.junit.Test;

import java.util.Arrays;

public class leetcode455 {
    
    @Test
    public void test(){
        int[] g= {1,2,3};
        int[] s= {1,1};
//        int[] g= {1,2};
//        int[] s= {1,2,3};
//        int[] g= {10,9,8,7};
//        int[] s= {5,6,7,8};
       // System.out.println(findContentChildren(g,s));
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
            if(i==1){
                i=2;
            }
        }
    }

    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int count=0;
        int current=0;
        for (int i = 0; i < g.length; i++) {
            int index = current;
            while (index < s.length){
                if(s[index] >= g[i]){
                        count++;
                    index++;
                    current = index;
                    break;
                }
                index++;
            }
        }
        return count;
    }
}
