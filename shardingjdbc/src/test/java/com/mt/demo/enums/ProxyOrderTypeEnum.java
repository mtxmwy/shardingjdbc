package com.mt.demo.enums;

public enum ProxyOrderTypeEnum {
    ZC("01", "注册业务"),
    BG("02", "变更业务"),
    ZX("03", "注销业务"),
    TS("04", "特殊业务"),
    ZS("05", "知识产权"),
    CS("06", "财税业务"),
    HY("07", "会员业务"),
    ZH("0", "组合及套餐"),
    construction("08","建筑业资质"),
    modification("09","企业信用修复")
    ;

    public static String getValueByCode(String code) {
        for (ProxyOrderTypeEnum value : ProxyOrderTypeEnum.values()) {
            if (value.getCode().equals(code)) {
                return value.getValue();
            }
        }
        return "";
    }

    private String code;

    private String value;

    ProxyOrderTypeEnum(String code, String value) {
        this.code = code;
        this.value = value;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
