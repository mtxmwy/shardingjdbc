package com.mt.demo;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import org.activiti.engine.impl.json.JsonObjectConverter;
import org.junit.Test;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.*;

public class erpSign {

    public static final String SYMBOLS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final Random RANDOM = new SecureRandom();
    public static final String FIELD_SIGN = "sign";
    public static final String POS_SECRET = "pos";

    @Test
    public void test() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("sign_type", "MD5");
        body.put("timestamp", System.currentTimeMillis());
        body.put("nonce_str", generateNonceStr());
        body.put("token", "ab803852-0436-42a2-8963-76c3f7d7e3bd");
        body.put("orderNo", "CJD21080963389");
        body.put("sign", generateSignature(body, POS_SECRET, SignType.MD5));
        System.out.println(new JSONObject(body).toString());
    }

    @Test
    public void test2() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("sign_type", "MD5");
        body.put("timestamp", System.currentTimeMillis());
        body.put("nonce_str", generateNonceStr());
        body.put("token", "3275861e-e700-417f-8e55-b53586ca3cc3");
        body.put("orderNo", "CJD21040227218");
        body.put("sign", generateSignature(body, POS_SECRET, SignType.MD5));
        System.out.println(new JSONObject(body).toString());
    }

    public enum SignType {
        MD5, HMACSHA256
    }

    private static String generateNonceStr() {
        char[] nonceChars = new char[32];
        for (int index = 0; index < nonceChars.length; ++index) {
            nonceChars[index] = SYMBOLS.charAt(RANDOM.nextInt(SYMBOLS.length()));
        }
        return new String(nonceChars);
    }

    private String generateSignature(final Map<String, Object> data, String key, SignType signType)
            throws Exception {
        Set<String> keySet = data.keySet();
        String[] keyArray = keySet.toArray(new String[keySet.size()]);
        Arrays.sort(keyArray);
        StringBuilder sb = new StringBuilder();
        for (String k : keyArray) {
            if (k.equals(FIELD_SIGN)) {
                continue;
            }
            // 参数值为空，则不参与签名
            if (data.get(k).toString().trim().length() > 0) {
                sb.append(k).append("=").append(data.get(k).toString().trim()).append("&");
            }
        }
        sb.append("key=").append(key);
        if (SignType.MD5.equals(signType)) {
            return MD5(sb.toString()).toUpperCase();
        } else if (SignType.HMACSHA256.equals(signType)) {
            return HMACSHA256(sb.toString(), key);
        } else {
            throw new IllegalArgumentException(String.format("Invalid sign_type: %s", signType));
        }
    }

    /**
     * 生成 MD5
     *
     * @param data 待处理数据
     * @return MD5结果
     */
    public String MD5(String data) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] array = md.digest(data.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte item : array) {
            sb.append(Integer.toHexString((item & 0xFF) | 0x100).substring(1, 3));
        }
        return sb.toString().toUpperCase();
    }

    /**
     * 生成 HMACSHA256
     *
     * @param data 待处理数据
     * @param key  密钥
     * @return 加密结果
     * @throws Exception
     */
    private String HMACSHA256(String data, String key) throws Exception {
        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secret_key = new SecretKeySpec(key.getBytes("UTF-8"), "HmacSHA256");
        sha256_HMAC.init(secret_key);
        byte[] array = sha256_HMAC.doFinal(data.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte item : array) {
            sb.append(Integer.toHexString((item & 0xFF) | 0x100).substring(1, 3));
        }
        return sb.toString().toUpperCase();
    }


}
