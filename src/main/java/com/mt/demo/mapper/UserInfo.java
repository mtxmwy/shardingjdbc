package com.mt.demo.mapper;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.Objects;

@Accessors(chain = true)
@Data
@ToString
public class UserInfo {
    private Integer id;

    private Integer age;

    private Integer testid;

    private String code;

    private String name;

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        UserInfo userInfo = (UserInfo) o;
//        return Objects.equals(id, userInfo.id) &&
//                Objects.equals(age, userInfo.age) &&
//                Objects.equals(testid, userInfo.testid) &&
//                Objects.equals(code, userInfo.code) &&
//                Objects.equals(name, userInfo.name);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, age, testid, code, name);
//    }
}