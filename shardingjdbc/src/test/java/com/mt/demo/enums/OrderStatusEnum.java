package com.mt.demo.enums;

import java.util.ArrayList;
import java.util.List;

public enum OrderStatusEnum {
    SaveOrder(0, "保存中", "订单保存未提交"),
    AddOrder(1, "审核中", "订单提交后，审核状态"),
    Reject(2, "审核驳回", "审核驳回，可再提交"),
    Approved(3, "待生产", "审核通过待生产"),
    Producing(4, "生产中", "有产品处于生产中状态，CA单没有此状态"),
    Delivering(5, "交付中", "部分产品已交付"),
    Delivered(6, "已交付", "所有产品已交付"),
    Returning(7, "退货中", "订单申请退货，审核中"),
    Returned(8, "已退货", "退货单审核流程已走完，全部通过"),
    Invalidated(9, "已作废", "订单已作废"),
    ReturnCancle(10, "退货取消", "退货已取消")
    ;

    public static boolean isPay(Integer status) {
        return !(status.equals(SaveOrder.statusCode) || status.equals(Invalidated.statusCode));
    }

    /**
     * 校验承接单不能变更订单
     *
     * @param status
     * @return
     */
    public static String checkCannotChange(Integer status) {
        if (status.equals(AddOrder.statusCode) ||
                status.equals(Reject.statusCode) ||
                status.equals(Approved.statusCode)) {
            return null;
        }
        return getValueByCode(status) + "的订单不可变更";
    }

    /**
     *  校验CA单不能变更的订单
     *
     * @param status
     * @return
     */
    public static String checkCaCannotChange(Integer status) {
        if (status.equals(AddOrder.statusCode) ||
                status.equals(Reject.statusCode)) {
            return null;
        }
        return getValueByCode(status) + "的订单不可变更";
    }

    public static Boolean caEnableInvalidatedStatus(Integer statusCode){
        return OrderStatusEnum.SaveOrder.getStatusCode().equals(statusCode)
                || OrderStatusEnum.Reject.getStatusCode().equals(statusCode);
    }


    public static List<Integer> canSyncKingdeeStatusList() {
        List<Integer> list = new ArrayList<>(); // [3, 4, 5, 6, 7, 8, 10]
        list.add(Approved.statusCode);
        list.add(Producing.statusCode);
        list.add(Delivering.statusCode);
        list.add(Delivered.statusCode);
        list.add(Returning.statusCode);
        list.add(Returned.statusCode);
        list.add(ReturnCancle.statusCode);
        return list;
    }

    private Integer statusCode;

    private String statusValue;

    private String statusDescription;

    public static String getValueByCode(Integer statusCode) {
        for (OrderStatusEnum orderStatusEnum : OrderStatusEnum.values()) {
            if (statusCode.equals(orderStatusEnum.statusCode)) {
                return orderStatusEnum.statusValue;
            }
        }
        return null;
    }

    OrderStatusEnum(Integer statusCode, String statusValue, String statusDescription) {
        this.statusCode = statusCode;
        this.statusValue = statusValue;
        this.statusDescription = statusDescription;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatusValue() {
        return statusValue;
    }

    public void setStatusValue(String statusValue) {
        this.statusValue = statusValue;
    }

    public String getStatusDescription() {
        return statusDescription;
    }

    public void setStatusDescription(String statusDescription) {
        this.statusDescription = statusDescription;
    }

    public static boolean isRefundable(Integer statusCode){
//                SaveOrder(0, "保存中", "订单保存未提交"),!!!!
//                AddOrder(1, "开单审核中", "订单提交后，审核状态"),
//                Reject(2, "审核驳回", "审核驳回，可再提交"),
//                Approved(3, "审核通过待生产", "审核通过待生产"),
//                Producing(4, "生产中", "有产品处于生产中状态，CA单没有此状态"),
//                Delivering(5, "交付中", "部分产品已交付"),
//                Delivered(6, "已交付", "所有产品已交付"),
//                Returning(7, "退货中", "订单申请退货，审核中"),!!!
//                Returned(8, "已退货", "退货单审核流程已走完，全部通过"),!!!
//                Invalidated(9, "已作废", "订单已作废");!!!
        OrderStatusEnum[] codes = {
                OrderStatusEnum.AddOrder
                ,OrderStatusEnum.Reject
                ,OrderStatusEnum.Approved
                ,OrderStatusEnum.Producing
                ,OrderStatusEnum.Delivering
                ,OrderStatusEnum.Delivered
        };
        for (OrderStatusEnum item : codes){
            if(item.getStatusCode() == statusCode){
                return true;
            }
        }
        return false;
    }


    /**
     *  可以统计部门营收状态的订单
     *
     * @return
     */
    public static List<Integer> isIncomeOrderStatusList() {
        List<Integer> list = new ArrayList<>(); // [3, 4, 5, 6, 7, 8, 10]
        list.add(AddOrder.statusCode);
        list.add(Reject.statusCode);
        list.add(Approved.statusCode);
        list.add(Producing.statusCode);
        list.add(Delivering.statusCode);
        list.add(Delivered.statusCode);
        list.add(Returning.statusCode);
        list.add(Returned.statusCode);
        list.add(ReturnCancle.statusCode);
        return list;
    }



}
