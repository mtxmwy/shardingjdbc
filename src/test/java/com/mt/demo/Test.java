package com.mt.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {

    @org.junit.Test
    public void test() throws InterruptedException {
        Runnable printFoo = () -> {
            System.out.println("foo");
        };
        Runnable printBar = () -> {
            System.out.println("bar");
        };
        FooBar fooBar = new FooBar(2);
        Thread fooThread = new Thread(() -> {
            try {
                fooBar.foo(printFoo);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread barThread = new Thread(() -> {
            try {
                fooBar.bar(printBar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        fooThread.start();
        barThread.start();


    }


    @org.junit.Test
    public void testFill() {
        int[] arr = new int[]{4, 1, -1, 2, -1, 2, 3};
        //int[] arr = new int[] {1,1,1,2,2,3};
        topKFrequent(arr, 2);
    }

    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            Integer value = map.get(num);
            if (null == value) {
                map.put(num, 1);
            } else {
                map.put(num, value + 1);
            }

        }
        List<int[]> arr = new ArrayList();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            Integer value = entry.getValue();

            arr.add(new int[]{key, value});

        }

        int[] ret = new int[k];

        qsort(arr, 0, arr.size() - 1);

        int t = 0;
        for (int i = arr.size() - 1; i >= arr.size() - k; i--) {
            System.out.println(i);
            ret[t] = arr.get(i)[0];
            t++;
        }

        return ret;

    }

    private int getIndex(List<int[]> arr, int left, int right) {
        int midkey = left;
        int[] mid = arr.get(midkey);
        while (left < right) {
            while (left < right && arr.get(right)[1] >= mid[1]) {
                right--;
            }
            arr.set(left, arr.get(right));
            // Collections.swap(arr,left,right);
            while (left < right && arr.get(left)[1] <= mid[1]) {
                left++;
            }
            arr.set(right, arr.get(left));
            // Collections.swap(arr,right,left);
        }
        arr.set(left, mid);
        return left;
    }

    private void qsort(List<int[]> arr, int left, int right) {
        if (left >= right) {
            return;
        }
        int index = getIndex(arr, left, right);
        qsort(arr, left, index - 1);
        qsort(arr, index + 1, right);
    }


    @org.junit.Test
    public void test1(){
        System.out.println(method111());
    }

    public String method111() {
        String ret = "hello";
        try {
            return ret;
        } finally {
            System.out.println("hello");
            ret = "world";
        }
    }
}
