package com.mt.demo.proxy;



import cn.hutool.core.io.IoUtil;

import java.util.function.Function;

public class Test {
    public static void main(String[] args) {
        MyHandler obj = (MyHandler) new MyProxy().MyProxy(new defaultProxy());
        obj.say("mt");

        Test t = new Test();
        Integer apply = t.strToIntAnanyMousClass.apply("1");
        String isContainDigitRegex = ".*\\d+.*";
        String str = "mt1t";
        String st1 = "mtt";
        String st2 = "mtt1";
        String st3 = "小2木";
        System.out.println(str.matches(isContainDigitRegex));
        System.out.println(st1.matches(isContainDigitRegex));
        System.out.println(st2.matches(isContainDigitRegex));
        System.out.println(st3.matches(isContainDigitRegex));

    }

    public  void test(Function function){
        String s = new String("1");
        function.apply(s);
    }

    Function<String,Integer> strToIntAnanyMousClass = new Function<String, Integer>() {
        @Override
        public Integer apply(String s) {
            System.out.println(s);
            return Integer.parseInt(s);
        }
    };
}
