package com.mt.demo.dao;

import com.mt.demo.aop.SqlParam;
import com.mt.demo.model.User;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;



public interface UserMapper {

    int deleteByPrimaryKey(Integer id);

    int insert(User user);

    int insertSelective(User user);


    User selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(User user);


    User selectByUser(@Param("user") User user);

    User selectByTime(@Param("user") User user);
    User selectBycustomer(@Param("user") User user);


}
