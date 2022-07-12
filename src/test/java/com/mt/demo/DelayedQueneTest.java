package com.mt.demo;

import org.junit.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.TimeUnit;

public class DelayedQueneTest {

    private static DelayQueue<Item> queue = new DelayQueue<>();

    @Test
    public void test() throws InterruptedException {
        Item item1 = new Item("item1", 5, TimeUnit.SECONDS);
        Item item2 = new Item("item2",10, TimeUnit.SECONDS);
        Item item3 = new Item("item3",15, TimeUnit.SECONDS);

        queue.put(item1);
        queue.put(item2);
        queue.put(item3);
        System.out.println("begin time:" + LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        while (queue.size() >0){
            Item take = queue.take();
            System.out.format("name:{%s}, time:{%s}\n",take.name, LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME));
        }

    }


    public void test2()  {
        Item item1 = new Item("item4", 5, TimeUnit.SECONDS);
        Item item2 = new Item("item5",10, TimeUnit.SECONDS);

        queue.put(item1);
        queue.put(item2);
        System.out.println("begin2 time:" + LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

    }

    @Test
    public void strTest(){
        String s1 = new StringBuilder("go")
                .append("od").toString();
        System.out.println(s1.intern() == s1);
        String s2 = new StringBuilder("ja")
                .append("va").toString();
        System.out.println(s2.intern() == s2);

        String s3 = new StringBuilder("m")
                .append("t").toString();
        System.out.println(s3.intern() == s3);

        String s4 = new StringBuilder("dnf")
                .append("t").toString();
        System.out.println(s4.intern() == s4);

        String aa = new String("aa");
        String aa1= "aa";
        System.out.println(aa.intern() == aa);
        System.out.println(aa == aa1);
    }


}
