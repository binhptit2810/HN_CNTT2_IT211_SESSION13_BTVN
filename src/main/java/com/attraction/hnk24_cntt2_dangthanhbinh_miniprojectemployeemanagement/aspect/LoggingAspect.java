package com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("within(com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.controller..*)")
    public void logControllerMethod() {
        logger.info("Controller method invoked");
    }

    @AfterReturning(
            pointcut = "within(com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.service..*)",
            returning = "result"
    )
    public void logServiceResult(Object result) {
        logger.info("Service returned: {}", String.valueOf(result));
    }

    @Around("within(com.attraction.hnk24_cntt2_dangthanhbinh_miniprojectemployeemanagement.controller..*)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long duration = System.currentTimeMillis() - startTime;
        logger.info("Method {} executed in {} ms", joinPoint.getSignature().toShortString(), duration);
        return result;
    }
}

