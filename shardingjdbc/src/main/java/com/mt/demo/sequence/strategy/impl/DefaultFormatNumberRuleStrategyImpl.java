package com.mt.demo.sequence.strategy.impl;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.mt.demo.sequence.strategy.FormatNumberRuleStrategy;

import java.util.Date;

/**
 * 默认生成数字对象格式
 */
public class DefaultFormatNumberRuleStrategyImpl implements FormatNumberRuleStrategy {

    public static DefaultFormatNumberRuleStrategyImpl instance = new DefaultFormatNumberRuleStrategyImpl();

    private DefaultFormatNumberRuleStrategyImpl() {
    }

    public static FormatNumberRuleStrategy getDefaultStrategy() {
        return instance;
    }

    @Override
    public String formatNumber(long num) {
        return String.format("%s%05d", DateUtil.format(new Date(), DatePattern.PURE_DATE_FORMAT), num);
    }
}
