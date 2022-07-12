package com.mt.demo.aop;

import com.mt.demo.tenant.TenantContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.apache.shardingsphere.infra.hint.HintManager;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

/**
 * @Description TODO
 */

@Aspect
@Slf4j
@Component
public class ShardingSelectAsoect {

   /* @Pointcut(value = "execution(* com.mt.demo.*.*(..))")
    public void pointcutOnService() {
    }*/

    @Around("@annotation(ShardingSelect)")
    public Object setMasterSelect(ProceedingJoinPoint joinPoint) throws Throwable {
        Object object = null;
        Throwable currentThrowable = null;
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        if (methodSignature.getMethod().isAnnotationPresent(ShardingSelect.class)) {
            log.info("shardingManager");
            HintManager.getInstance().setDatabaseShardingValue(TenantContextHolder.getTenantId());
        }
        try {
            object = joinPoint.proceed();
        } catch (Throwable throwable) {
            currentThrowable = throwable;
        } finally {
            HintManager.clear();
            if (currentThrowable != null) {
                throw currentThrowable;
            }
        }
        return object;
    }
}
