package com.mt.demo.model;

import com.mt.demo.enums.ProxyOrderTypeEnum;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description TODO
 */
@Data

public class OutProxyOrder  extends OutOrderQuery{

    private String orderType;

    private String orderTypeName;

    public String getOrderTypeName() {
        return ProxyOrderTypeEnum.getValueByCode(orderType);
    }

    private Integer itemSum;

    private Integer invoiceStatus;

    private BigDecimal owePrice;

    private Date accountTimeStart;

    private Date accountTimeEnd;

    private Integer signStatus;

    private String businessEnterprise;

    @Override
    public String toString() {
        return super.toString()+"\n"+"OutProxyOrder{" +
                "orderType=" + orderType +
                ", orderTypeName=" + getOrderTypeName() +
                ", itemSum=" + itemSum +
                ", invoiceStatus=" + invoiceStatus +
                ", owePrice=" + owePrice +
                ", accountTimeStart=" + accountTimeStart +
                ", accountTimeEnd=" + accountTimeEnd +
                ", signStatus=" + signStatus +
                ", businessEnterprise='" + businessEnterprise + '\'' +
                '}';
    }
}
