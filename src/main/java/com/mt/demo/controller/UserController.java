package com.mt.demo.controller;

import com.mt.demo.dao.UserMapper;
import com.mt.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Description TODO
 */
@RequestMapping("/user")
@RestController
public class UserController {
    @Autowired
    private UserMapper userMapper;

    @RequestMapping(value = "get/{id}", method = RequestMethod.GET)
    public User getInfoById(@PathVariable("id") Integer id){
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
}
