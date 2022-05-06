package com.mt.demo.pos;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.URLUtil;
import cn.hutool.json.JSONObject;
import com.alibaba.fastjson.JSON;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import sun.plugin2.message.helper.URLHelper;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class test {

    public static void main(String[] args) throws Exception {

//        JSONObject json = new JSONObject();
//        json.put("msgId", "001");   // 消息Id,原样返回
//        json.put("requestTimestamp", DateFormatUtils.format(new Date(), "yyyy-MM-dd HH:mm:ss"));    // 报文请求时间
//        System.out.println(json.toString());
//
////        String str = "{\"billDate\":\"2021-12-09 11:34:13\",\"billNo\":\"715ada08067245f28d9097012aa5a4eb\",\"instMid\":\"QRPAYDEFAULT\",\"mid\":\"898310148160568\",\"notifyUrl\":\"http://erptest.cysignet.com/api/o/payment-code/pay-after/notify\",\"requestTimestamp\":\"2021-12-09 11:34:13\",\"tid\":\"38557688\",\"totalAmount\":368.00}";
//       String str = json.toString();
//        String appId = "10037ca764636bbc01647d1ef4e10009";
//        String appKey = "389d830dcc0c46a58b0ea1962041e497";
//        String nonce = UUID.randomUUID().toString().replace("-", "");
//        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
//        System.out.println("one:"+getOpenBodySig(appId,appKey,str,timestamp,nonce));
//        System.out.println("two:"+getOpenBodySign2(appId,appKey,str,timestamp,nonce));
//
//        String body ="billPayment=%7B%22payTime%22%3A%222021-12-09+17%3A07%3A06%22%2C%22paySeqId%22%3A%2201046700178N%22%2C%22invoiceAmount%22%3A1%2C%22settleDate%22%3A%222021-12-09%22%2C%22buyerId%22%3A%22o8wNP0ShyWPC3AROvxc-q0ESinLA%22%2C%22receiptAmount%22%3A1%2C%22totalAmount%22%3A1%2C%22billBizType%22%3A%22bills%22%2C%22buyerPayAmount%22%3A1%2C%22targetOrderId%22%3A%224200001347202112098021867828%22%2C%22merOrderId%22%3A%22QCPD21120987703193710%22%2C%22status%22%3A%22TRADE_SUCCESS%22%2C%22targetSys%22%3A%22WXPay%22%7D&qrCodeId=10002112091193937169540264&kO=xlai&billDesc=%E5%85%A8%E6%B8%A0%E9%81%93&sign=4C83595BDD05270EF6BB1584AFAC52C5&merName=%E5%85%A8%E6%B8%A0%E9%81%93&mid=898310148160568&billDate=2021-12-09&qrCodeType=BILLPAY&tid=38557688&instMid=QRPAYDEFAULT&receiptAmount=1&totalAmount=1&createTime=2021-12-09+16%3A43%3A09&billStatus=PAID&signType=MD5&notifyId=1ff97fa3-d4de-4f8b-ab77-1f92c64d705f&billNo=QCPD2112098770319371&subInst=101300&seqId=01046700178N&billQRCode=https%3A%2F%2Fqr-test3.chinaums.com%2Fbills%2FqrCode.do%3Fid%3D10002112091193937169540264";
        //parse(body);



    }

    public static String getOpenBodySig(String appId, String appKey, String body,String timestamp,String nonce) throws Exception {
           // eg:20190227113148
         // eg:be46cd581c9f46ecbd71b9858311ea12
        byte[] data = body.getBytes("UTF-8");
        System.out.println("data:\n" + body);
        InputStream is = new ByteArrayInputStream(data);
        String bodyDigest = testSHA256(is); // eg:d60bc3aedeb853e2a11c0c096baaf19954dd9b752e48dea8e919e5fb29a42a8d
        System.out.println("bodyDigest:\n" + bodyDigest);
        String str1_C = appId + timestamp + nonce + bodyDigest; // eg:f0ec96ad2c3848b5b810e7aadf369e2f + 20190227113148 + be46cd581c9f46ecbd71b9858311ea12 + d60bc3aedeb853e2a11c0c096baaf19954dd9b752e48dea8e919e5fb29a42a8d

        System.out.println("str1_C:" + str1_C);

//        System.out.println("appKey_D:\n" + appKey);

        byte[] localSignature = hmacSHA256(str1_C.getBytes(), appKey.getBytes());

        String localSignatureStr = Base64.encodeBase64String(localSignature);   // Signature
        System.out.println("Authorization:\n" + "OPEN-BODY-SIG AppId=" + "\"" + appId + "\"" + ", Timestamp=" + "\"" + timestamp + "\"" + ", Nonce=" + "\"" + nonce + "\"" + ", Signature=" + "\"" + localSignatureStr + "\"\n");
        return ("OPEN-BODY-SIG AppId=" + "\"" + appId + "\"" + ", Timestamp=" + "\"" + timestamp + "\"" + ", Nonce=" + "\"" + nonce + "\"" + ", Signature=" + "\"" + localSignatureStr + "\"");
    }


    public static String getOpenBodySign2(String appId, String appKey,String body,String timestamp,String nonce) {
        StringBuilder openBodySign = null;
        try {
            //String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());   // eg:20190227113148
           // String nonce = UUID.randomUUID().toString().replace("-", ""); // eg:be46cd581c9f46ecbd71b9858311ea12
            byte[] data = body.getBytes("UTF-8");
            InputStream is = new ByteArrayInputStream(data);
            String bodyDigest = DigestUtils.sha256Hex(is); // eg:d60bc3aedeb853e2a11c0c096baaf19954dd9b752e48dea8e919e5fb29a42a8d
            StringBuilder str1_C = new StringBuilder();
            str1_C.append(appId).append(timestamp).append(nonce).append(bodyDigest);
            // eg:f0ec96ad2c3848b5b810e7aadf369e2f + 20190227113148 + be46cd581c9f46ecbd71b9858311ea12 + d60bc3aedeb853e2a11c0c096baaf19954dd9b752e48dea8e919e5fb29a42a8d

            byte[] localSignature = hmacSHA256(str1_C.toString().getBytes(), appKey.getBytes());
            String localSignatureStr = Base64.encodeBase64String(localSignature);   // Signature
            openBodySign = new StringBuilder();
            openBodySign.append("OPEN-BODY-SIG AppId=\"");
            openBodySign.append(appId);
            openBodySign.append("\", Timestamp=\"");
            openBodySign.append(timestamp);
            openBodySign.append("\", Nonce=\"");
            openBodySign.append(nonce);
            openBodySign.append("\", Signature=\"");
            openBodySign.append(localSignatureStr);
            openBodySign.append("\"");
            System.out.println("pamentCode->Authorization:{}"+ openBodySign.toString());
        } catch (IOException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (InvalidKeyException e) {
            e.printStackTrace();
        }
        return openBodySign.toString();
    }

    /**
     *
     *
     * @param data
     * @param key
     * @return
     * @throws NoSuchAlgorithmException
     * @throws InvalidKeyException
     */
    public static byte[] hmacSHA256(byte[] data, byte[] key) throws NoSuchAlgorithmException, InvalidKeyException {
        String algorithm = "HmacSHA256";
        Mac mac = Mac.getInstance(algorithm);
        mac.init(new SecretKeySpec(key, algorithm));
        return mac.doFinal(data);
    }

    /**
     * 进行加密
     *
     * @param is
     * @return 加密后的结果
     */
    private static String testSHA256(InputStream is) {
        try {
//            System.out.println(is.hashCode());
            return DigestUtils.sha256Hex(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private static  void parse(String body){
        System.out.println(URLUtil.decode(body));

        Map<String, Object> param = parseParams(URLUtil.decode(body));
    }

    public static Map<String,Object> parseParams(String Params){
        if (StringUtils.isEmpty(Params)) {
            throw new IllegalArgumentException("Params must not be null");
        }

        String[] params = Params.split("&");

        Map<String,Object> map = new HashMap<>();

        for (String param : params) {
            String[] keyValue = param.split("=");

            map.put(keyValue[0], keyValue[1]);
        }

        return map;
    }
}
