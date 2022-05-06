package com.mt.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person implements Serializable {

    private Integer id;
    private Integer age;
    private String name;
    private String nick;
    private String address;

    public Person(Integer id, Integer age, String name, String nick, String address) {
        this.id = id;
        this.age = age;
        this.name = name;
        this.nick = nick;
        this.address = address;
    }

    @Size(max = 16,message = "手机号 最多16位")
    private String phone;
}
