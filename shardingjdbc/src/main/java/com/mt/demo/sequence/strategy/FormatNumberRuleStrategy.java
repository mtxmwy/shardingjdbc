package com.mt.demo.sequence.strategy;

/**
 * 转化生成数字格式
 * 运用策略模式
 */
public interface FormatNumberRuleStrategy {

    /**
     * 格式化数字为指定字符串
     * @param num
     * @return
     */
    String formatNumber(long num);

}
