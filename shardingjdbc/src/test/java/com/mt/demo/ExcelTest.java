package com.mt.demo;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.mt.demo.model.ProxyAmountOrder;
import com.mt.demo.utils.DateUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Test;

import java.io.*;
import java.math.BigDecimal;
import java.net.UnknownHostException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @Description TODO
 */
public class ExcelTest {

    @Test
    public void getIp() throws UnknownHostException {
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);

        Set<Integer> parent = new HashSet<>();
        parent.add(3);
        parent.add(4);
        parent.add(5);


        System.out.println(getOldRemove(parent,set));
        System.out.println(getNewAdd(parent,set));
    }

    private Set<Integer> getOldRemove(Set<Integer>  oldSet,Set<Integer> newSet){
        Set<Integer> result = new HashSet<>();
        result.addAll(oldSet);
        result.addAll(newSet);
        result.removeAll(newSet);
        return result;
    }

    @Test
    public void listAddSet(){
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);

        Set<Integer> set = new HashSet<>();
        set.add(3);
        set.add(4);

        set.addAll(list);

        for (Integer integer : set) {
            System.out.println(integer+"");
        }
    }

    private Set<Integer> getNewAdd(Set<Integer>  oldSet,Set<Integer> newSet){
        Set<Integer> result = new HashSet<>();
        result.addAll(oldSet);
        result.addAll(newSet);
        result.removeAll(oldSet);
        return result;
    }

    public String getTelnum(String sParam) {

        if (sParam.length() <= 0)
            return "";
        Pattern pattern = Pattern.compile("[1][3-9][0-9]{9}$*");
        Matcher matcher = pattern.matcher(sParam);
        StringBuffer bf = new StringBuffer();
        while (matcher.find()) {
            bf.append(matcher.group()).append(",");
        }
        int len = bf.length();
        if (len > 0) {
            bf.deleteCharAt(len - 1);
        }
        return bf.toString();
    }

    @Test
    public void ss() {
        String str = "mt18787455357ss";

        // String phoneNumber = getTelnum(str);

        System.out.println(DateUtil.beginOfDay(new DateTime()));
        System.out.println(DateUtil.endOfDay(new DateTime()));
        System.out.println(DateUtil.offsetDay(new DateTime(), -1));

        System.out.println(DateUtils.format(new DateTime(), "yyyyMMdd"));
    }

    @Test
    public void test() throws IOException {

        //加载制定文件，创建一个Excel对象(工作簿)
        XSSFWorkbook excel = new XSSFWorkbook(new FileInputStream(new File("C:\\Users\\Administrator\\Desktop\\截至到6" +
                ".30未开启服务订单统计2022.08.02.xlsx")));
       /* //读取Excel文件中第一个Sheet标签页
        XSSFSheet sheet = excel.getSheetAt(0);
        //便利Sheet标签页，获得每一行数据
        int lastRowNum = sheet.getLastRowNum();
        for(int i=0;i<=lastRowNum;i++) {
            XSSFRow row = sheet.getRow(i);
            if(null == row){
               continue;
            }
            //获取当前行最后一个单元格索引
            short lastCellNum = row.getLastCellNum();
            for (int j=0;j<lastCellNum;j++) {
                //根据单元格索引获取行
                XSSFCell cell = row.getCell(j);
                System.out.println(j+" : "+cell);
            }

        }
        excel.close();*/

        String url = "C:\\Users\\Administrator\\Desktop\\截至到6" +
                ".30未开启服务订单统计2022.08.02.xlsx";
        String name = "30未开启服务订单统计2022.08.02.xlsx";

        readXlsx(url);
    }

    public void readXlsx(String path) throws IOException {
        List<ProxyAmountOrder> proxyOrder = getProxyOrder();
        Map<String, ProxyAmountOrder> collect = proxyOrder.stream().collect(Collectors.toMap(i -> i.getOrderNo(), i -> i));
        InputStream is = new FileInputStream(path);
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook(is);
        List<String> orderNOs = new ArrayList<>();
        // Read the Sheet
        for (int numSheet = 0; numSheet < xssfWorkbook.getNumberOfSheets(); numSheet++) {
            XSSFSheet xssfSheet = xssfWorkbook.getSheetAt(numSheet);
            if (xssfSheet == null) {
                continue;
            }
            // Read the Row
            for (int rowNum = 1; rowNum <= xssfSheet.getLastRowNum(); rowNum++) {
                XSSFRow xssfRow = xssfSheet.getRow(rowNum);
                if (xssfRow != null) {

                    XSSFCell no = xssfRow.getCell(13);
                    XSSFCell total = xssfRow.getCell(18);
                    XSSFCell actual = xssfRow.getCell(19);
                    if (null != no && !no.toString().equals("")) {
                        //System.out.println("订单号："+no);
                        String[] split = no.toString().split("\\|");
                        String TotalAmount = "";
                        String actualAmount = "";
                        for (String s : split) {
                            System.out.println("订单号：" + s);
                            orderNOs.add(s);
                            ProxyAmountOrder outCaOrder = collect.get(s);
                            if (null != outCaOrder) {
                                TotalAmount += outCaOrder.getTotalPrice() + "|";
                                actualAmount += outCaOrder.getActualPrice() + "|";
                            }

                        }
                        total.setCellValue(TotalAmount.length() > 0 ? TotalAmount.substring(0, TotalAmount.length() - 1) :
                                TotalAmount);
                        actual.setCellValue(actualAmount.length() > 0 ?
                                actualAmount.substring(0, actualAmount.length() - 1) : actualAmount);

                    }

                }
            }
        }

        FileOutputStream fos = new FileOutputStream(path);
        xssfWorkbook.write(fos);

        System.out.println(orderNOs.toString());
    }

    public List<ProxyAmountOrder> getProxyOrder() {
        String json = "C:\\Users\\Administrator\\Desktop\\amount.json";
        File jsonFile = new File(json);
        //通过上面那个方法获取json文件的内容
        String jsonData = getJsonStr(jsonFile);
        //转json对象
        JSONObject parse = (JSONObject) JSONObject.parse(jsonData);
        //获取主要数据
        JSONArray features = parse.getJSONArray("RECORDS");
        List<ProxyAmountOrder> caOrderList = new ArrayList<>();
        //挨个遍历
        for (Object feature : features) {
            JSONObject featureObject = (JSONObject) feature;
            String orderNo = featureObject.getString("order_no");
            BigDecimal totalPrice = featureObject.getBigDecimal("total_price");
            BigDecimal actualPrice = featureObject.getBigDecimal("actual_price");

//            System.out.println(coordinates);
            //通过创建对应的实体类去存储对应数据然后存库
            ProxyAmountOrder order = new ProxyAmountOrder();
            order.setOrderNo(orderNo);
            order.setTotalPrice(totalPrice);
            order.setActualPrice(actualPrice);
            caOrderList.add(order);
            System.out.println(order);
        }
        return caOrderList;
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
}
