package com.mt.demo.service.impl;

import cn.hutool.core.lang.Snowflake;
import com.mt.demo.model.RedPacketDto;
import com.mt.demo.service.IRedPacketService;
import com.mt.demo.service.IRedService;
import com.mt.demo.utils.RedPacketUtil;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import redis.clients.jedis.commands.JedisCommands;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Log4j2
@Service
public class RedPacketService implements IRedPacketService {

    private static final String keyPrefix = "redis:red:packet:";
    @Autowired
    private IRedService redService;
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * @Description: 红包业务逻辑处理接口-实现类
     * @Author: mutong
     * @CreateDate: 2021/3/22 17:31
     * @UpdateUser: mutong
     * @UpdateDate: 2021/3/22 17:31
     * @Version: Sprint-18
     */
    @Override
    public String handOut(RedPacketDto dto) throws Exception {
        //判断参数的合法性
        if (dto.getTotal() > 0 && dto.getAmount() > 0) {
            List<Integer> list = RedPacketUtil.divideRedPackage(dto.getAmount(), dto.getTotal());
            String timestamp = String.valueOf(System.nanoTime());
            String redId = new StringBuffer(keyPrefix).append(dto.getUserId()).append(":").append(timestamp).toString();
            redisTemplate.opsForList().leftPushAll(redId, list);

            String redTotalKey = redId + ":total";

            redisTemplate.opsForValue().set(redTotalKey, dto.getTotal());

            redService.recordRedPacket(dto, redId, list);
            return redId;
        } else {
            throw new Exception("系统异常-分发红包-参数不合法");
        }
    }

    @Override
    public BigDecimal rob(Integer userId, String redId) throws Exception {

        ValueOperations valueOperations = redisTemplate.opsForValue();
        Object obj = valueOperations.get(redId + userId + ":rob");
        if (null != obj) {
            return new BigDecimal(obj.toString());
        }

        Boolean res = click(redId);
        if (res) {

            //上分布式锁，一个红包每个人只能抢到一次随机金额，既要永远保证一对一关系
            final String lockKey = redId+userId+"-lock";

            Boolean lock = valueOperations.setIfAbsent(lockKey, redId);
            redisTemplate.expire(lockKey,24L,TimeUnit.HOURS);

            try {
                if (lock) {
                    Object value = redisTemplate.opsForList().rightPop(redId);

                    if (null != value) {
                        String redTotalKey = redId + ":total";

                        Integer currTotal = valueOperations.get(redTotalKey) != null ? (Integer) valueOperations.get(redTotalKey) : 0;
                        valueOperations.set(redTotalKey,currTotal -1);

                        BigDecimal result = new BigDecimal(value.toString()).divide(new BigDecimal(100));
                        //存储一下抢红包记录
                        redService.recordRobRedPacket(userId,redId,new BigDecimal(value.toString()));
                        valueOperations.set(redId+userId+":rob",result,24L, TimeUnit.HOURS);

                        log.info("当前yoghurt抢到了红包：userId={}, key={}, 金额={}",userId,redId,result);
                        return result;
                    }
                }
            } catch (Exception e) {
                throw new Exception("系统异常-抢红包-加分布式锁失败");
            }

        }


        return null;
    }

    private Boolean click(String redId) throws Exception {
        ValueOperations valueOperations = redisTemplate.opsForValue();
        String redToalKey = redId + ":total";
        Object total = valueOperations.get(redToalKey);
        if (total != null && Integer.valueOf(total.toString()) > 0) {
            return true;
        }
        return false;
    }





}
