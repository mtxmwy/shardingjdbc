package com.mt.demo.pos;

import cn.hutool.core.util.URLUtil;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.web.util.UrlUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.*;

/**
 * @program: openPlatform
 * @description: 接收并处理支付结果通知的demo
 * @author: Mr.YS
 * @CreatDate: 2019/12/25/025 16:42
 */
public class NotifyDemo {
    /**
     * md5秘钥
     */
    static final String md5key = "impARTxrQcfwmRijpDNCw6hPxaWCddKEpYxjaKXDhCaTCXJ6";

    public static void main(String[] args) {
        String request = "billPayment=%7B%22payTime%22%3A%222021-12-09+17%3A07%3A06%22%2C%22paySeqId%22%3A%2201046700178N%22%2C%22invoiceAmount%22%3A1%2C%22settleDate%22%3A%222021-12-09%22%2C%22buyerId%22%3A%22o8wNP0ShyWPC3AROvxc-q0ESinLA%22%2C%22receiptAmount%22%3A1%2C%22totalAmount%22%3A1%2C%22billBizType%22%3A%22bills%22%2C%22buyerPayAmount%22%3A1%2C%22targetOrderId%22%3A%224200001347202112098021867828%22%2C%22merOrderId%22%3A%22QCPD21120987703193710%22%2C%22status%22%3A%22TRADE_SUCCESS%22%2C%22targetSys%22%3A%22WXPay%22%7D&qrCodeId=10002112091193937169540264&kO=xlai&billDesc=%E5%85%A8%E6%B8%A0%E9%81%93&sign=4C83595BDD05270EF6BB1584AFAC52C5&merName=%E5%85%A8%E6%B8%A0%E9%81%93&mid=898310148160568&billDate=2021-12-09&qrCodeType=BILLPAY&tid=38557688&instMid=QRPAYDEFAULT&receiptAmount=1&totalAmount=1&createTime=2021-12-09+16%3A43%3A09&billStatus=PAID&signType=MD5&notifyId=1ff97fa3-d4de-4f8b-ab77-1f92c64d705f&billNo=QCPD2112098770319371&subInst=101300&seqId=01046700178N&billQRCode=https%3A%2F%2Fqr-test3.chinaums.com%2Fbills%2FqrCode.do%3Fid%3D10002112091193937169540264";
        Map<String, String> params = parseParams(URLUtil.decode(request));

        System.out.println("params:" + params);
        String sign = params.get("sign");
        System.out.println(sign);

        /*验签*/
        //对通知内容生成sign
        String strSign = makeSign(md5key, params);
        System.out.println("strSign="+strSign);
        //判断签名是否相等
        if (sign.equals(strSign)) {
            // 收到通知后记得返回SUCCESS
            System.out.println("验签通过");

        } else {
            System.out.println("验签未通过");
        }
    }

    public static Map<String, String> parseParams(String Params) {
        if (StringUtils.isEmpty(Params)) {
            throw new IllegalArgumentException("Params must not be null");
        }

        String[] params = Params.split("&");

        Map<String, String> map = new HashMap<>();

        for (String param : params) {
            String[] keyValue = param.split("=");

            map.put(keyValue[0], keyValue[1]);
        }

        return map;
    }

    public static String makeSign(String md5Key, Map<String, String> params) {

        String preStr = buildSignString(params); // 把数组所有元素，按照“参数=参数值”的模式用“&”字符拼接成字符串
        String text = preStr + md5Key;
        System.out.println("待签名字符串：" + text);
        return DigestUtils.md5Hex(getContentBytes(text)).toUpperCase();
    }

    // 构建签名字符串
    public static String buildSignString(Map<String, String> params) {

        // params.put("Zm","test_test");

        if (params == null || params.size() == 0) {
            return "";
        }

        List<String> keys = new ArrayList<>(params.size());

        for (String key : params.keySet()) {
            if ("sign".equals(key))
                continue;
            if (StringUtils.isEmpty(params.get(key)))
                continue;
            keys.add(key);
        }
        //System.out.println(listToString(keys));

        Collections.sort(keys);

        StringBuilder buf = new StringBuilder();

        for (int i = 0; i < keys.size(); i++) {
            String key = keys.get(i);
            String value = params.get(key);

            if (i == keys.size() - 1) {// 拼接时，不包括最后一个&字符
                buf.append(key + "=" + value);
            } else {
                buf.append(key + "=" + value + "&");
            }
        }

        return buf.toString();
    }

    // 根据编码类型获得签名内容byte[]
    public static byte[] getContentBytes(String content) {
        try {
            return content.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("签名过程中出现错误");
        }
    }

    /**
     * 支付通知模块，用于：在支付成功后 接受银商平台发送的支付结果通知
     */
//    @RequestMapping(value = "/notify.do", method = RequestMethod.POST)
    public String getNotify(HttpServletRequest request, HttpServletResponse response) throws Exception {

        /*接收参数*/
        Map<String, String> params = getRequestParams(request);

        System.out.println("params:" + params);
        String sign = params.get("sign");
        System.out.println(sign);

        /*验签*/
        //对通知内容生成sign
        String strSign = makeSign(md5key, params);
        //System.out.println("strSign="+strSign);
        //判断签名是否相等
        if (sign.equals(strSign)) {
            // 收到通知后记得返回SUCCESS
            System.out.println("验签通过");
            PrintWriter writer = response.getWriter();
            writer.print("SUCCESS");
            writer.flush();
        } else {
            System.out.println("验签未通过");
        }


        //更新商户系统的订单


        //跳转支付完成页面
        return "/WEB-INF/views/jsp/payResult.jsp";
    }

    // 获取HttpServletRequest里面的参数
    public static Map<String, String> getRequestParams(HttpServletRequest request) {
        Map<String, String[]> params = request.getParameterMap();
        Map<String, String> params2 = new HashMap<>();
        for (String key : params.keySet()) {
            String[] values = params.get(key);
            if (values.length > 0) {
                params2.put(key, request.getParameter(key));
            }
        }
        return params2;
    }
}
