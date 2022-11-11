package com.mt.test.pattern;

/**
 * @Description TODO
 */
public class Result {
    private boolean isAutoAudit;
    private String info;

    public Result(){}

    public Result(boolean isAutoAudit, String info) {
        super();
        this.isAutoAudit = isAutoAudit;
        this.info = info;
    }

    public boolean isAutoAudit() {
        return isAutoAudit;
    }

    public void setAutoAudit(boolean autoAudit) {
        isAutoAudit = autoAudit;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
}
