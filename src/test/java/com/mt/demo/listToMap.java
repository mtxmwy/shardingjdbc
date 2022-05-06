package com.mt.demo;

import com.alibaba.druid.sql.visitor.functions.Concat;
import com.mt.demo.mapper.UserInfo;
import com.mt.demo.service.Person;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class listToMap {
    public static void main(String[] args) {
//        List<UserInfo> personList = new ArrayList<UserInfo>();
//        for (int i=0;i<10;i++){
//            UserInfo userInfo = new UserInfo();
//            userInfo.setName("mt".concat(String.valueOf(i)));
//            userInfo.setCode("code".concat(String.valueOf(i)));
//            userInfo.setId(i);
//            personList.add(userInfo);
//        }
//        Map<String,UserInfo> map = personList.stream().collect(Collectors.toMap(UserInfo::getName,userInfo -> userInfo));
//
//        map.entrySet().stream().forEach(entry -> entry.getValue().setId(0));
//
//        personList.forEach(user->{
//            System.out.println(user.toString());
//        });

        System.out.println(getCode());
    }

    private static Integer getCode(){
        List<Integer> lists = new ArrayList<>();
        lists.add(0);
        lists.add(1);

        for (int i=0;i<3;i++){
            if (!lists.contains(i)) {
                return 0;
            }
        }

        return 1;
    }
}
