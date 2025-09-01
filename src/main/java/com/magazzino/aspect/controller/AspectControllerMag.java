package com.magazzino.aspect.controller;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class AspectControllerMag {

    @Before("execution(* com.magazzino.controller.ControllerMag.*(..))")
    public void beforeDoSomething(JoinPoint jp) {
        System.out.println("Entrata nel metodo del magazzino controller: " + jp.getSignature().getName() + " con argomenti " + Arrays.toString(jp.getArgs()));
    }

    @After("execution(* com.magazzino.controller.ControllerMag.*(..))")
    public void afterDoSomething(JoinPoint jp) {
        System.out.println("Uscita dal metodo del magazzino controller: " + jp.getSignature().getName()+ " con argomenti " + Arrays.toString(jp.getArgs()));
    }
}
