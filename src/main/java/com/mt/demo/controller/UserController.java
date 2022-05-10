package com.mt.demo.controller;

import com.mt.demo.dao.UserMapper;
import com.mt.demo.model.User;
import com.mt.demo.tenant.TenantContextHolder;
import org.apache.shardingsphere.infra.hint.HintManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Description TODO
 */
@RequestMapping("/v1")
@RestController
public class UserController {
    @Autowired
    private UserMapper userMapper;

    @RequestMapping(value = "get/{id}", method = RequestMethod.GET)
    public User getInfoById(@PathVariable("id") Integer id){
        try (HintManager hintManager = HintManager.getInstance()){
            hintManager.setDatabaseShardingValue(TenantContextHolder.getTenantId());
        }
        return userMapper.selectByPrimaryKey(id);
    }

    @RequestMapping(value = "get/info", method = RequestMethod.POST)
    public User getInfoByUser(@RequestBody User user){
        return userMapper.selectByUser(user);
    }

    @RequestMapping(value = "get/bytime", method = RequestMethod.POST)
    public User getInfoByTime(@RequestBody User user){

        return userMapper.selectByTime(user);
    }

    @RequestMapping(value = "get/customer", method = RequestMethod.POST)
    public User selectBycustomer(@RequestBody User user){

        return userMapper.selectBycustomer(user);
    }

    @RequestMapping(value = "user", method = RequestMethod.POST)
    public Integer save(@RequestBody User user){
        return userMapper.insert(user);
    }
}
