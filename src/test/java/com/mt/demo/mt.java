package com.mt.demo;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import com.mt.demo.model.outBomOrder;
import com.mt.demo.utils.DateUtils;
import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.assertj.core.util.Preconditions;
import org.assertj.core.util.Strings;
import org.junit.Test;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class mt {

    public static  final String ADMIN = "1";
    static  ThreadLocal map = new ThreadLocal();
    public static void main(String[] args) {

//        char ch = ADMIN.charAt(0);
//        Character.isLetterOrDigit(ch);
//        StringBuffer sb = new StringBuffer();
//        List<String> list = new ArrayList<>();
//        list.add("mt");
//        list.add("hg");
//        System.out.println(Convert.toStr(list, ","));
//        Date d1 = DateUtil.parseDate("2022-03-04 00:00:00");
//        Date d2 = DateUtil.parseDate("2022-03-04 00:00:00");
//        Date d3 = DateUtil.parseDate("2022-03-05 00:00:00");
//        System.out.println(DateUtil.compare(d1, d2));
//        System.out.println(DateUtil.compare(d1, d3));
//        System.out.println(DateUtil.compare(d3, d1));

        Preconditions.checkArgument(false, "name is empty");

//
//        Integer i1 = 10;
//        Integer i2 = 10;
//        Integer i3 = 200;
//        Integer i4 = 200;
//        Integer i5 = new Integer(10);
//        System.out.println(i1 == i2);
//        System.out.println(i2 == i5);
//        System.out.println(i3 == i4);
//
//        mt w = new mt();
//        w.writeData2Excel();
//        System.out.println("完成");

        /*List<String> list = new ArrayList<>();
        list.add("CJD1");
        list.add("CJD2");
        list.add("CJD3");
        if(list.iterator().next().startsWith("CJD")){
            System.out.println("m");
        }*/

//        for (;;){
//            test();
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }





    }

    @Test
    public void test54(){
        int[][] matrix = new int[][]{{1,2,3},{4,5,6,},{7,8,9}};
        spiralOrder(matrix);

        StringBuilder sb = new StringBuilder();

    }


    @Test
    public void test55(){
        String num1 = "11";
        String num2 ="123";
        int length1= num1.length()-1;
        int length2= num2.length()-1;
        int add = 0;
        StringBuilder ans= new StringBuilder();
        while(length1 >= 0 || length2 >=0 || add != 0){
            int x = length1>= 0 ?  num1.charAt(length1)-'0' : 0;
            int y= length2>= 0? num2.charAt(length2)-'0' : 0;

            System.out.println("length1:"+length1+",length2:"+length2);
            System.out.println("x:"+x+",y:"+y);
            int result = x+y+add;
            ans.append(result %10);
            add = result / 10;
            length1--;
            length2--;
        }
        ans.reverse();
    }


    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        if(matrix.length ==0 || matrix[0].length == 0){
            return list;
        }

        int left = 0;
        int right = matrix[0].length-1;
        int top = 0;
        int bottom = matrix.length - 1;

        while(left <= right && top<=bottom){

            for(int column = left;column<right;column++){
                list.add(matrix[top][column]);
            }
            for(int column = top;column<bottom;column++){
                list.add(matrix[column][right]);
            }

            if(left<right && top<bottom){
                for(int column = right;column>left;column--){
                    list.add(matrix[bottom][column]);
                }
                for(int row = bottom;row>top;row--){
                    list.add(matrix[row][left]);
                }
            }

            left++;
            right--;
            top++;
            bottom--;
        }
        return list;
    }

    private static void test(){
        outBomOrder out = new outBomOrder();
        out.setId(ADMIN);
        out.setCode("1001");
        out.setName("mutong");
        out.setStatus("1");
       // admin=null;
    }

    /**
     * 准备数据
     *
     * @return
     */
    public List<Map<String, Object>> data() {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        map.put("name", "测试01");
        map.put("age", 25);
        map.put("addr", "保安");
        list.add(map);

        Map<String, Object> map1 = new HashMap<>();
        map1.put("name", "测试02");
        map1.put("age", 22);
        map1.put("addr", "保安");
        list.add(map1);

        Map<String, Object> map2 = new HashMap<>();
        map2.put("name", "测试03");
        map2.put("age", 23);
        map2.put("addr", "保安");
        list.add(map2);

        return list;
    }


    public void writeData2Excel() {
        String resultPath = "C:/Users/Administrator/Desktop/2010表格.xls";
        String[] titlePrice = {"159.2", "160", "240", "280", "320"};

        //String[] title={"           结算单\n   公司"}; //表头
        String[] title = new String[titlePrice.length + 2];
        System.arraycopy(titlePrice, 0, title, 1, titlePrice.length);
        title[0] = "           结算单\n   公司";
        title[title.length-1]="合计";


        //创建工作簿
        HSSFWorkbook workbook = new HSSFWorkbook();

        HSSFCellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setWrapText(true);  //设置自动换行

        HSSFCellStyle centerStyle = workbook.createCellStyle();
        centerStyle.setAlignment(HorizontalAlignment.CENTER);
        centerStyle.setVerticalAlignment(VerticalAlignment.CENTER);

        //创建sheet
        HSSFSheet sheet = workbook.createSheet("sheet");
        sheet.setDefaultColumnWidth(15);
        HSSFCell cell = null;
        //创建第一行
        HSSFRow row = sheet.createRow(0);
        row.setHeightInPoints(30);

        //合并标题单元格
        for (int i = 0; i < title.length * 2-2; i++) {
            if ((i & 1) == 0 && i > 0) {
                CellRangeAddress region = new CellRangeAddress(0, 0, i - 1, i);
                sheet.addMergedRegion(region);
            }
        }

        //合并合计单元格
        CellRangeAddress totalRegion = new CellRangeAddress(0,1,title.length*2-3,title.length*2-3);
        sheet.addMergedRegion(totalRegion);

        //插入第一行数据的表头
        for (int i = 0; i < title.length * 2 - 1; i++) {
            cell = row.createCell(i);
            //第一列处理
            if (i == 0) {
                cell.setCellStyle(cellStyle);
                cell.setCellValue(title[i]);
            }
            //其余列处理
            if ((i & 1) == 1) {
                cell.setCellStyle(centerStyle);
                //设置值
                cell.setCellValue(title[(i) / 2+1]);
            }
        }


        //插入第二行表头
        HSSFRow row2 = sheet.createRow(1);
        for (int i = 0; i < title.length * 2 - 3; i++) {
            cell = row2.createCell(i);
            cell.setCellStyle(cellStyle);
            //奇数列放数量，偶数列放金额
            if ((i & 1) == 0) {
                //跳过第0列
                if (i > 0) {
                    cell.setCellValue(new HSSFRichTextString("金额"));
                }
                continue;
            }
            cell.setCellValue(new HSSFRichTextString("数量"));

        }
        List<Map<String, Object>> data = data();
        for (int i = 1; i <= data.size(); i++) {
            HSSFRow row3 = sheet.createRow(i + 1);
            HSSFCell cell0 = row3.createCell(0);
            cell0.setCellValue(data.get(i - 1).get("name").toString());
            cell0 = row3.createCell(1);
            cell0.setCellValue(data.get(i - 1).get("age").toString());
            cell0 = row3.createCell(2);
            cell0.setCellValue(data.get(i - 1).get("addr").toString());
        }
        HSSFPatriarch patriarch = sheet.createDrawingPatriarch();

        HSSFClientAnchor anchor = new HSSFClientAnchor();
        anchor.setAnchor((short) 0, 0, 0, 0, (short) 1, 1, 0, 0);
        HSSFSimpleShape line1 = patriarch.createSimpleShape(anchor);
        line1.setShapeType(HSSFSimpleShape.OBJECT_TYPE_LINE);
        line1.setLineStyle(HSSFShape.LINESTYLE_SOLID);
        //在NPOI中线的宽度12700表示1pt
        line1.setLineWidth(3350);

        try {
            FileOutputStream fileOutputStream = new FileOutputStream(resultPath);
            workbook.write(fileOutputStream);
            workbook.getCreationHelper().createFormulaEvaluator().evaluateFormulaCell(cell);
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
