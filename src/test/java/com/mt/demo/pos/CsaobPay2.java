package com.mt.demo.pos;

import cn.hutool.json.JSONObject;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.util.Date;

/**
 * @program: openPlatform
 * @description: 第一种认证方式，获取token方式支付
 * @author: Mr.YS
 * @CreatDate: 2019/10/28/028 17:13
 */
public class CsaobPay2 {

    static String appId = "10037ca764636bbc01647d1ef4e10009";
    static String appKey = "389d830dcc0c46a58b0ea1962041e497";
    static String authorization;

    public static void main(String[] args) throws Exception {
        payV2();
    }

    /**
     * 进行pos通支付操作,整理参数
     * 接口地址:
     * 测试环境：http://58.247.0.18:29015/v1/netpay/bills/get-qrcode
     * 生产环境：https://api-mop.chinaums.com/v1/netpay/bills/get-qrcode
     */
    public static void payV2() throws Exception {
        /**
         * {"msgId":"001","requestTimestamp":"2019-10-22 11:23:48","srcReserve":"请求系统预留字段","mid":"898340149000035","tid":"38557688","instMid":"QRPAYDEFAULT","billNo":"1017201910221123480739037062","billDate":"2019-10-22","billDesc":"账单描述","totalAmount":1.03,"expireTime":"2019-10-22 12:23:48","notifyUrl":"http://www.baidu.com","returnUrl":"https://www.sina.com.cn/","walletOption":"SINGLE"}
         */
        /* post参数,格式:JSON */
        JSONObject json = new JSONObject();
        json.put("msgId", "001");   // 消息Id,原样返回
        json.put("requestTimestamp", DateFormatUtils.format(new Date(), "yyyy-MM-dd HH:mm:ss"));    // 报文请求时间
        json.put("srcReserve", "请求系统预留字段"); // 请求系统预留字段
        json.put("mid", "898340149000035"); // 商户号
        json.put("tid", "38557688");    // 终端号
        json.put("instMid", "QRPAYDEFAULT"); // 业务类型
        json.put("billNo", Util.getBillNo("1017")); // 商户订单号
        json.put("billDate", DateFormatUtils.format(new Date(), "yyyy-MM-dd")); // 账单日期
        json.put("billDesc", "账单描述");  // 账单描述
        json.put("totalAmount", 1);      // 支付总金额

        /* 分账部分 */
//        json.put("divisionFlag", true); // 分账标记
//        json.put("platformAmount", 10); // 平台商户分账金额

        /* subOrders,子订单信息 */
        /*ArrayList<JSON> subOrders = new ArrayList<>();
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("mid", "子商户号");
        jsonObject.put("totalAmount", 10);
        subOrders.add(jsonObject);*/
        // json.put("subOrders", subOrders);

//        json.put("memberId", "1111111");     // 会员号,支付通知里原样返回
//        json.put("counterNo", "1111111");     // 桌号,柜台号,房间号,支付通知里原样返回

        json.put("expireTime", DateFormatUtils.format(new Date().getTime() + 60 * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));  // 订单过期时间,这里设置为一小时后
        json.put("notifyUrl", "http://www.baidu.com");  // 支付结果通知地址,修改为商户自己的地址
        json.put("returnUrl", "https://www.sina.com.cn/");  // 网页跳转地址,修改为商户自己的地址
//        json.put("qrCodeId", "111111");   // 二维码id,针对需要自行生成二维码的情况
//        json.put("systemId", "111111");   // 系统id
//        json.put("secureTransaction", false);   // 担保交易标识
        json.put("walletOption", "SINGLE");   // 单钱包和多钱包,多钱包为:MULTIPLE

        /* 实名认证 */
        /*json.put("name", "实名认证姓名"); // 实名认证姓名
        json.put("mobile", "1345678910");   // 实名认证手机号
        json.put("certType", "IDENTITY_CARD");  // 实名认证
        json.put("certNo", "12434134213124");   // 实名认证证件号
        json.put("fixBuyer", "T");  // 是否需要实名认证*/

//        json.put("limitCreditCard", "false");   // 是否需要限制信用卡支付

        // 准备商品信息
        /*List<Goods> goodsList = new ArrayList<Goods>();
        goodsList.add(new Goods("0001", "充值0.01元", 1L, 100L, "Auto", "充值0.01元"));
        goodsList.add(new Goods("0002", "Goods Name", 2L, 200L, "Auto", "goods body"));

        json.put("goodsList", goodsList);*/
        System.out.println("请求报文:\n" + json);

        String url = "http://58.247.0.18:29015/v1/netpay/bills/get-qrcode";
        String send = send(url, json.toString());
        System.out.println("返回结果:\n" + send);
    }

    /**
     * 进行pos通支付操作,整理参数
     * 接口地址:
     * 测试环境：http://58.247.0.18:29015/v1/netpay/bills/get-qrcode
     * 生产环境：https://api-mop.chinaums.com/v1/netpay/bills/get-qrcode
     */
    public static String send(String url, String entity) throws Exception {
        authorization = "OPEN-ACCESS-TOKEN AccessToken=2e10a2c499204b568a2e06e0ccd27b9c";
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(url);
        httpPost.addHeader("Authorization", authorization);
        StringEntity se = new StringEntity(entity, "UTF-8");
        se.setContentType("application/json");
        httpPost.setEntity(se);
        CloseableHttpResponse response = httpClient.execute(httpPost);
        HttpEntity entity1 = response.getEntity();
        String resStr = null;
        if (entity1 != null) {
            resStr = EntityUtils.toString(entity1, "UTF-8");
        }
        httpClient.close();
        response.close();
        return resStr;
    }
}
