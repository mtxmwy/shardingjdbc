package com.mt.demo;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.mt.demo.utils.DateUtils;
import com.sun.mail.imap.Rights;
import org.junit.Test;
import org.junit.platform.commons.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.mt.demo.utils.DateUtils.DATE_TIME_PATTERN;

public class MergeSort {

    @Test
    public void test(){
        //int []arr = {9,8,7,6,5,4,3,2,1};
        int []arr = {4,3,2,1};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public void sort(int[] arr){
        int[] temp = new int[arr.length];
        sort(arr,0,arr.length-1,temp);
    }





    public void sort(int[] arr,int left,int right,int[] temp){
        if(left >= right){
            return;
        }
        int mid = (left+right)/2;
        sort(arr,left,mid,temp);
        sort(arr,mid+1,right,temp);
        merge(arr,left,mid,right,temp);
    }

    public void merge(int[] arr,int left,int mid,int right,int[] temp){
        int i=left;
        int j=mid+1;
        int t=0;

        while(i<=mid && j<=right){
            if(arr[i] <= arr[j]){
                temp[t++] = arr[i++];
            }else{
                temp[t++] = arr[j++];
            }
        }

        while (i<=mid){
            temp[t++] = arr[i++];
        }

        while (j<=right){
            temp[t++] = arr[j++];
        }
        int k=0;
        System.out.println("t"+t);
        while (k<t){
            arr[left+k] = temp[k++];
        }

    }


    @Test
    public void tests(){
//        List<Integer> list = new ArrayList<>();
//        list.add(4);
//        list.add(5);
//        list.add(3);
//        list.add(2);
//        list.add(1);
//
//        for (Integer integer : list) {
//            System.out.println(integer);
//        }
//
//        list = list.stream().sorted().collect(Collectors.toList());
//
//        List<List<Integer>> mglist = new ArrayList<>();
//        int MAX_NUMBER = 2;
//        List<Integer> finalList = list;
//        int limit = list.size()%MAX_NUMBER ==0 ? list.size()/MAX_NUMBER:list.size()/MAX_NUMBER+1;
//        Stream.iterate(0, n -> n + 1).limit(limit).forEach(i -> {
//            mglist.add(finalList.stream().skip(i * MAX_NUMBER).limit(MAX_NUMBER).collect(Collectors.toList()));
//        });
//
//        for (List<Integer> integers : mglist) {
//
//            System.out.println(integers);
//
//        }

//        Date payDate = new Date();
//        DateTime dateTime = DateUtil.endOfMonth(payDate);
//
//
//        Date com = DateUtils.stringToDate("2022-02-23 23:59:59",DATE_TIME_PATTERN);
//        Date com1 = DateUtils.stringToDate("2022-07-01 00:00:00",DATE_TIME_PATTERN);
//        Date com2 = DateUtils.stringToDate("2022-06-30 23:59:59",DATE_TIME_PATTERN);
//        System.out.println(dateTime.isBefore(com));
//        System.out.println(dateTime.isBefore(com1));
//        System.out.println(dateTime.isBefore(com2));
//
//        System.out.println(dateTime);


        List<Student> students = new ArrayList<>();
        students.add(new Student("mt",1));
        students.add(new Student("xyt",1));
        students.add(new Student("hello",2));
        students.add(new Student("world",3));
        students.add(new Student("jerry",4));

        Map<Integer, List<Student>> collect = students.stream().collect(Collectors.groupingBy(Student::getId));
        System.out.println(collect);


    }

    class Student{
        String name;
        Integer id;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Student(String name, Integer id) {
            this.name = name;
            this.id = id;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", id=" + id +
                    '}';
        }
    }
}
