package com.employee.giraffe.Logging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;


@Aspect
@Component
public class performanceAspect {
    public static final Logger LOGGER = LoggerFactory.getLogger(performanceAspect.class);
    @Around("execution(* com.employee.giraffe.Service.empService.insert*(..)) || execution(* com.employee.giraffe.Service.empService.read*(..)) || execution(* com.employee.giraffe.Service.empService.update*(..))")
    public Object logMethod1Call(ProceedingJoinPoint jp){
        Object obj = null;
        long start=System.currentTimeMillis();
        try {
           obj= jp.proceed();
        } catch (Throwable e) {
            System.out.println("proceed work ayillaaa");
        }
        long end=System.currentTimeMillis();
        LOGGER.info("Time taken: " + (start-end) + "ms");

   return obj;
    }
}
