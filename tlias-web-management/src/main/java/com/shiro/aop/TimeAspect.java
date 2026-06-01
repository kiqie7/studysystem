package com.shiro.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * 耗时统计切面 - 统计Service层方法执行耗时
 */
@Slf4j
@Aspect
@Component
public class TimeAspect {

    @Pointcut("execution(* com.shiro.service.impl.*.*(..))")
    public void servicePointcut() {}

    @Around("servicePointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        long cost = end - start;

        if (cost > 500) {
            log.warn("⚠ {} .{}() 执行耗时: {}ms (慢查询)", className, methodName, cost);
        } else {
            log.info("{} .{}() 执行耗时: {}ms", className, methodName, cost);
        }
        return result;
    }
}
