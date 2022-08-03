package com.mt.demo.model;

import com.mt.demo.enums.KdWayEnum;
import com.mt.demo.enums.OrderStatusEnum;
import com.mt.demo.enums.RefundStatusEnum;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @Description TODO
 */
@Data
@ToString
public class OutOrderQuery {

   // = "承接单id")
    private Integer orderId;

   // = "承接单号")
    private String orderNo;

   // = "状态，0：保存中，1：已提交审核中，2：审核驳回，4：审核通过")
    private Integer status;

    private String orderStatus;

    public String getOrderStatus() {
        return OrderStatusEnum.getValueByCode(status);
    }

    // = "印章单位")
    private String signetCompany;

   // = "客户名称")
    private String customerName;

   // = "客户编码")
    private String customerNo;

   // = "联系人姓名")
    private String contactName;

   // = "联系人编码")
    private String contactNo;

   // = "联系人手机")
    private String contactPhone;

   // = "订单金额")
    private BigDecimal totalPrice;

   // = "应收金额")
    private BigDecimal actualPrice;

   // = "实际应收金额")
    private BigDecimal couponAfterMoney;

   // = "已付金额")
    private BigDecimal paidMoney;

   // = "欠款金额")
    private BigDecimal debt;

   // = "开单人")
    private String createUser;

   // = "开单人id")
    private Integer createBy;

   // = "开单时间")
    private String createTime;

   // = "营业部名称")
    private String deptName;

   // = "开票状态。0：未开票  1：申请中   2：已开票")
    private Integer kpState;

   // = "变更状态  0：没有变更，1：被变更审核中，2：被变更审核通过，3：变更撤销，4：变更驳回，5：变更单审核中，6：变更单审核通过，7：变更单撤销，8：变更单驳回")
    private Integer changeStatus;

   // = "凭据单号")
    private String voucherSn;

   // = "营业部id")
    private Integer deptId;

   // = "状态名称")
    private String statusName;

   // = "取货地点")
    private String pickupLocation;

   // = "取货编码")
    private String pickupLocationCode;

   // = "取货地点id")
    private Integer deptExtId;

   // = "订单备注")
    private String remark;

   // = "客户分类，1:中介，2:散户")
    private Integer customerType;

    private String customerTypeName;

    public String getCustomerTypeName() {
        if(null == customerType){
            return "";
        }
        if(1 == customerType){
            return "中介";
        }else {
            return "散户";
        }
    }

    // = "区域")
    private String districtName;

   // = "退款状态")
    private Integer refundStatus;

    public String getRefundStatusName() {
        return RefundStatusEnum.getValueByCode(refundStatus);
    }

    private String refundStatusName;

   // = "生产状态")
    private Integer produceStatus;


    /**
     * 业绩归属店员账号ID
     */
   // = "业绩归属店员账号ID")
    private Integer performanceAffiliationUserId;

    /**
     * 业绩归属店员名称
     */
   // = "业绩归属店员名称")
    private String performanceAffiliationUserName;

    /**
     * 业绩归属营业部ID
     */
   // = "业绩归属营业部ID")
    private Integer performanceAffiliationDeptId;

    /**
     * 业绩归属营业部名称
     */
   // = "业绩归属营业部名称")
    private String performanceAffiliationDeptName;

   // = "开单方式")
    private Integer kdWay;

    public String getOrderKdWay() {
        return KdWayEnum.getValueByCode(kdWay);
    }

    private String orderKdWay;


}
