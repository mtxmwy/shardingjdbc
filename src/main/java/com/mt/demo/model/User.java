package com.mt.demo.model;

import cn.hutool.core.util.StrUtil;
import com.mt.demo.utils.DateUtils;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class User implements Serializable {
    private Long id;
    private String name;
    private int userId;
    private String createTime;

    private String startDate;
    private String endDate;

    private Date startTime;

    private Date endTime;

    public Date getStartTime() {
        if (StrUtil.isNotBlank(startDate)) {
            this.startTime = DateUtils.stringToDate(this.startDate + " 00:00:00", DateUtils.DATE_TIME_PATTERN);
        }
        return this.startTime;
    }

    public Date getEndTime() {
        if (StrUtil.isNotBlank(endDate)) {
            this.endTime = DateUtils.stringToDate(this.endDate + " 23:59:59", DateUtils.DATE_TIME_PATTERN);
        }
        return this.endTime;
    }
}