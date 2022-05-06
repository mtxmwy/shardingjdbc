package com.mt.demo.service.impl;

import com.mt.demo.dao.UserInfoMapper;
import com.mt.demo.mapper.UserInfo;
import com.mt.demo.service.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class PersonB implements Person {
    @Resource
    UserInfoMapper userInfoMapper;
    @Override
    public String sayHello() {
        return "say B";
    }

    @Override
    public UserInfo getInfo() {
        return new UserInfo();
    }

    @Override
    public UserInfo getInfoById(Integer id) {
        return userInfoMapper.selectByPrimaryKey(id);
    }

    @Override
    public Integer updateUserInfo(Integer id) {
        UserInfo userInfo = new UserInfo();
        userInfo.setId(id);
        userInfo.setTestid(id);
        userInfo.setCode("1000");
        userInfo.setName("mt");
        return userInfoMapper.updateByPrimaryKey(userInfo);
    }


    @Override
    public UserInfo testTransactionThrowExcep() {
        UserInfo user = new UserInfo();
        user.setCode("102");
        user.setTestid(1);
        user.setName("tong");
        userInfoMapper.insert(user);
        insertMing();
        return user;

    }

    @Override
    public UserInfo selectByName(Integer id, String name) {
        UserInfo userInfo = new UserInfo();
        userInfo.setId(id);
        userInfo.setTestid(id);
        userInfo.setCode("1000");
        userInfo.setName(name);
        return userInfoMapper.selectByName(userInfo,name);
    }

    @Transactional
    public void insertMing(){
        UserInfo user = new UserInfo();
        user.setCode("101");
        user.setName("ming");
        user.setTestid(2);
        userInfoMapper.insert(user);
        throw new RuntimeException("故意出错");
    }


}
