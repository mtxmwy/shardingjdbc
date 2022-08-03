package com.mt.demo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class imlBehaiver implements behaiver {
    public static void main(String[] args) {
        imlBehaiver im = new imlBehaiver();
        im.behaiver();

        Map<String,String> map = new HashMap<>();
        map.put("mt","m1");
        map.put("world","world");

        Iterator<Map.Entry<String, String>> iterator1 = map.entrySet().iterator();
        while (iterator1.hasNext()) {
            Map.Entry<String, String> next = iterator1.next();
            System.out.println(next.getKey() + " "+ next.getValue());

        }

        map.forEach((k,v)->{
            System.out.println(k +" " +v);
        });


    }
}
