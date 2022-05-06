package com.mt.demo;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Client {
    public static final String REGEX_DATETIME = "^(((?!0000)[0-9]{4}-((0[1-9]|1[0-2])-(0[1-9]|1[0-9]|2[0-8])|(0[13-9]|1[0-2])-(29|30)|(0[13578]|1[02])-31)|([0-9]{2}(0[48]|[2468][048]|[13579][26])|(0[48]|[2468][048]|[13579][26])00)-02-29)(\\s+([0-1]{1}[0-9]{1}|[2]{1}[0-4]{1}):([0-5]{1}[0-9]{1}):([0-5]{1}[0-9]{1})))$";
    public static final String REGEX_DATE = "(^((?!0000)[0-9]{4}-((0[1-9]|1[0-2])-(0[1-9]|1[0-9]|2[0-8])|(0[13-9]|1[0-2])-(29|30)|(0[13578]|1[02])-31)|([0-9]{2}(0[48]|[2468][048]|[13579][26])|(0[48]|[2468][048]|[13579][26])00)-02-29)$)";

    public static void main(String[] args) throws UnsupportedEncodingException {
//        Producer wolf = new Producer();
//        Observer pleasantSheep = new xiaohong();
//        wolf.attach(pleasantSheep);
//        wolf.invade();
//        Template t= new Template();
//        ICallback c1= new SubCallback();
//        t.templateMethod(c1);
//
//        int i = 10;
//
//        System.out.println(i >> 3);
        String ss = "2021-12-26T16:00:00.000Z";
        boolean matches = Pattern.matches(REGEX_DATE, ss);
        System.out.println(matches);
       // System.out.println(ss.replace("%20"," "));


//        System.out.println((int)(Math.random()*10));
//        System.out.println("中".getBytes("UTF-8").length);




    }


    public List<List<String>> groupAnagram(String[] strs) {
        return new ArrayList<>(Arrays.stream(strs)
                .collect(Collectors.groupingBy(str -> {
                    // 返回 str 排序后的结果。
                    // 按排序后的结果来grouping by，算子类似于 sql 里的 group by。
                    char[] array = str.toCharArray();
                    Arrays.sort(array);
                    return new String(array);
                })).values());
    }


}
