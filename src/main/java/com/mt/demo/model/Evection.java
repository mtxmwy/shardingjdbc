package com.mt.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evection implements Serializable {
    private Long id;
    private String evectionName;
    private Double num;
    private Date beginTime;
    private Date endTime;
    private String reason;
    private String desraption;
}
