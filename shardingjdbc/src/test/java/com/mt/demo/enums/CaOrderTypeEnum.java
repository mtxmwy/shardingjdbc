package com.mt.demo.enums;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public enum CaOrderTypeEnum {
    /**
     * 新开类型
     */
    NewOpen(0, "新开", 10, new String[]{"82001", "9011001", "9031101", "9041001"}),
    ReNewal(1, "续期", 60, new String[]{"82002", "9011003", "9031103", "9041003"}),
    ReNew(2, "补办", 20, new String[]{"82003", "9011002", "9031102", "9041002"}),
    Change(3, "变更", 50, new String[]{"82006"}),
    ReDo(4, "重做", 30, new String[]{""}),
    Maintenance(5, "维修", 40, new String[]{"82008"}),
    Cancellation(6, "注销", 70, new String[]{"82004"}),
    Unlock(7, "解锁", 80, new String[]{"82007"}),
    ReportLoss(8, "挂失", 90, new String[]{"82005"}),
    Sample(9, "样品", 0, new String[]{"82009"}),
    Jingdouyun(10, "精斗云", 0, new String[]{"85001"}),
    Zhangwuyou(11, "账无忧V5.0", 0, new String[]{"85002"});


    /**
     * 是否是需要支付的类型
     *
     * @param orderType 订单类型
     * @return
     */
    public static boolean isPay(Integer orderType) {
        return orderType.equals(NewOpen.typeCode) || orderType.equals(ReNewal.typeCode) || orderType.equals(ReNew.typeCode) || orderType.equals(Jingdouyun.typeCode) || orderType.equals(Zhangwuyou.typeCode);
    }


    /**
     * 是否是CA业务的订单类型
     *
     * @param orderType 订单类型
     * @return
     */
    public static boolean isCaOrderType(Integer orderType) {
        Set<Integer> set = Arrays.stream(CaOrderTypeEnum.values()).map(CaOrderTypeEnum::getTypeCode).collect(Collectors.toSet());
        return set.contains(orderType);
    }


    private Integer typeCode;

    private String typeValue;

    private Integer oldCode;

    private String[] kingDeeGroup;

    CaOrderTypeEnum(Integer typeCode, String typeValue, Integer oldCode, String[] kingDeeGroup) {
        this.typeCode = typeCode;
        this.typeValue = typeValue;
        this.oldCode = oldCode;
        this.kingDeeGroup = kingDeeGroup;
    }

    public Integer getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(Integer typeCode) {
        this.typeCode = typeCode;
    }

    public String getTypeValue() {
        return typeValue;
    }

    public void setTypeValue(String typeValue) {
        this.typeValue = typeValue;
    }

    public Integer getOldCode() {
        return oldCode;
    }

    public void setOldCode(Integer oldCode) {
        this.oldCode = oldCode;
    }

    public String[] getKingDeeGroup() {
        return kingDeeGroup;
    }

    public static String getTypeValueByTypeCode(Integer typeCode) {
        for (CaOrderTypeEnum value : CaOrderTypeEnum.values()) {
            if (value.getTypeCode().equals(typeCode)) {
                return value.getTypeValue();
            }
        }
        return null;
    }

    public static Integer getOldCodeByTypeCode(Integer typeCode) {
        for (CaOrderTypeEnum value : CaOrderTypeEnum.values()) {
            if (value.getTypeCode().equals(typeCode)) {
                return value.getOldCode();
            }
        }
        return null;
    }

    /**
     * 根据产品code获取电子印章类型
     *
     * @param productCode 产品code
     * @return
     */
    public static Integer getTypeCodeByProductCode(String productCode) {
        String kingDeeGroup;
        if (productCode.startsWith("8")) {
            //安印产品的只用按照前五位编码区分
            kingDeeGroup = productCode.substring(0, 5);
        } else {
            kingDeeGroup = productCode.substring(0, 7);
        }
        for (CaOrderTypeEnum item : CaOrderTypeEnum.values()) {
            if (Arrays.asList(item.kingDeeGroup).contains(kingDeeGroup)) {
                return item.typeCode;
            }
        }
        return null;
    }

}
