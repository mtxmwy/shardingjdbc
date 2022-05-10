package com.mt.demo.utils.shardingarithmetic;

import cn.hutool.core.date.DateUtil;
import com.google.common.collect.Range;
import com.mt.demo.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

/**
 * @Description TODO
 */
@Slf4j
public class CustomTableSharding implements StandardShardingAlgorithm {

    @Override
    public Collection<String> doSharding(Collection collection, RangeShardingValue rangeShardingValue) {
            final ArrayList<String> result = new ArrayList<>();
            Range<Date> valueRange = rangeShardingValue.getValueRange();

            Date startMillisecond = valueRange.lowerEndpoint();
            Date endMillisecond = valueRange.upperEndpoint();

            log.info("range:{}", valueRange);

            // 起始年和结束年
            int startYear = Integer.parseInt(DateUtils.dateToStryyyy(startMillisecond));
            int endYear = Integer.parseInt(DateUtils.dateToStryyyy(endMillisecond));

            log.debug("startYear:{},endYear:{}", startYear, endYear);
            return startYear == endYear ? theSameYear(String.valueOf(startYear), collection, result) : differentYear(startYear, endYear, collection, result);

    }

    @Override
    public String doSharding(Collection collection, PreciseShardingValue preciseShardingValue) {
        log.info("CustomTableSharding->{}",preciseShardingValue.getValue());

        String value = (String) preciseShardingValue.getValue();

        if (null == value) throw new UnsupportedOperationException("preciseShardingValue is null");


        Date time = DateUtils.stringToDate(value,DateUtils.DATE_PATTERN);
        final String yearJoinMonthStr = DateUtils.dateToStryyyy(time);
        log.info("精确分表规则");
        for (Object availableTargetName : collection) {
            String name = availableTargetName.toString();
            if (name.endsWith(yearJoinMonthStr)) {
                return name;
            }
        }
        throw new UnsupportedOperationException();
    }

    // 同一年，说明只需要一个库
    private Collection<String> theSameYear(String startTime, Collection<String> availableTargetNames, ArrayList<String> result) {

        for (String availableTargetName : availableTargetNames) {
            if (availableTargetName.endsWith(startTime)) result.add(availableTargetName);
        }
        return result;
    }


    // 跨年
    private Collection<String> differentYear(int startYear, int endYear, Collection<String> availableTargetNames, ArrayList<String> result) {

        for (String availableTargetName : availableTargetNames) {
            for (int i = startYear; i <= endYear; i++) {
                if (availableTargetName.endsWith(String.valueOf(i))) result.add(availableTargetName);
            }
        }
        return result;
    }


    @Override
    public String getType() {
        return null;
    }

    @Override
    public void init() {
    }
}
