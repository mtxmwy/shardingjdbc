package com.mt.demo;


import cn.hutool.core.util.StrUtil;
import com.alibaba.druid.sql.visitor.functions.Char;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import java.text.SimpleDateFormat;
import java.util.*;

public class iTest implements aa {
    @Override
    public void sayHello() {
        System.out.println("hello");
    }

    @Override
    public void hh() {

    }

    public static void main(String[] args) {
//        iTest i = new iTest();
//        i.hh();
//        ClassLoader classLoader = ClassUtils.getDefaultClassLoader();
////        System.out.println("父类加载器："+classLoader.getParent().toString());
////        System.out.println("当前类加载器："+classLoader.getClass().toString());

        //"[[116076],[116077]]"
//        String str = "[\n" +
//                "\t[446575, \"极致有标42青古无芯\", \"101010042e0001\", \"1.4.1\", \"206110042e0001\", \"组装极致有标42青古无芯\"],\n" +
//                "\t[446575, \"极致有标42青古无芯\", \"101010042e0001\", \"1.4.1\", \"322260000k0001\", \"钻石印章盒海棉垫53*5mm白色\"],\n" +
//                "\t[446575, \"极致有标42青古无芯\", \"101010042e0001\", \"1.4.1\", \"315070042b0001\", \"雕刻铜片φ42\"],\n" +
//                "\t[446575, \"极致有标42青古无芯\", \"101010042e0001\", \"1.4.1\", \"207190000j0002\", \"注塑钻石印章盒透明盖高\"],\n" +
//                "\t[446575, \"极致有标42青古无芯\", \"101010042e0001\", \"1.4.1\", \"207200000j0002\", \"注塑钻石印章盒红色底座\"]\n" +
//                "]";

//        List<String> jsonRow = JSONArray.parseArray(str,String.class);
//        List<String> transform = new ArrayList<>();
//        for (String s : jsonRow) {
//            s = s.replaceAll("\\[","").replaceAll("\\]","");
//            String context = JSONObject.parseObject(s, String.class);
//            transform.add(context);
//        }
//
//        transform.forEach(data->{
//            System.out.println(data);
//        });

//        Date currentTime = stringToDate("2021-10-26 15:42:20",DATE_TIME_PATTERN);
//        Date compareTime = stringToDate(dateToStr(currentTime) + " 13:00:00"
//                , DATE_TIME_PATTERN);
//        System.out.println(currentTime + " " + compareTime);
//        int count = currentTime.compareTo(compareTime) == 1 ? 2 : 1;
//
//        System.out.println(count);

//        System.out.println(SignType.MD5.equals(SignType.valueOf("MD5")));
//        System.out.println(SignType.SHA256.equals(SignType.valueOf("SHA256")));

        String str = "mt";
        System.out.println(str.substring(0,1));

        Map<Object,Integer> map = new HashMap<>();
        for(int i = 0;i<str.length();i++){
            char c = str.charAt(i);
            map.put(c,i);
        }





        for (Integer value : map.values()) {
            
        }

    }

    public enum SignType {
        MD5, SHA256
    }


    public final static String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    public final static String DATE_PATTERN = "yyyy-MM-dd";

    public static String dateToStr(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
        return sdf.format(date);
    }

    public static Date stringToDate(String strDate, String pattern) {
        if (StrUtil.isBlank(strDate)) {
            return null;
        }

        DateTimeFormatter fmt = DateTimeFormat.forPattern(pattern);
        return fmt.parseLocalDateTime(strDate).toDate();
    }

}
