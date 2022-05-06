package com.mt.demo.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class leetcode15 {
    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for (int first = 0; first < n; first++) {

            if (first > 0 && nums[first] == nums[first - 1]) {
                continue;
            }
            int third = n - 1;
            int target = -nums[first];
            for (int secend = first + 1; secend < n; secend++) {

                if (secend > first + 1 && nums[secend] == nums[secend - 1]) {
                    continue;
                }
                while (secend < third && nums[secend] + nums[third] > target) {
                    third--;
                }
                if (secend == third) {
                    break;
                }
                if (nums[secend] + nums[third] == target) {
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[first]);
                    list.add(nums[secend]);
                    list.add(nums[third]);
                    ans.add(list);
                }
            }
        }
    }
}
