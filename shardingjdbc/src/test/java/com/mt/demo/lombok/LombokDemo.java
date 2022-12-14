package com.mt.demo.lombok;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description TODO
 */
@Data
@EqualsAndHashCode(exclude = {"shap"})
public class LombokDemo extends Animals {
    private int id;
    private String shap;

}
