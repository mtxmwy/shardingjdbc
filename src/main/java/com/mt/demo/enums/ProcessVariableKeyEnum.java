package com.mt.demo.enums;

/**
 * 全局流程变量KEY枚举(只列出key)
 */
public enum ProcessVariableKeyEnum {

    // 所有流程通用
    PROCESS_STARTER_ID("PROCESS_STARTER_ID", "流程发起人ID"),
    PROCESS_START_TIME("PROCESS_START_TIME", "流程发起时间"),
    // 部门附带区域一起存，减少流程变量使用，减轻数据库压力
    OPEN_ORDER_USER_DEPT_DOT_AREA("OPEN_ORDER_USER_DEPT_DOT_AREA", "开单人部门.区域"),
    // 部分流程使用
    DB_PROCESS_RECEIVE_DEPT_ID("DB_PROCESS_RECEIVE_DEPT_ID", "调拨流程接收部门Id"),
    CA_DETAIL_TYPE("CA_DETAIL_TYPE", "CA业务细分类型"),
    ORDER_PRODUCT_NAME("ORDER_PRODUCT_NAME", "承接单产品名称"),
    KPSQ_INVOICE_TITLE("KPSQ_INVOICE_TITLE", "发票抬头"),
    DBD_BUSINESS_ENTERPRISE("DBD_BUSINESS_ENTERPRISE", "代办业务企业"),
    SIGNET_COMPANY("SIGNET_COMPANY", "印章单位"),
    OPEN_ORDER_USER_DEPT_ID("OPEN_ORDER_USER_DEPT_ID", "开单用户部门ID"),
    ORDER_TYPE_KEY("ORDER_TYPE_KEY", "订单类型标识"),
    ONLINE_ORDER_GUIDE_ID("ONLINE_ORDER_GUIDE_ID", "线上订单专属导购ID"),
    ONLINE_ORDER_GUIDE_NAME("ONLINE_ORDER_GUIDE_NAME", "线上订单专属导购名称"),
    ONLINE_ORDER_APPLY_TIME("ONLINE_ORDER_APPLY_TIME", "线上订单退款申请时间"),
    CUSTOMER_NAME_DOT_TYPE("CUSTOMER_NAME_DOT_TYPE", "客户名称和客户类型")
    ;

    private String key;
    private String name;

    private ProcessVariableKeyEnum(String key, String name) {
        this.key = key;
        this.name = name;
    }

    public String getKey() {
        return key;
    }

    public String getName() {
        return name;
    }

    public static String getNameByKey(String key) {
        for (ProcessVariableKeyEnum value : ProcessVariableKeyEnum.values()) {
            if (value.getKey().equals(key)) {
                return value.getName();
            }
        }
        return null;
    }
}
