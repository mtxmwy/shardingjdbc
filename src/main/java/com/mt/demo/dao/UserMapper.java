package com.mt.demo.dao;

import com.mt.demo.aop.ShardingSelect;
import com.mt.demo.model.User;
import org.apache.ibatis.annotations.Param;


public interface UserMapper {
    @ShardingSelect
    int deleteByPrimaryKey(Integer id);
    @ShardingSelect
    int insert(User user);
    @ShardingSelect
    int insertSelective(User user);

    @ShardingSelect
    User selectByPrimaryKey(Integer id);
    @ShardingSelect
    int updateByPrimaryKeySelective(User user);

    @ShardingSelect
    User selectByUser(@Param("user") User user);
    @ShardingSelect
    User selectByTime(@Param("user") User user);
    @ShardingSelect
    User selectBycustomer(@Param("user") User user);


}
