package com.mt.demo;

import com.mt.demo.mapper.UserInfo;
import com.mt.demo.model.Sum;
import com.mt.demo.model.SumDetail;
import org.junit.Test;

import java.util.*;
import java.util.concurrent.CountDownLatch;

/**
 * @Description: 寻找旋转排序数组中的最小值
 * @Author: mutong
 * @CreateDate: 2021/4/8 11:20
 * @UpdateUser: mutong
 * @UpdateDate: 2021/4/8 11:20
 */

public class findMin {

    public static volatile int count = 0;
    private Object lock = new Object();

    public synchronized void testSync(){
//        synchronized (lock){
        count++;
        System.out.println("testSYnc:"+count);
//        }
    }

    @Test
    public void latch() throws InterruptedException {


        CountDownLatch downLatch = new CountDownLatch(5);
        int i = 0;
        while (i < 5) {
            new Thread(() -> {
                testSync();
                downLatch.countDown();
            }).start();
//            IntegralDataProd.poolExecutor.execute(()->new DataZhFuCompare().testSync());
            i++;

        }
        downLatch.await();
        System.out.println("main:"+count);
    }

    @Test
    public void tess() {

       /* String contactName = "牟通牟通牟通牟通牟通牟通服务订单号获取业务专用章财务专用章某你";
        if(contactName != null && contactName.length() > 30){
            contactName = contactName.substring(contactName.length()-30,contactName.length());
            System.out.println(contactName);
        }

        List<String>  list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");

        list = list.subList(1,list.size());
        for (String s : list) {
            System.out.println(s);
        }*/

    /*   BigDecimal margin = new BigDecimal(-100);
        System.out.println(margin.compareTo(BigDecimal.ZERO) != 0);*/

   /* BigDecimal hell = new BigDecimal("+0");
        System.out.println(hell);

    }*/

//        List<UserInfo> list = new ArrayList<>();
//        list.add(new UserInfo().setId(1).setAge(18).setCode("1"));
//        list.add(new UserInfo().setId(2).setAge(30).setCode("2"));
//        list.add(new UserInfo().setId(3).setAge(31).setCode("3"));
//        list.add(new UserInfo().setId(4).setAge(18));
//        list.add(new UserInfo().setId(2).setAge(23).setCode("5"));
//        list.add(new UserInfo().setId(3).setAge(31).setCode("6"));
//
//        list.stream().filter(user-> StringUtils.isNotBlank(user.getCode())).collect(Collectors.groupingBy(UserInfo::getCode)).entrySet().stream().forEach(entry -> {
//            System.out.println(entry.getKey()+" "+entry.getValue());
//                }
//        );

        UserInfo userInfo = new UserInfo();
        userInfo.setName("mutong");
        userInfo.setCode("200");

        UserInfo userInfo2 = new UserInfo();
        userInfo2.setName("mutong");
        userInfo2.setCode("200");

        UserInfo userInfo3 = new UserInfo();
        userInfo3.setName("mutong");
        userInfo3.setCode("201");

        System.out.println(userInfo.hashCode() + " " + userInfo2.hashCode() + " " + userInfo3.hashCode());


        OrderModel model = new OrderModel();
        model.setAge(15);
        model.setOrderNo("111");
        List<UserInfo> list = new ArrayList<>();
        list.add(userInfo);
        model.setList(list);

        OrderModel mode2 = new OrderModel();
        mode2.setAge(14);
        mode2.setOrderNo("111");
        List<UserInfo> list2 = new ArrayList<>();
        list2.add(userInfo2);
        mode2.setList(list2);

        System.out.println(model.hashCode() + " " + mode2.hashCode());

//        Set<String> stringSet = new HashSet<>();
//        stringSet.add("你");
//        stringSet.add("无");
//        stringSet.remove("无");
//        stringSet.forEach(v->{
//            System.out.println(v);
//        });

//        Set<Integer> collect = list.stream().map(UserInfo::getAge).collect(Collectors.toSet());
//
//        List<Sum> sumList = new ArrayList<>();
//        list.stream().collect(Collectors.groupingBy(UserInfo::getId, Collectors.groupingBy(UserInfo::getAge))).forEach((key, value) -> {
//            System.out.println("key :" + key + "   value:" + value);
//            Sum sum = getSum(key, collect);
//            value.forEach((akey, avalue) -> {
//
//                SumDetail detail = sum.getList().get(akey);
//
//                avalue.stream().forEach(info -> {
//                    if (sum.getList().containsKey(info.getAge())) {
//                        detail.setAcount(detail.getAcount() + 1);
//                        detail.setAges(detail.getAges() + info.getAge());
//                    }
//                });
//
//
//            });
//            sumList.add(sum);
//        });
//
//        sumList.forEach(info->{
//            System.out.println(info);
//        });


//        Map<BigDecimal,Integer> map = new HashMap<>();
////        map.put(new BigDecimal(60.00),1);
////        System.out.println(map.containsKey(new BigDecimal(60.00)));
////
////        System.out.println(map.get(new BigDecimal(60.00)));

//        Set<String> collect = new TreeSet<>();
//        collect.add("11.00");
//        collect.add("33.00");
//        collect.add("22.00");
//        collect.add("88");
//        collect.add("1");
//
//        Set<BigDecimal> set = new TreeSet<>();
//        set.add(new BigDecimal(11.00));
//        set.add(new BigDecimal(33));
//        set.add(new BigDecimal(22.00));
//        set.add(new BigDecimal(88));
//        set.add(new BigDecimal(1));
//
//        Integer num = 190000;
//        System.out.println((char)num.intValue());
//
//        Map<String, Object> excelMap = new LinkedHashMap<>();
//
//        excelMap.put("orgName","木提供");
//        excelMap.put("11.00",1);
//        excelMap.put("15",6);
//        excelMap.put("65",8);
//        excelMap.put("100",6);
//        excelMap.put("131",6);
//        excelMap.put("131",50);
//        excelMap.put("331",50);
//        excelMap.put("合计","全部");
//        excelMap.remove("orgName");
//        excelMap.remove("合计");
//
//        for (Map.Entry<String, Object> stringObjectEntry : excelMap.entrySet()) {
//            System.out.println(stringObjectEntry.getKey() + " value:"+ stringObjectEntry.getValue());
//        }

//        String[] titlePrice = new String[collect.size()];
//        collect.toArray(titlePrice);

//        Double[] titlePrice = {11.00,33.00,22.00,88,1};
//        Arrays.sort(titlePrice);
//
//
//        for (String s : titlePrice) {
//            System.out.println(s);
//        }

//        String[] title = new String[titlePrice.length + 2];
//        System.arraycopy(titlePrice, 0, title, 1, titlePrice.length);
//        title[0] = "                        结算单价\n   公司";
//        title[title.length - 1] = "合计";
//        for (String s : title) {
//            System.out.println(s);
//        }
    }

    @Test
    public void test() {
        int nums[] = {11, 13, 15, 17};
//        for (int num : nums) {
//            System.out.println(num);
//        }
        int minNum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[i - 1]) {
                minNum = nums[i];
                break;
            }
        }
        System.out.println(minNum);

    }

    @Test
    public void test1() {
        //4,5,6,7,0,1,2
        //11,13,15,17
        int nums[] = {11, 13, 15, 17};
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int middle = low + (high - low) / 2;

            if (nums[middle] <= nums[high]) { //在右边
                high = middle;
            } else { //在左边
                low = middle + 1;
            }
        }
        System.out.println(nums[low]);

    }



    private Sum getSum(Integer id, Set<Integer> collect) {
        Sum sum = new Sum();
        sum.setId(id);
        Map<Integer, SumDetail> list = new HashMap<>();
        collect.forEach(info -> {
            SumDetail detail = new SumDetail(0, 0);
            list.put(info, detail);
        });
        sum.setList(list);
        return sum;
    }

}
