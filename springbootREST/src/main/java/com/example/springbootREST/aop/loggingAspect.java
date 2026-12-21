package com.example.springbootREST.aop;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class loggingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(loggingAspect.class);
    @Before("execution(* com.example.springbootREST.service.JobService.*(..))")
    public void LogMethodCall(JoinPoint jp){
        LOGGER.info("method called "+jp.getSignature().getName());
    }
    @After("execution(* com.example.springbootREST.service.JobService.*(..))")
    public void Logmethodexeute(JoinPoint jp){
        LOGGER.info(" after method called "+jp.getSignature().getName());
    }
    @AfterReturning("execution(* com.example.springbootREST.service.JobService.*(..))")
    public void Logmethodreturn(JoinPoint jp){
        LOGGER.info("after executing "+jp.getSignature().getName());
    }
}
