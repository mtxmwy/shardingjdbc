package com.mt.demo.leetcode;

import cn.hutool.core.bean.BeanException;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mt.demo.model.outBomOrder;
import org.apache.poi.ss.formula.functions.T;
import org.junit.Test;
import org.springframework.beans.FatalBeanException;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

import static org.springframework.beans.BeanUtils.getPropertyDescriptors;

public class leetcode96 {

    @Test
   public void test(){

//        System.out.println(numTrees(1));
//
//        String arr = "[[446575,\"101010042e0001\",\"极致有标42青古无芯\",\"1.4.1\",\"C\"]]";
////        JSONArray json = new JSONArray(arr);
////        for (Object o : json) {
////            System.out.println((List<String>)o);
////        }
//        outBomOrder outBomOrder = new outBomOrder();
//        JSONArray jsonRow = new JSONArray(arr);
//        for (Object row : jsonRow) {
//            copyProperties((List<String>)row,outBomOrder);
//        }
//
//        getFieldValueInvoke(outBomOrder);

        Set<String> result = new HashSet<>();
        result.add("a");
        result.add("b");
        System.out.println(CollectionUtil.join(result,","));


    }


    public static String getFieldValueByName(Object obj) {
        StringBuffer valueStr = new StringBuffer();
        Field fields[] = obj.getClass().getDeclaredFields();
        Method[] declaredMethods = obj.getClass().getDeclaredMethods();

        String[] beanName = new String[fields.length];
        Object[] beanValue = new Object[fields.length];
        Object[] beanSourceType = new Object[fields.length];

        try {
            Field.setAccessible(fields, true);
            for (int i = 0; i < beanName.length; i++) {
                beanName[i] = fields[i].getName();
                beanValue[i] = fields[i].get(obj);
                beanSourceType[i] = fields[i].getType().getName();

                if ("java.lang.Integer".equals(beanSourceType[i]) || "java.lang.Long".equals(beanSourceType[i])
                        || "java.lang.BigInteger".equals(beanSourceType[i]) || "java.lang.Float".equals(beanSourceType[i])
                        || "java.lang.Double".equals(beanSourceType[i]) || "java.lang.BigDecimal".equals(beanSourceType[i])) {
                    valueStr.append(beanValue[i]);
                }else{
                    valueStr.append("'");
                    valueStr.append(beanName[i]);
                    valueStr.append("'");
                }
                valueStr.append(",");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        String sqlValueStr = valueStr.toString();
        if (sqlValueStr.length() > 0) {
            sqlValueStr = sqlValueStr.substring(0, sqlValueStr.lastIndexOf(","));
        }
        return sqlValueStr;
    }

    public static String getFieldValueInvoke(Object obj) {

        Field fields[] = obj.getClass().getDeclaredFields();


        return "";
    }

    public static void copyProperties(List<String> source, Object target) {
        Assert.notNull(source, "Source must not be null");
        Assert.notNull(target, "Target must not be null");

        Class<?> actualEditable = target.getClass();
        PropertyDescriptor[] targetPds = getPropertyDescriptors(actualEditable);

        if (source.size() + 1 != targetPds.length) {
            throw new BeanException("长度不匹配");
        }

        Map<String,String> map = new HashMap<>();
        Field fields[] = target.getClass().getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            map.put("set"+ StrUtil.upperFirst(fields[i].getName()),String.valueOf(source.get(i)) );
        }


        for (int i = 0; i < targetPds.length; i++) {
            if (targetPds[i].getWriteMethod() != null) {
                try {
                    Method writeMethod = targetPds[i].getWriteMethod();
                    if (!Modifier.isPublic(writeMethod.getDeclaringClass().getModifiers())) {
                        writeMethod.setAccessible(true);
                    }
                    String value = map.get(writeMethod.getName());
                    if(StrUtil.isNotBlank(value)){
                        writeMethod.invoke(target, value);
                    }

                } catch (Throwable ex) {
                    throw new FatalBeanException("Could not copy properties from source to target", ex);
                }

            }
        }

    }


    public int numTrees(int n) {
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;

        for(int i = 2; i < n + 1; i++)
            for(int j = 1; j < i + 1; j++)
                dp[i] += dp[j-1] * dp[i-j];

        return dp[n];
    }


    public void convert(Class<T> tClass){


    }




}
