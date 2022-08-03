package com.mt.demo;

import cn.hutool.core.util.StrUtil;

import java.util.Arrays;
import java.util.List;

public enum ProcessKeyEnum {

    /**
     * 流程key
     */
    CHANGE_ORDER_PROCESS("CJBGD", "承接变更单"),
    UNDERTAKE_ORDER_PROCESS("CJD", "承接单"),
    // 加急承接单没有自己的流程，仅用于统计数量及轮询，不可用于发起流程
    CJD_HURRY("CJD_HURRY", "加急的承接单"),
    //政务承接单没有自己的流程，仅用于统计数量及轮询，不可用于发起流程
    CJD_GOVERNMENT("CJD_GOVERNMENT", "政务承接单"),
    CA_ORDER_PROCESS("CAD", "CA单"),
    CA_CHANGE_ORDER_PROCESS("CABGD", "CA变更单"),
    UNDERTAKE_REFUND_ORDER_PROCESS("CJTH", "承接退货单"),
    AFTER_SALE_ORDER_PROCESS("CJSH", "承接售后单"),
    CA_REFUND_ORDER_PROCESS("CATH", "CA退货单"),
    PROXY_ORDER_PROCESS("DBD", "代办单"),
    PROXY_CHANGE_ORDER_PROCESS("DBBG", "代办变更单"),
    PROXY_REFUND_ORDER_PROCESS("DBTH", "代办退货单"),
    DEPT_PAY_ORDER_PROCESS("JKD", "缴款单"),
    INVOICE_ORDER_PROCESS("KPSQ", "开票申请单"),
    PROXY_INVOICE_ORDER_PROCESS("DBKPSQ", "代办开票申请单"),
    ANYIN_INVOICE_ORDER_PROCESS("AYKPSQ", "安印开票申请单"),
    // 仅用于消息中心展示，不可用于发起流程
    INVOICE_CREATE("FPKJ", "发票开具"),
    REFUND_VOUCHER_ORDER_PROCESS("PJTK", "凭据退款单"),
    TRANSFER_ORDER_PROCESS("DB", "调拨单"),
    AFTER_SALE_REFUND_ORDER_PROCESS("SHTK", "售后退款单"),
    PERFORMANCE_ADJUST_APPLY_PROCESS("YJTZ", "业绩调整申请单"),
    H5_REFUND_PROCESS("H5TK", "H5退款单"),
    ANYIN_ORDER_PROCESS("AY", "安印订单"),
    ANYIN_REFUND_ORDER_PROCESS("AYTH", "安印退款订单"),
    ANYIN_CHANGE_ORDER_PROCESS("AYBGD", "安印订单"),
    REBATE_PLAN_PROCESS("FLFA", "返利方案"),
    CUSTOMER_REBATE_PROCESS("KHFL", "客户返利申请"),
    ;

    private String key;
    private String name;

    private ProcessKeyEnum(String key, String name) {
        this.key = key;
        this.name = name;
    }


    /**
     * 判断是否是使用MQ发起流程的
     *
     * @param processKey
     * @return
     */
    public static Boolean isUseMqStartProcess(String processKey) {
        if (StrUtil.isBlank(processKey)) {
            return false;
        }
        List<String> list = Arrays.asList(
                UNDERTAKE_ORDER_PROCESS.key,
                CHANGE_ORDER_PROCESS.key,
                PROXY_ORDER_PROCESS.key,
                CA_ORDER_PROCESS.key,
                CA_CHANGE_ORDER_PROCESS.key,
                PROXY_CHANGE_ORDER_PROCESS.key,
                PERFORMANCE_ADJUST_APPLY_PROCESS.key,
                H5_REFUND_PROCESS.key,
                ANYIN_ORDER_PROCESS.key,
                ANYIN_CHANGE_ORDER_PROCESS.key,
                ANYIN_REFUND_ORDER_PROCESS.key,
                REBATE_PLAN_PROCESS.key,
                CUSTOMER_REBATE_PROCESS.key
        );
        return list.contains(processKey);
    }


    public String getKey() {
        return key;
    }

    public String getName() {
        return name;
    }

    public static String getNameByKey(String key) {
        for (ProcessKeyEnum value : ProcessKeyEnum.values()) {
            if (value.getKey().equals(key)) {
                return value.getName();
            }
        }
        return null;
    }
}