package com.mt.demo.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class leetcode56 {

    public static void main(String[] args) {

    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[1] - o2[1];
            }
        });

        List<int[]> merget = new ArrayList<>();

        for (int[] interval : intervals) {
            int L = interval[0];
            int R = interval[1];
            if(merget.get(merget.size() - 1)[1] < L){
                merget.add(interval);
            }else{
                merget.get(merget.size() - 1)[1] =  Math.max(R,merget.get(merget.size() - 1)[1]);
            }
        }
        return merget.toArray(new int[merget.size()][]);
    }
}
