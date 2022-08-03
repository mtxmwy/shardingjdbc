package com.mt.demo.enums;

/**
 * @Description TODO
 */
public enum RefundStatusEnum {
    ShenHeZhong(1,"审核中"),
    YiTongGuo(2,"已通过"),
    WeiTongGuo(3,"未通过"),
    YiCheXiao(4,"已撤销"),
    ;
    private Integer code;
    private String value;
    RefundStatusEnum(Integer code, String value){
        this.code = code;
        this.value = value;
    }

    public Integer getCode() {
        return code;
    }

    public String getValue() {
        return value;
    }
    public static String getValueByCode(Integer code){
        for(RefundStatusEnum item : RefundStatusEnum.values()){
            if(code == item.getCode()){
                return item.getValue();
            }
        }
        return "无退款";
    }
}
