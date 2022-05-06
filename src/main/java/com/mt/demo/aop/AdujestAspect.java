package com.mt.demo.aop;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mt.demo.mapper.UserInfo;
import com.mt.demo.model.codeProperty;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.impl.util.json.JSONObject;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.autoconfigure.codec.CodecProperties;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@Component
@Aspect
@Slf4j
public class AdujestAspect {


    // 一个环绕处理
    @Around("@annotation(SqlParam)")
    public Object interceptor(ProceedingJoinPoint joinPoint) throws Throwable {

        //1.获取到所有的参数值的数组
        Object[] args = joinPoint.getArgs();

        System.out.println("---------------参数列表开始-------------------------");
        for (int i =0 ,len=args.length;i < len ;i++){
            setProperty(args[i]);
        }

       return joinPoint.proceed();
    }

    /**
     * 76      * 为对象的操作属性赋值
     * 77      * @param obj
     * 78
     */
    private void setProperty(Object obj) {

        //TODO: 根据需要，将相关属上默认值
       if(obj instanceof UserInfo){
           ((UserInfo)obj).setCode("1004");
       }


    }


}
