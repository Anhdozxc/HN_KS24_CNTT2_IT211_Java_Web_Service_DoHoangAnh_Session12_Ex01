package com.example.bai1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Advice 1: Log trước khi method trong controller được gọi.
    @Before("execution(* com.example.bai1.controller..*(..))")
    public void logBeforeControllerMethod(org.aspectj.lang.JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();
        logger.info("[AOP-BEFORE] Goi method: {} | Tham so: {}", methodName, Arrays.toString(args));
    }

    // Advice 2: Log sau khi method service chạy thành công.
    @AfterReturning(
            pointcut = "execution(* com.example.bai1.service..*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(org.aspectj.lang.JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();
        logger.info("[AOP-AFTER-RETURNING] Method: {} | Ket qua: {}", methodName, result);
    }

    // Advice 3: Đo thời gian thực thi method controller.
    @Around("execution(* com.example.bai1.controller..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            String methodName = joinPoint.getSignature().toShortString();
            logger.info("[AOP-AROUND] Method: {} | Thoi gian: {} ms", methodName, duration);
        }
    }
}


