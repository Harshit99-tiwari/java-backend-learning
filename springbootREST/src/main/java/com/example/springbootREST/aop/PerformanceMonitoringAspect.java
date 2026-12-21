package com.example.springbootREST.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitoringAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceMonitoringAspect.class);
    @Around("execution(* com.example.springbootREST.service.JobService.*(..))")
    public Object monitorTime(ProceedingJoinPoint pj) throws Throwable {

        long  start = System.currentTimeMillis();
      Object obj =   pj.proceed();
        long end  = System.currentTimeMillis();
        LOGGER.info("Time taken "+(end -start)+" ms");

        return obj;
    }
}
