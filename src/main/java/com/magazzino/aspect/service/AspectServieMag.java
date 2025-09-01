package com.magazzino.aspect.service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class AspectServieMag {

    @Before("execution(* com.magazzino.service.magazzino.ServiceMagImpl.*(..))")
    public void beforeDoSomething(JoinPoint jp) {
        System.out.println("Entrata nel metodo del service magazzino: " + jp.getSignature().getName()+ " con argomenti " + Arrays.toString(jp.getArgs()));
    }

    @After("execution(* com.magazzino.service.magazzino.ServiceMagImpl.*(..))")
    public void afterDoSomething(JoinPoint jp) {
        System.out.println("Uscita dal metodo del service magazzino: " + jp.getSignature().getName()+ " con argomenti " + Arrays.toString(jp.getArgs()));
    }
}
