package com.mt.demo.leetcode;

import java.util.Arrays;

public class leetcode242 {
    public static void main(String[] args) {
        String s = "aa";
        String t = "b";
        if(s.length() != t.length()){
            return;
        }

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);
        Arrays.equals(sArray,tArray);
    }
}
