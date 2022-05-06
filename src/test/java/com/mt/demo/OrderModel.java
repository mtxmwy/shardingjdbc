package com.mt.demo;

import com.mt.demo.mapper.UserInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;
import java.util.Objects;

@Data
public class OrderModel {
    private String orderNo;
    private Integer age;

    private List<UserInfo> list;

    public List<UserInfo> getList() {
        return list;
    }

    public void setList(List<UserInfo> list) {
        this.list = list;
    }

//    public String getOrderNo() {
//        return orderNo;
//    }
//
//    public void setOrderNo(String orderNo) {
//        this.orderNo = orderNo;
//    }
//
//    public Integer getAge() {
//        return age;
//    }
//
//    public void setAge(Integer age) {
//        this.age = age;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        OrderModel model = (OrderModel) o;
//        return Objects.equals(orderNo, model.orderNo) &&
//                Objects.equals(age, model.age) &&
//                Objects.equals(list, model.list);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(orderNo, age, list);
//    }
}
