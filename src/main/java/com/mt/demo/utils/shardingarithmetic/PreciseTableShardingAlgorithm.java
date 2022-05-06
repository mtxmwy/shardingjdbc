package com.mt.demo.utils.shardingarithmetic;

import cn.hutool.core.date.DateUtil;
import com.mt.demo.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.shardingsphere.api.sharding.standard.PreciseShardingAlgorithm;
import org.apache.shardingsphere.api.sharding.standard.PreciseShardingValue;

import java.util.Collection;
import java.util.Date;

@Slf4j
public class PreciseTableShardingAlgorithm implements PreciseShardingAlgorithm<String> {


    /**
     * 精确分片算法
     *
     * @param availableTargetNames 所有配置的表列表，这里代表所匹配到库的所有表
     * @param shardingValue        分片值，也就是dau_id的值
     * @return                     所匹配表的结果
     */
    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<String> shardingValue) {

        String value = shardingValue.getValue();

        if (StringUtils.isEmpty(value)) throw new UnsupportedOperationException("preciseShardingValue is null");


        Date time = DateUtils.stringToDate(value,DateUtils.DATE_PATTERN);
        final String yearJoinMonthStr = DateUtils.dateToStryyyy(time);
        log.info("精确分表规则");
        for (String availableTargetName : availableTargetNames) {
            if (availableTargetName.endsWith(yearJoinMonthStr)) {
                return availableTargetName;
            }
        }
        throw new UnsupportedOperationException();
    }

}
