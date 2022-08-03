package com.mt.demo.leetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class leetcode46 {

    public static void main(String[] args) {
        int[] nums = {1,2,3};
        permute(nums);
    }

    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        List<Integer> output = new ArrayList<>();

        for (int num : nums) {
            output.add(num);
        }
        int n = nums.length;
        backtrack(n,res,output,0);
        return res;

    }

    private static void backtrack(int n, List<List<Integer>> res, List<Integer> output, int first) {
        if (first == n) {
            res.add(new ArrayList<>(output));
        }

        for (int i = first; i < n; i++) {
            Collections.swap(output, first, i);

            backtrack(n, res, output, first + 1);

            Collections.swap(output, first, i);
        }
    }
}
