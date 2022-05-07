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
public class CustomTableSharding implements StandardShardingAlgorithm<String> {

    @Override
    public String doSharding(final Collection<String> availableTargetNames,
                             final PreciseShardingValue<String> shardingValue) {
        log.info("CustomTableSharding->{}",shardingValue.getValue());

        String value = shardingValue.getValue();

        if (null == value) throw new UnsupportedOperationException("preciseShardingValue is null");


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

    @Override
    public Collection<String> doSharding(final Collection<String> availableTargetNames,
                                         final RangeShardingValue<String> shardingValue) {
        final ArrayList<String> result = new ArrayList<>();
        Range<String> valueRange = shardingValue.getValueRange();

        Date startMillisecond = DateUtils.stringToDate(valueRange.lowerEndpoint(),DateUtils.DATE_PATTERN);
        Date endMillisecond = DateUtils.stringToDate(valueRange.upperEndpoint(),DateUtils.DATE_PATTERN);;

        log.info("range:{}", valueRange);

        // 起始年和结束年
        int startYear = Integer.parseInt(DateUtils.dateToStryyyy(startMillisecond));
        int endYear = Integer.parseInt(DateUtils.dateToStryyyy(endMillisecond));

        log.debug("startYear:{},endYear:{}", startYear, endYear);
        return startYear == endYear ? theSameYear(String.valueOf(startYear), availableTargetNames, result) : differentYear(startYear, endYear, availableTargetNames, result);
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
