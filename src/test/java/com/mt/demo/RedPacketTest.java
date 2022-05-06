package com.mt.demo;

import com.mt.demo.dao.UserInfoMapper;
import com.mt.demo.mapper.UserInfo;
import com.mt.demo.utils.RedPacketUtil;
import lombok.extern.log4j.Log4j2;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.math.BigDecimal;
import java.util.List;


@RunWith(SpringJUnit4ClassRunner.class)
@Log4j2
public class RedPacketTest {
    @Autowired
    UserInfoMapper userInfoMapper;

    @Test
    public void one() throws Exception {
        Integer amount = 1000;
        Integer total = 10;

        List<Integer> list = RedPacketUtil.divideRedPackage(amount, total);
        log.info("总金额={}分，总个数={}个", amount, total);

        Integer sum = 0;
        for (Integer i : list) {
            log.info("随机金额为：{}分，及为{}元", i, new BigDecimal(i.toString()).divide(new BigDecimal(100)));
            sum += i;
        }
        log.info("所有随机金额叠加之和={}分", sum);
    }


    @Test
    public void mybatis(){
        int id =1;
        UserInfo userInfo = new UserInfo();
        userInfo.setId(id);
        userInfo.setTestid(id);
        userInfo.setCode("1000");
        userInfo.setName("mt");
        userInfoMapper.updateByPrimaryKey(userInfo);
    }
}
