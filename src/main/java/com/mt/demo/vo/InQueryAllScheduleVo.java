package com.mt.demo.vo;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mt.demo.utils.DateUtils;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.util.Date;

@Accessors(chain = true)
@Data
public class InQueryAllScheduleVo  {

    public static final String REGEX_DATETIME = "^(((?!0000)[0-9]{4}-((0[1-9]|1[0-2])-(0[1-9]|1[0-9]|2[0-8])|(0[13-9]|1[0-2])-(29|30)|(0[13578]|1[02])-31)|([0-9]{2}(0[48]|[2468][048]|[13579][26])|(0[48]|[2468][048]|[13579][26])00)-02-29)(\\s+([0-1]{1}[0-9]{1}|[2]{1}[0-4]{1}):([0-5]{1}[0-9]{1}):([0-5]{1}[0-9]{1})))$";

    public static final String REGEX_DATE = "(^((?!0000)[0-9]{4}-((0[1-9]|1[0-2])-(0[1-9]|1[0-9]|2[0-8])|(0[13-9]|1[0-2])-(29|30)|(0[13578]|1[02])-31)|([0-9]{2}(0[48]|[2468][048]|[13579][26])|(0[48]|[2468][048]|[13579][26])00)-02-29)$)";


    private Integer routeId;

    private Integer status;

    @JsonProperty(value = "isBox")
    @JsonIgnoreProperties(value = "box")
    private Boolean isBox = false;



    private Integer siteId = -1;


    @NotNull(message = "运送日期不能为空")
    @Pattern(regexp = REGEX_DATE, message = "日期格式：yyyy-MM-dd")
    private String deliveryDate;


    private Integer deptId;

    @JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)

    private Date startTime;
    @JsonFormat(pattern = DateUtils.DATE_TIME_PATTERN)

    private Date endTime;

//    public InDateQuery(String startDate, String endDate) {
//        this.startDate = startDate;
//        this.endDate = endDate;
//        if (StrUtil.isNotBlank(startDate)) {
//            this.startTime = DateUtils.stringToDate(this.startDate + " 00:00:00", DateUtils.DATE_TIME_PATTERN);
//        }
//        if (StrUtil.isNotBlank(endDate)) {
//            this.endTime = DateUtils.stringToDate(this.endDate + " 23:59:59", DateUtils.DATE_TIME_PATTERN);
//        }
//    }

    public Date getStartTime() {
        if (StrUtil.isNotBlank(deliveryDate)) {
            this.startTime = DateUtils.stringToDate(this.deliveryDate + " 00:00:00", DateUtils.DATE_TIME_PATTERN);
        }
        return this.startTime;
    }


    public Date getEndTime() {
        if (StrUtil.isNotBlank(deliveryDate)) {
            this.endTime = DateUtils.stringToDate(this.deliveryDate + " 23:59:59", DateUtils.DATE_TIME_PATTERN);
        }
        return this.endTime;
    }


    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        return java.util.regex.Pattern.matches(REGEX_DATE,s);
    }
}