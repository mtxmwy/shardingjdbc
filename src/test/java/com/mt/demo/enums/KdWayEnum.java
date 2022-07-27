package com.mt.demo.enums;

public enum KdWayEnum {
    DigitalSeal(1, "数码印章"),
    Online(2, "在线服务开单"),
    Record(3, "备案开单"),
    Normal(4, "普通开单"),
    ;

    private Integer code;

    private String value;

    KdWayEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public static String getValueByCode(Integer code) {
        if(code == null){
            return "";
        }
        for (KdWayEnum value : KdWayEnum.values()) {
            if (value.getCode().equals(code)) {
                return value.getValue();
            }
        }
        return "";
    }
}
