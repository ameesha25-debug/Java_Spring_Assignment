package com.example.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OrderLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(OrderLoggingAspect.class);

    @Around("execution(* com.example.demo.service.OrderService.placeOrder(..))")
    public Object logOrderProcess(ProceedingJoinPoint joinPoint) throws Throwable {
        logger.info("Starting method: " + joinPoint.getSignature().getName());

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();  // Continue with method execution

        long timeTaken = System.currentTimeMillis() - start;
        logger.info(" Completed method: {} in {} ms", joinPoint.getSignature().getName(), timeTaken);

        return result;
    }
}
