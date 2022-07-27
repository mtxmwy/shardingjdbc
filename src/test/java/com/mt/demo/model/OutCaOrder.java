package com.mt.demo.model;

import com.mt.demo.enums.CaOrderTypeEnum;
import lombok.Data;

/**
 * @Description TODO
 */

@Data
public class OutCaOrder extends OutOrderQuery {

    private String auditPassTime;

    private Integer orderType;

    private String orderTypeName;

    public String getOrderTypeName() {
        return CaOrderTypeEnum.getTypeValueByTypeCode(orderType);
    }

    @Override
    public String toString() {
        return super.toString()+"\n"+"OutCaOrder{" +
                "auditPassTime='" + auditPassTime + '\'' +
                '}';
    }
}
