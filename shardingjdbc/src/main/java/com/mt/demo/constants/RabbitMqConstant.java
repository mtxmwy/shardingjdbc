package com.mt.demo.constants;

public interface RabbitMqConstant {

    /**
     * 异常邮件交换机
     */
    String EXCHANGE_SEND_EX_MAIL = "SEND_EX_MAIL";
    /**
     * 异常邮件队列
     */
    String QUEUE_ACCESS_EX_MAIL = "ACCESS_EX_MAIL";

    /**
     * 工作流发起流程的交换机
     */
    String EXCHANGE_ACT_PROCESS_START = "EX_ACT_PROCESS_START";

    /**
     * 工作流删除再新增流程的交换机
     */
    String EXCHANGE_ACT_PROCESS_DELETE_ADD = "EX_ACT_PROCESS_DELETE_ADD";


    /**
     * 工作流删除再新增流程的队列
     */
    String QUEUE_ACT_PROCESS_DELETE_ADD = "QU_ACT_PROCESS_DELETE_ADD";

    /**
     * 工作流发起流程的队列
     */
    String QUEUE_ACT_PROCESS_START = "QU_ACT_PROCESS_START";

    /**
     * 流程结束的交换机
     */
    String EXCHANGE_ACT_PROCESS_END = "EX_ACT_PROCESS_END";

    /**
     * 承接单流程结束的队列
     */
    String QUEUE_ACT_PROCESS_CJD_END = "QU_ACT_PROCESS_CJD_END";

    /**
     * 承接变更单流程结束的队列
     */
    String QUEUE_ACT_PROCESS_CJBGD_END = "QU_ACT_PROCESS_CJBGD_END";

    /**
     * CA单审核流程结束队列
     */
    String QUEUE_ACT_PROCESS_CAD_END = "QU_ACT_PROCESS_CAD_END";


    /**
     * CA变更单流程结束的队列
     */
    String QUEUE_ACT_PROCESS_CABGD_END = "QU_ACT_PROCESS_CABGD_END";


    /**
     * 业绩调整流程结束队列
     */
    String QUEUE_ACT_PROCESS_YJTZ_END = "QU_ACT_PROCESS_YJTZ_END";


    /**
     * 线上订单退款审核结束
     */
    String QUEUE_ACT_PROCESS_H5TK_END = "QU_ACT_PROCESS_H5TK_END";


    /**
     * 安印订单审核流程结束队列
     */
    String QUEUE_ACT_PROCESS_AY_END = "QU_ACT_PROCESS_AY_END";

    /**
     * 安印变更单审核流程结束队列
     */
    String QUEUE_ACT_PROCESS_AYBGD_END = "QU_ACT_PROCESS_AYBGD_END";

    /**
     * 安印退款单审核流程结束队列
     */
    String QUEUE_ACT_PROCESS_AYTH_END = "QU_ACT_PROCESS_AYTH_END";

    /**
     * 客户返利方案配置流程结束队列
     */
    String QUEUE_ACT_PROCESS_FLFA_END = "QU_ACT_PROCESS_FLFA_END";


    /**
     * 客户返利申请配置流程结束队列
     */
    String QUEUE_ACT_PROCESS_KHFL_END = "QU_ACT_PROCESS_KHFL_END";

    /**
     * 物流装货/卸货  交换机
     */
    String EXCHANGE_LOGISTIC_LOADING_OR_UNLOADING = "EX_LOGISTIC_LOADING_OR_UNLOADING";

    /**
     * 物流装货/卸货  队列
     */
    String QUEUE_LOGISTIC_LOADING_OR_UNLOADING = "QU_LOGISTIC_LOADING_OR_UNLOADING";

    /**
     * 同步订单到旧系统交换机
     */
    String EXCHANGE_SYNC_ORDER_TO_OLD_ERP = "EX_SYNC_ORDER_TO_OLD_ERP";

    /**
     * CJD同步订单到旧系统队列
     */
    String QUEUE_SYNC_ORDER_TO_OLD_ERP_FOR_CJD = "QU_SYNC_ORDER_TO_OLD_ERP_FOR_CJD";

    /**
     * CJBGD同步订单到旧系统队列
     */
    String QUEUE_SYNC_ORDER_TO_OLD_ERP_FOR_CJBGD = "QU_SYNC_ORDER_TO_OLD_ERP_FOR_CJBGD";

    /**
     * CJSHD同步订单到旧系统队列
     */
    String QUEUE_SYNC_ORDER_TO_OLD_ERP_FOR_CJSHD = "QU_SYNC_ORDER_TO_OLD_ERP_FOR_CJSHD";

    /**
     * CAD同步订单到旧系统队列
     */
    String QUEUE_SYNC_ORDER_TO_OLD_ERP_FOR_CAD = "QU_SYNC_ORDER_TO_OLD_ERP_FOR_CAD";


    /**
     * 定义死信队列相关信息  死信队列
     */
    String DEAD_QUEUE_NAME = "QU_COMMON_DEAD_QUEUE_EXTEND";

    /**
     * 定义死信队列相关信息  死信路由key    可以不用设置，不设置的时候使用原队列的routing_key
     */
    String DEAD_ROUTING_KEY = "dead_routing_key";

    /**
     * 定义死信队列相关信息  死信交换机
     */
    String DEAD_EXCHANGE_NAME = "EX_COMMON_DEAD_EXCHANGE_EXTEND";

    /**
     * 死信队列 交换机标识符(不可更改)
     */
    String DEAD_LETTER_QUEUE_KEY = "x-dead-letter-exchange";


    /**
     * 死信队列交换机绑定键标识符(不可更改)   可以不用设置，不设置的时候使用原队列的routing_key
     */
    String DEAD_LETTER_ROUTING_KEY = "x-dead-letter-routing-key";

    String PROXY_REFUND_CHANGE_COST_EXCHANGE = "PROXY_REFUND_CHANGE_COST_EXCHANGE";

    String PROXY_REFUND_CHANGE_COST_QUEUE = "PROXY_REFUND_CHANGE_COST_QUEUE";

    String QUALITY_NOTIFY_EXCHANGE = "QUALITY_NOTIFY_EXCHANGE";

    String QUALITY_NOTIFY_QUEUE = "QUALITY_NOTIFY_QUEUE";

    String QUALITY_UPDATE_NOTIFY_EXCHANGE = "QUALITY_UPDATE_NOTIFY_EXCHANGE";

    String QUALITY_UPDATE_NOTIFY_QUEUE = "QUALITY_UPDATE_NOTIFY_QUEUE";

    String ANNOUNCEMENT_NOTIFY_EXCHANGE = "ANNOUNCEMENT_NOTIFY_EXCHANGE";

    String ANNOUNCEMENT_NOTIFY_QUEUE = "ANNOUNCEMENT_NOTIFY_QUEUE";

    /**
     * 流程流转中设置全局流程变量的交换机
     */
    String EXCHANGE_ACT_PROCESS_ADD_WHOLE_SCOPE_VARIABLE = "EX_ACT_PROCESS_ADD_WHOLE_SCOPE_VARIABLE";

    /**
     * 流程流转中设置全局流程变量的交换机
     */
    String QUEUE_ACT_PROCESS_ADD_WHOLE_SCOPE_VARIABLE = "QU_ACT_PROCESS_ADD_WHOLE_SCOPE_VARIABLE";


    /**
     * 员工积分相关交换机
     */
    String EXCHANGE_EMPLOYEE_INTEGRAL = "EX_EMPLOYEE_INTEGRAL";


    /**
     * 员工积分计算队列
     */
    String QUEUE_EMPLOYEE_INTEGRAL_CALCULATE = "QU_EMPLOYEE_INTEGRAL_CALCULATE";

    String test_routing_key = "test_routing_key";

}
