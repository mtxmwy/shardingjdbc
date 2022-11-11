package com.mt.demo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import com.mt.demo.model.OutCaOrder;
import com.mt.demo.model.OutOrderQuery;
import com.mt.demo.model.OutProxyOrder;
import com.mt.demo.utils.DateUtils;
import lombok.extern.log4j.Log4j2;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.junit.Test;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;

import static com.mt.demo.utils.DateUtils.DATE_TIME_PATTERN;

/**
 * @Description TODO
 */


@Log4j2
public class JsonFileTest {


    @Test
    public void exportData() {


        Workbook wb = new SXSSFWorkbook(100);
        Set<String> contactNos = testContactNo();
        writeCJD(wb, contactNos);
        writeCAD(wb, contactNos);
        writeDBD(wb, contactNos);
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(
                    "C:\\Users\\Administrator\\Desktop\\2020历史订单.xls");
            wb.write(fos);
            fos.close();
            // wb 是需要关闭的，否则编译器会有提示
            wb.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    public Set<String> testContactNo() {
        String json = "C:\\Users\\Administrator\\Desktop\\contactNO.json";
        File jsonFile = new File(json);
        //通过上面那个方法获取json文件的内容
        String jsonData = getJsonStr(jsonFile);
        //转json对象
        JSONObject parse = (JSONObject) JSONObject.parse(jsonData);
        //获取主要数据
        JSONArray features = parse.getJSONArray("RECORDS");
        //挨个遍历
        Set<String> hashSet = new HashSet<>();
        for (Object feature : features) {
            JSONObject featureObject = (JSONObject) feature;

            String contactNo = featureObject.getString("contact_no");
            hashSet.add(contactNo);
        }

        System.out.println(hashSet.size());
        return hashSet;
    }

    private void writeCJD(Workbook wb, Set<String> contactNos) {
        Sheet sheet1 = wb.createSheet("承接单");
        Row row = sheet1.createRow(0);
        row.createCell(0).setCellValue("承接单号");
        row.createCell(1).setCellValue("订单状态");
        row.createCell(2).setCellValue("退款状态");
        row.createCell(3).setCellValue("印章单位");
        row.createCell(4).setCellValue("客户");
        row.createCell(5).setCellValue("客户类型");
        row.createCell(6).setCellValue("订单金额");
        row.createCell(7).setCellValue("应收金额");
        row.createCell(8).setCellValue("已付金额");
        row.createCell(9).setCellValue("欠款金额");
        row.createCell(10).setCellValue("凭据单号");
        row.createCell(11).setCellValue("区域");
        row.createCell(12).setCellValue("营业部");
        row.createCell(13).setCellValue("取货地点");
        row.createCell(14).setCellValue("开单人");
        row.createCell(15).setCellValue("开单时间");
        row.createCell(16).setCellValue("开单方式");
        row.createCell(17).setCellValue("21年开过单");
        row.createCell(18).setCellValue("ERP编码");
        List<OutOrderQuery> proxyList = getCJD();
        for (int i = 0; i < proxyList.size(); i++) {
            Row rowBody = sheet1.createRow(i + 1);
            rowBody.createCell(0).setCellValue(proxyList.get(i).getOrderNo());
            rowBody.createCell(1).setCellValue(proxyList.get(i).getOrderStatus());
            rowBody.createCell(2).setCellValue(proxyList.get(i).getRefundStatusName());
            rowBody.createCell(3).setCellValue(proxyList.get(i).getSignetCompany());

            rowBody.createCell(4).setCellValue(proxyList.get(i).getCustomerName());
            rowBody.createCell(5).setCellValue(proxyList.get(i).getCustomerTypeName());
            rowBody.createCell(6).setCellValue("" + proxyList.get(i).getTotalPrice());
            rowBody.createCell(7).setCellValue("" + proxyList.get(i).getActualPrice());
            rowBody.createCell(8).setCellValue("" + proxyList.get(i).getPaidMoney());
            rowBody.createCell(9).setCellValue("" + proxyList.get(i).getDebt());
            rowBody.createCell(10).setCellValue(proxyList.get(i).getVoucherSn());
            rowBody.createCell(11).setCellValue(proxyList.get(i).getDistrictName());
            rowBody.createCell(12).setCellValue(proxyList.get(i).getDeptName());
            rowBody.createCell(13).setCellValue(proxyList.get(i).getPickupLocation());
            rowBody.createCell(14).setCellValue(proxyList.get(i).getCreateUser());
            rowBody.createCell(15).setCellValue(proxyList.get(i).getCreateTime());
            rowBody.createCell(16).setCellValue(proxyList.get(i).getOrderKdWay());
            rowBody.createCell(17).setCellValue("否");
            String contactNo = proxyList.get(i).getContactNo();
            rowBody.createCell(18).setCellValue(contactNo);
            if (contactNos.contains(contactNo)) {
                rowBody.createCell(17).setCellValue("是");
            }


        }
    }

    private void writeCAD(Workbook wb, Set<String> contactNos) {
        Sheet sheet1 = wb.createSheet("CA单");
        Row row = sheet1.createRow(0);
        row.createCell(0).setCellValue("CA单号");
        row.createCell(1).setCellValue("订单类型");
        row.createCell(2).setCellValue("订单状态");
        row.createCell(3).setCellValue("退款状态");
        row.createCell(4).setCellValue("单位名称");
        row.createCell(5).setCellValue("客户");
        row.createCell(6).setCellValue("客户类型");
        row.createCell(7).setCellValue("订单金额");
        row.createCell(8).setCellValue("应收金额");
        row.createCell(9).setCellValue("已付金额");
        row.createCell(10).setCellValue("欠款金额");
        row.createCell(11).setCellValue("凭据单号");
        row.createCell(12).setCellValue("区域");
        row.createCell(13).setCellValue("营业部");
        row.createCell(14).setCellValue("取货地点");
        row.createCell(15).setCellValue("开单人");
        row.createCell(16).setCellValue("开单时间");
        row.createCell(17).setCellValue("审核通过/制作时间");
        row.createCell(18).setCellValue("21年开过单");
        row.createCell(19).setCellValue("ERP编码");
        List<OutCaOrder> caOrderList = getCAD();
        for (int i = 0; i < caOrderList.size(); i++) {
            Row rowBody = sheet1.createRow(i + 1);
            rowBody.createCell(0).setCellValue(caOrderList.get(i).getOrderNo());
            rowBody.createCell(1).setCellValue(caOrderList.get(i).getOrderTypeName());
            rowBody.createCell(2).setCellValue(caOrderList.get(i).getOrderStatus());
            rowBody.createCell(3).setCellValue(caOrderList.get(i).getRefundStatusName());

            rowBody.createCell(4).setCellValue(caOrderList.get(i).getSignetCompany());
            rowBody.createCell(5).setCellValue(caOrderList.get(i).getCustomerName());
            rowBody.createCell(6).setCellValue("" + caOrderList.get(i).getCustomerTypeName());
            rowBody.createCell(7).setCellValue("" + caOrderList.get(i).getTotalPrice());
            rowBody.createCell(8).setCellValue("" + caOrderList.get(i).getActualPrice());
            rowBody.createCell(9).setCellValue("" + caOrderList.get(i).getPaidMoney());
            rowBody.createCell(10).setCellValue("" + caOrderList.get(i).getDebt());
            rowBody.createCell(11).setCellValue(caOrderList.get(i).getVoucherSn());
            rowBody.createCell(12).setCellValue(caOrderList.get(i).getDistrictName());
            rowBody.createCell(13).setCellValue(caOrderList.get(i).getDeptName());
            rowBody.createCell(14).setCellValue(caOrderList.get(i).getPickupLocation());
            rowBody.createCell(15).setCellValue(caOrderList.get(i).getCreateUser());
            rowBody.createCell(16).setCellValue(caOrderList.get(i).getCreateTime());
            rowBody.createCell(17).setCellValue(caOrderList.get(i).getAuditPassTime());
            rowBody.createCell(18).setCellValue("否");
            String contactNo = caOrderList.get(i).getContactNo();
            rowBody.createCell(19).setCellValue(contactNo);
            if (contactNos.contains(contactNo)) {
                rowBody.createCell(18).setCellValue("是");
            }

        }
    }

    private void writeDBD(Workbook wb, Set<String> contactNos) {
        Sheet sheet1 = wb.createSheet("代办单");
        Row row = sheet1.createRow(0);
        row.createCell(0).setCellValue("代办单号");
        row.createCell(1).setCellValue("订单类型");
        row.createCell(2).setCellValue("订单状态");
        row.createCell(3).setCellValue("退款状态");
        row.createCell(4).setCellValue("客户");
        row.createCell(5).setCellValue("客户类型");
        row.createCell(6).setCellValue("订单金额");
        row.createCell(7).setCellValue("应收金额");
        row.createCell(8).setCellValue("已付金额");
        row.createCell(9).setCellValue("欠款金额");
        row.createCell(10).setCellValue("产品数");
        row.createCell(11).setCellValue("开票状态");
        row.createCell(12).setCellValue("合同状态");
        row.createCell(13).setCellValue("凭据单号");
        row.createCell(14).setCellValue("区域");
        row.createCell(15).setCellValue("营业部");
        row.createCell(16).setCellValue("业务企业");
        row.createCell(17).setCellValue("办理业务");
        row.createCell(18).setCellValue("代理记账时间");
        row.createCell(19).setCellValue("开单人");
        row.createCell(20).setCellValue("开单时间");
        row.createCell(21).setCellValue("代理记账是否结束");
        row.createCell(22).setCellValue("21年开过单");
        row.createCell(23).setCellValue("ERP编码");
        List<OutProxyOrder> proxyList = getProxyList();
        Date date = DateUtils.stringToDate("2022-07-25 23:59:59", DATE_TIME_PATTERN);
        for (int i = 0; i < proxyList.size(); i++) {
            Row rowBody = sheet1.createRow(i + 1);
            rowBody.createCell(0).setCellValue(proxyList.get(i).getOrderNo());
            rowBody.createCell(1).setCellValue(proxyList.get(i).getOrderTypeName());
            rowBody.createCell(2).setCellValue(proxyList.get(i).getOrderStatus());
            rowBody.createCell(3).setCellValue(proxyList.get(i).getRefundStatusName());
            rowBody.createCell(4).setCellValue(proxyList.get(i).getCustomerName());
            rowBody.createCell(5).setCellValue(proxyList.get(i).getCustomerTypeName());
            rowBody.createCell(6).setCellValue("" + proxyList.get(i).getTotalPrice());
            rowBody.createCell(7).setCellValue("" + proxyList.get(i).getActualPrice());
            rowBody.createCell(8).setCellValue("" + proxyList.get(i).getPaidMoney());
            rowBody.createCell(9).setCellValue("" + proxyList.get(i).getOwePrice());
            rowBody.createCell(10).setCellValue("" + proxyList.get(i).getItemSum());
            rowBody.createCell(11).setCellValue(proxyList.get(i).getKpState());
            rowBody.createCell(12).setCellValue(proxyList.get(i).getSignStatus());
            rowBody.createCell(13).setCellValue(proxyList.get(i).getVoucherSn());
            rowBody.createCell(14).setCellValue(proxyList.get(i).getDistrictName());
            rowBody.createCell(15).setCellValue(proxyList.get(i).getDeptName());
            rowBody.createCell(16).setCellValue(proxyList.get(i).getBusinessEnterprise());
            rowBody.createCell(17).setCellValue("");
            rowBody.createCell(18).setCellValue(getAccountInfo(proxyList.get(i)));
            rowBody.createCell(19).setCellValue(proxyList.get(i).getCreateUser());
            rowBody.createCell(20).setCellValue(proxyList.get(i).getCreateTime());
            rowBody.createCell(21).setCellValue("");
            Date accountTimeEnd = proxyList.get(i).getAccountTimeEnd();
            if (null != accountTimeEnd && accountTimeEnd.after(date)) {
                rowBody.createCell(21).setCellValue("未结束");
            }

            rowBody.createCell(22).setCellValue("否");
            String contactNo = proxyList.get(i).getContactNo();
            rowBody.createCell(23).setCellValue(contactNo);
            if (contactNos.contains(contactNo)) {
                rowBody.createCell(22).setCellValue("是");
            }
        }
    }

    //把一个文件中的内容读取成一个String字符串
    public static String getJsonStr(File jsonFile) {
        String jsonStr = "";
        try {
            FileReader fileReader = new FileReader(jsonFile);
            Reader reader = new InputStreamReader(new FileInputStream(jsonFile), "utf-8");
            int ch = 0;
            StringBuffer sb = new StringBuffer();
            while ((ch = reader.read()) != -1) {
                sb.append((char) ch);
            }
            fileReader.close();
            reader.close();
            jsonStr = sb.toString();
            return jsonStr;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<OutOrderQuery> getCJD() {
        String json = "C:\\Users\\Administrator\\Desktop\\CJD.json";
        File jsonFile = new File(json);
        //通过上面那个方法获取json文件的内容
        String jsonData = getJsonStr(jsonFile);
        //转json对象
        JSONObject parse = (JSONObject) JSONObject.parse(jsonData);
        //获取主要数据
        JSONArray features = parse.getJSONArray("RECORDS");
        List<OutOrderQuery> list = new ArrayList<>();
        //挨个遍历
        for (Object feature : features) {
            JSONObject featureObject = (JSONObject) feature;
            String orderNo = featureObject.getString("order_no");
            Integer status = featureObject.getInteger("STATUS");
            Integer refundStatus = featureObject.getInteger("refund_status");
            String signetCompany = featureObject.getString("signet_company");
            String customerName = featureObject.getString("customer_name");
            Integer customerType = featureObject.getInteger("customer_type");
            String contactNo = featureObject.getString("contact_no");
            BigDecimal totalPrice = featureObject.getBigDecimal("total_price");
            BigDecimal actualPrice = featureObject.getBigDecimal("actual_price");
            BigDecimal paidMoney = featureObject.getBigDecimal("paidMoney");
            BigDecimal debt = featureObject.getBigDecimal("debt");
            String voucherSn = featureObject.getString("voucher_sn");
            String districtName = featureObject.getString("districtName");
            Integer kdWay = featureObject.getInteger("kdWay");
            Integer deptId = featureObject.getInteger("dept_id");
            Integer createBy = featureObject.getInteger("create_by");
            String createUser = featureObject.getString("create_user");
            String deptName = featureObject.getString("dept_name");
            String createTime = featureObject.getString("create_time");
            String pickupLocation = featureObject.getString("pickup_location");

//            System.out.println(coordinates);
            //通过创建对应的实体类去存储对应数据然后存库
            OutOrderQuery order = new OutOrderQuery();
            order.setOrderNo(orderNo);
            order.setStatus(status);
            order.setRefundStatus(refundStatus);
            order.setSignetCompany(signetCompany);
            order.setCustomerName(customerName);
            order.setCustomerType(customerType);
            order.setContactNo(contactNo);
            order.setTotalPrice(totalPrice);
            order.setActualPrice(actualPrice);
            order.setPaidMoney(paidMoney);
            order.setDebt(debt);
            order.setVoucherSn(voucherSn);
            order.setDistrictName(districtName);
            order.setKdWay(kdWay);
            order.setDeptId(deptId);
            order.setDeptName(deptName);
            order.setCreateBy(createBy);
            order.setCreateUser(createUser);
            order.setCreateTime(createTime);
            order.setPickupLocation(pickupLocation);
            list.add(order);
            System.out.println(order);
        }
        return list;
    }

    public List<OutCaOrder> getCAD() {
        String json = "C:\\Users\\Administrator\\Desktop\\CAD.json";
        File jsonFile = new File(json);
        //通过上面那个方法获取json文件的内容
        String jsonData = getJsonStr(jsonFile);
        //转json对象
        JSONObject parse = (JSONObject) JSONObject.parse(jsonData);
        //获取主要数据
        JSONArray features = parse.getJSONArray("RECORDS");
        List<OutCaOrder> caOrderList = new ArrayList<>();
        //挨个遍历
        for (Object feature : features) {
            JSONObject featureObject = (JSONObject) feature;
            String orderNo = featureObject.getString("order_no");
            Integer status = featureObject.getInteger("STATUS");
            Integer refundStatus = featureObject.getInteger("refund_status");
            String signetCompany = featureObject.getString("signet_company");
            String customerName = featureObject.getString("customer_name");
            Integer customerType = featureObject.getInteger("customer_type");
            String contactNo = featureObject.getString("contact_no");
            BigDecimal totalPrice = featureObject.getBigDecimal("total_price");
            BigDecimal actualPrice = featureObject.getBigDecimal("actual_price");
            BigDecimal paidMoney = featureObject.getBigDecimal("paidMoney");
            BigDecimal debt = featureObject.getBigDecimal("debt");
            String voucherSn = featureObject.getString("voucher_sn");
            String districtName = featureObject.getString("districtName");
            Integer kdWay = featureObject.getInteger("kdWay");
            Integer deptId = featureObject.getInteger("dept_id");
            Integer createBy = featureObject.getInteger("create_by");
            String createUser = featureObject.getString("create_user");
            String deptName = featureObject.getString("dept_name");
            String createTime = featureObject.getString("create_time");
            String auditPassTime = featureObject.getString("audit_pass_time");
            String pickupLocation = featureObject.getString("pickup_location");

//            System.out.println(coordinates);
            //通过创建对应的实体类去存储对应数据然后存库
            OutCaOrder order = new OutCaOrder();
            order.setOrderNo(orderNo);
            order.setStatus(status);
            order.setRefundStatus(refundStatus);
            order.setSignetCompany(signetCompany);
            order.setCustomerName(customerName);
            order.setCustomerType(customerType);
            order.setContactNo(contactNo);
            order.setTotalPrice(totalPrice);
            order.setActualPrice(actualPrice);
            order.setPaidMoney(paidMoney);
            order.setDebt(debt);
            order.setVoucherSn(voucherSn);
            order.setDistrictName(districtName);
            order.setKdWay(kdWay);
            order.setDeptId(deptId);
            order.setDeptName(deptName);
            order.setCreateBy(createBy);
            order.setCreateUser(createUser);
            order.setCreateTime(createTime);
            order.setPickupLocation(pickupLocation);
            order.setAuditPassTime(auditPassTime);
            caOrderList.add(order);
            System.out.println(order);
        }
        return caOrderList;
    }

    public List<OutProxyOrder> getProxyList() {
        String json = "C:\\Users\\Administrator\\Desktop\\Proxy.json";
        File jsonFile = new File(json);
        //通过上面那个方法获取json文件的内容
        String jsonData = getJsonStr(jsonFile);
        //转json对象
        JSONObject parse = (JSONObject) JSONObject.parse(jsonData);
        //获取主要数据
        JSONArray features = parse.getJSONArray("RECORDS");
        List<OutProxyOrder> proxyList = new ArrayList<>();
        //挨个遍历
        for (Object feature : features) {
            JSONObject featureObject = (JSONObject) feature;
            String orderNo = featureObject.getString("order_no");
            String orderType = featureObject.getString("order_type");
            Integer status = featureObject.getInteger("STATUS");
            String customerName = featureObject.getString("customer_name");
            Integer customerType = featureObject.getInteger("customer_type");
            String contactNo = featureObject.getString("contact_no");
            Integer itemSum = featureObject.getInteger("item_sum");
            BigDecimal totalPrice = featureObject.getBigDecimal("total_price");
            BigDecimal actualPrice = featureObject.getBigDecimal("actual_price");
            BigDecimal paidMoney = featureObject.getBigDecimal("paid_money");
            BigDecimal owePrice = featureObject.getBigDecimal("owe_price");
            Integer invoiceStatus = featureObject.getInteger("invoice_status");
            Integer deptId = featureObject.getInteger("dept_id");
            Integer createBy = featureObject.getInteger("create_by");
            String createUser = featureObject.getString("create_user");
            String deptName = featureObject.getString("dept_name");
            String createTime = featureObject.getString("create_time");
            Integer kpState = featureObject.getInteger("kp_state");
            String businessEnterprise = featureObject.getString("business_enterprise");
            Date accountTimeStart = featureObject.getDate("account_time_start");
            Date accountTimeEnd = featureObject.getDate("account_time_end");
            Date presentTime = featureObject.getDate("present_time");
            Integer signStatus = featureObject.getInteger("sign_status");
            Integer refundStatus = featureObject.getInteger("refund_status");
            String voucherSn = featureObject.getString("voucher_sn");

//            System.out.println(coordinates);
            //通过创建对应的实体类去存储对应数据然后存库
            OutProxyOrder order = new OutProxyOrder();
            order.setOrderNo(orderNo);
            order.setOrderType(orderType);
            order.setStatus(status);
            order.setCustomerName(customerName);
            order.setCustomerType(customerType);
            order.setContactNo(contactNo);
            order.setItemSum(itemSum);
            order.setTotalPrice(totalPrice);
            order.setActualPrice(actualPrice);
            order.setPaidMoney(paidMoney);
            order.setOwePrice(owePrice);
            order.setInvoiceStatus(invoiceStatus);
            order.setDeptId(deptId);
            order.setDeptName(deptName);
            order.setCreateBy(createBy);
            order.setCreateUser(createUser);
            order.setCreateTime(createTime);
            order.setKpState(kpState);
            order.setAccountTimeStart(accountTimeStart);
            order.setAccountTimeEnd(accountTimeEnd);
            order.setSignStatus(signStatus);
            order.setRefundStatus(refundStatus);
            order.setVoucherSn(voucherSn);
            order.setBusinessEnterprise(businessEnterprise);
            proxyList.add(order);
            System.out.println(order);
        }
        return proxyList;
    }

    private String getAccountInfo(OutProxyOrder outProxyOrder) {
        if (outProxyOrder.getAccountTimeStart() == null) {
            return "";
        }

        return   DateUtils.dateTimeToStr(outProxyOrder.getAccountTimeStart())+ "-" +  DateUtils.dateTimeToStr(outProxyOrder.getAccountTimeEnd());
    }


    @Test
    public void testduihang(){
        String json = "C:\\Users\\Administrator\\Desktop\\ac2.json";

        String collectJSON = "C:\\Users\\Administrator\\Desktop\\collect.txt";


        File jsonFile = new File(json);
        File jsonCollectFile = new File(collectJSON);
        //通过上面那个方法获取json文件的内容
        String jsonData = getJsonStr(jsonFile);
        String jsonCollectData = getJsonStr(jsonCollectFile);
        //转json对象

        JSONArray jsonArray = JSONObject.parseArray(jsonData);
        JSONArray jsonCollectArray = JSONObject.parseArray(jsonCollectData);
        Map<String,Order> map = new HashMap<>();
        for (Object o : jsonArray) {

            JSONObject actual = (JSONObject) o;
            String orderNo = actual.getString("order_sn");
            BigDecimal amount = actual.getBigDecimal("money");

            Order order = new Order();
            order.setAmount(amount);
            order.setOrderNo(orderNo);
            map.put(orderNo,order);
        }

        BigDecimal total = new BigDecimal(0);
        Integer count = 0;

        for (Object o : jsonCollectArray) {


            JSONObject featureObject = (JSONObject) o;
            String orderNo = featureObject.getString("orderNo");

            BigDecimal amount = featureObject.getBigDecimal("amount");
            total = amount.add(total);

            Order order = map.get(orderNo);
            System.out.println("订单号："+orderNo);
            if(null != order){
                System.out.println("比较开始：收款金额："+amount+"实际到账："+order.getAmount()+"金额是否相等："+ (amount.compareTo(order.getAmount()) == 0) );
            }else{
                System.out.println("没找到订单号");
            }
            count++;
        }

        System.out.println("总金额"+total+" count:"+count);


        BigDecimal acTotal = new BigDecimal(0);
        for (Order value : map.values()) {
            acTotal = acTotal.add(value.getAmount());
        }
        System.out.println("实际总金额："+acTotal);
    }

    class Order{
        private String orderNo;
        private BigDecimal amount;

        public String getOrderNo() {
            return orderNo;
        }

        public void setOrderNo(String orderNo) {
            this.orderNo = orderNo;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }





}
