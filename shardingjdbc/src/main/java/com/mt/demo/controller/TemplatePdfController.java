package com.mt.demo.controller;

import cn.hutool.core.io.resource.ClassPathResource;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @Description TODO
 */
@RestController
@RequestMapping("report")
public class TemplatePdfController {

    @GetMapping(path = "template")
    public void template(HttpServletResponse response) throws Exception {
        ByteArrayOutputStream ba = getYearData();

        String fileNamePrefix = UUID.randomUUID().toString();
        String fileName = fileNamePrefix + ".pdf";

        response.setContentType("application/pdf;charset=UTF-8");
        response.setHeader("Content-Disposition", "filename=" + new String((fileName).getBytes(), "iso8859-1"));

        OutputStream out = response.getOutputStream();
        out.write(ba.toByteArray());

        out.flush();
        out.close();
    }

    private ByteArrayOutputStream getYearData() {
        ClassPathResource classPathResource = new ClassPathResource("template/tem.pdf");
        PdfReader reader;
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            reader = new PdfReader(classPathResource.getStream());
            bos = new ByteArrayOutputStream();
            PdfStamper stamper = new PdfStamper(reader, bos);
            AcroFields form = stamper.getAcroFields();
            /* 使用中文字体 */
            BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
            ArrayList<BaseFont> fontList = new ArrayList<BaseFont>();
            fontList.add(bf);
            form.setSubstitutionFonts(fontList);

            Map<String, String> map = new HashMap<>();
            map.put("qiYeMingCheng", "深圳市安印科技有限公司");
            map.put("address", "深圳市南山区粤海街道");
            map.put("legal", "张三");
            map.put("year", "2022");
            map.put("month", "04");
            map.put("day", "24");
            map.put("businessType", "城市排水");
            map.put("orderNo", "DBD20071708845");
            map.put("totalMoney", "1000");
            map.put("payMoney", "500");
            map.put("debt", "500");
            map.put("penalSum", "0");
            map.put("qiyemingcheng", "深圳市安印科技有限公司");
            map.put("contactName", "张三");
            map.put("contractDateA", "2022-04-24");
            map.put("contractDateB", "2022-04-24");

            this.fillPdfCellForm(map, form);

            // true代表生成的PDF文件不可编辑
            stamper.setFormFlattening(true);
            stamper.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        return bos;
    }

    private void fillPdfCellForm(Map<String, String> map, AcroFields form) throws IOException, DocumentException {
        for (Map.Entry entry : map.entrySet()) {
            String key = (String) entry.getKey();
            String value = (String) entry.getValue();
            form.setField(key, value);

        }
    }
}
