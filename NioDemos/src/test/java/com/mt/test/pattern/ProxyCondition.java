package com.mt.test.pattern;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * @Description TODO
 */
@Data
@AllArgsConstructor
@Builder
public class ProxyCondition {

    private Boolean discount;

    private Boolean bFinance;


    private Boolean bAddition;

    private Boolean bPromotion;
}
