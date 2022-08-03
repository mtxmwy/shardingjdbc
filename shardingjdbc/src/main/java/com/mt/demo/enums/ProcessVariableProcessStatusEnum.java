package com.mt.demo.enums;

/**
 * 流程变量之流程状态枚举(属于流程变量，除了key，还列出value)
 */
public enum ProcessVariableProcessStatusEnum {

    PROCESS_STATUS_KEY(0, "PROCESS_STATUS"),
    AUDITING(1, "审核中"),
    PASSED(2, "已通过"),
    NOT_PASS(3, "未通过"),
    CANCELED(4, "已撤销"),
    DELETED(5, "已作废");

    private Integer key;
    private String name;

    private ProcessVariableProcessStatusEnum(Integer key, String name) {
        this.key = key;
        this.name = name;
    }

    public Integer getKey() {
        return key;
    }

    public String getName() {
        return name;
    }

    public static String getNameByKey(Integer key) {
        for (ProcessVariableProcessStatusEnum value : ProcessVariableProcessStatusEnum.values()) {
            if (value.getKey().intValue() == key) {
                return value.getName();
            }
        }
        return null;
    }

}
