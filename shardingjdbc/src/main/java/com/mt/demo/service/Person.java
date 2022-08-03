package com.mt.demo.service;

import com.mt.demo.mapper.UserInfo;

public interface Person {
    String sayHello();

    UserInfo getInfo();

    UserInfo getInfoById(Integer id);


    Integer updateUserInfo(Integer id);

    UserInfo testTransactionThrowExcep();


    UserInfo selectByName(Integer id, String name);
}
