package com.magazzino.aspect.service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

// PER SPIEGAZIONI VEDERE AspectControllerBanco
@Aspect
@Component
public class AspectServiceBanco {

        @Before("execution(* com.magazzino.service.banco.ServiceBancoImpl.*(..))")
        public void beforeDoSomething(JoinPoint jp) {
            System.out.println("Entrata nel metodo del banco service: " + jp.getSignature().getName());
        }

        @After("execution(* com.magazzino.service.banco.ServiceBancoImpl.*(..))")
        public void afterDoSomething(JoinPoint jp) {
            System.out.println("Uscita dal metodo del banco service: " + jp.getSignature().getName());
        }
}
