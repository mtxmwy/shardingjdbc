package com.mt.demo.dao;

import com.mt.demo.aop.SqlParam;
import com.mt.demo.mapper.UserInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;


public interface UserInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(UserInfo record);

    int insertSelective(UserInfo record);


    UserInfo selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(UserInfo record);

    @SqlParam
    int updateByPrimaryKey(UserInfo record);

    @SqlParam
    UserInfo selectByName(@Param("userInfo") UserInfo record, @Param("name") String name);
}