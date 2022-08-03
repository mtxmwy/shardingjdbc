package com.mt.demo.model;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class InTaskConditionQuery implements Serializable {

    private static final long serialVersionUID = -1245888148701058140L;
    //    (value = "起时间")
    private Date afterDate;
    //    (value = "安印业务类型 1CA业务 2 UKEY  3项目系统")
    private Integer anyinBusinessType;
    //    (value = "止时间")
    private Date beforeDate;
    //    (value = "ca细分业务类型")
    private Integer caOrderType;
    //    (value = "政务承接单标识")
    private Boolean cjdGovernment;
    //    (value = "承接单加急标识")
    private Boolean cjdHurry;
    //    (value = "客户名称")
    private String customerName;
    //    (value = "异常运单")
    private Boolean exceptionOrder;
    //    (value = "发票抬头")
    private String invoiceTitle;
    //    (value = "线上订单是否转开ERP订单")
    private Boolean isCreateOrder;
    //每页条数
    private int limit = 10;
    //    (value = "是否需要快递")
    private Boolean needDelivery;
    //    (value = "订单异常状态。0正常   1异常  2已处理")
    private Integer orderExceptionStatus;
    //    (value = "订单单号")
    private String orderNo;
    //当前页码
    private int page = 1;
    //    (value = "打印条码状态。0无需打印；1未打印；2已打印")
    private Integer printBarcodeStatus;
    //    (value = "审核状态")
    private Integer processStatus;
    private List<String> processTypeList;
    //    (value = "印章单位")
    private String signetCompany;
    //    (value = "发起人部门名称列表")
    private List<String> starterDeptNameList;
    //    (value = "发起人")
    private String starterName;
    //    (value = "标签类型:true-仅展示玛瑙玉石标签,false-展示全部")
    private Boolean tagFlag;
}
