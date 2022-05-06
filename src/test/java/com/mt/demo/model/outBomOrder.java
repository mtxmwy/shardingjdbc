package com.mt.demo.model;

import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

@Data
@ToString
public class outBomOrder implements Serializable {

    private static final long serialVersionUID = 3685056518486434254L;
    private String id;
    private String code;
    private String name;
    private String org;
    private String status;
}
