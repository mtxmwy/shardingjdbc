package com.mt.demo.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@ToString
@Getter
@AllArgsConstructor
public class updateOrder2H5MallEvent {
    private final String orderNo;
    /**
     * 业务类型  1开单  2变更  3退款  4作废   5修改退款状态
     */
    private Integer businessType;
}
