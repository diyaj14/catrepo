package com.employee.giraffe.logging;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;

@Aspect
@Component
public class PerformanceAspect {

    public static final Logger LOGGER = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* com.employee.giraffe.Service.empService.insert*(..)) || execution(* com.employee.giraffe.Service.empService.read*(..)) || execution(* com.employee.giraffe.Service.empService.update*(..)) || execution(* com.employee.giraffe.service.AuthService.register*(..)) || execution(* com.employee.giraffe.service.DepartmentService.readAll*(..))")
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
