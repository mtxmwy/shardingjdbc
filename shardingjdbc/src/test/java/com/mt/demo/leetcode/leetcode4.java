package com.mt.demo.leetcode;

import org.junit.Test;

public class leetcode4 {

    @Test
    public void test() {
        int[] a = new int[]{1,2};
        int[] b = new int[]{3,4};
        System.out.println(findMedianSortedArrays(a,b));
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int m = nums1.length;
        int n = nums2.length;
        int len = m+n;

        int aStart = 0,bStart = 0;
        int left = -1,right = -1;

        for (int i = 0; i <= len/2; i++) {
            left = right;
            if(aStart < m & (bStart >=n || nums1[aStart] < nums2[bStart])){
                right = nums1[aStart++];
            }else{
                right = nums2[bStart++];
            }
        }

        if((len & 1) == 0){
            return (left+right)/2.0;
        }else{
            return right;
        }
    }
}
