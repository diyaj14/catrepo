package com.employee.giraffe.logging;

import org.aspectj.lang.JoinPoint;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;



@Aspect
@Component
public class LogAspect {
    public static final Logger LOGGER= LoggerFactory.getLogger(LogAspect.class);

    @Before("execution(* com.employee.giraffe.Service.empService.insert*(..)) || execution(* com.employee.giraffe.Service.empService.read*(..)) || execution(* com.employee.giraffe.Service.empService.update*(..))")
    public void logMethod1Call(JoinPoint jp){
        LOGGER.info("EXECUTING METHOD " + jp.getSignature().getName());
    }

    @After("execution(* com.employee.giraffe.Service.empService.insert*(..)) || execution(* com.employee.giraffe.Service.empService.read*(..)) || execution(* com.employee.giraffe.Service.empService.update*(..))")
    public void logmethodexecute(JoinPoint jp) {
        LOGGER.info("EXECUTED METHOD " + jp.getSignature().getName());
    }
    @AfterThrowing("execution(* com.employee.giraffe.Service.empService.insert*(..)) || execution(* com.employee.giraffe.Service.empService.read*(..)) || execution(* com.employee.giraffe.Service.empService.update*(..))")
    public void logmethoderror(JoinPoint jp) {
        LOGGER.info("ERROR Vannee " + jp.getSignature().getName());
    }
}

