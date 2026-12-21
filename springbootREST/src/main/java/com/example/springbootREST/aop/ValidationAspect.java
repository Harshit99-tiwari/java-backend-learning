package com.example.springbootREST.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect

public class ValidationAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);
    @Around("execution(* com.example.springbootREST.service.JobService.getJob(..)) && args(postId)")
    public Object validate(ProceedingJoinPoint jp,int postId) throws Throwable {
        if(postId<0){
            LOGGER.info("post id  negetive,updating it");
            postId = -postId;
            LOGGER.info("post id changed: "+postId);
        }
       Object obj =  jp.proceed(new Object[]{postId});

        return obj;
    }

}
