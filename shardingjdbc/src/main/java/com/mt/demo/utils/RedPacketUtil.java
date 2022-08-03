package com.mt.demo.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RedPacketUtil {
    public static List<Integer> divideRedPackage(Integer totalAmount,Integer totalPeopleNum){

        //用户存储每次产生额小红包随机金额List
        List<Integer> amountList = new ArrayList<>();

        //判断总金额和总个数参数的合法性
        if(totalAmount > 0 && totalPeopleNum > 0){
         //记录剩余的总金额-初始化时金额即为红包的总金额
            Integer restAmount = totalAmount;
            //记录剩余的总人数-初始化时即为指定的总人数
            Integer restPeopleNum = totalPeopleNum;
            //定义产生随机数的实例对象
            Random random = new Random();
            for (int i = 0;i< totalPeopleNum - 1;i++){
                // 随机金额R-单位为分
                int amount = random.nextInt(restAmount / restPeopleNum * 2 -1) +1;

                //更新剩余的总金额 M= M—R
                restAmount -= amount;
                //更新剩余的总人数 N=N-1
                restPeopleNum --;

                amountList.add(amount);
            }
            //塞入最后一个金额
            amountList.add(restAmount);
        }
        //返回
        return amountList;
    }
}
