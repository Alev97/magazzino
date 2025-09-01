package com.magazzino.aspect.controller;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect // annotazione di Spring AOP (Aspect-Oriented Programming). Segna questa classe come un "aspetto" che
        // contiene il codice che si occuperà di gestire i comportamenti, come il logging, la sicurezza o la
        // gestione degli errori. questa annotazione dice a Spring che questa classe contiene la logica per
        // essere eseguita prima o dopo l'esecuzione di determinati metodi.

@Component
public class AspectControllerBanco {

    // @Before = il codice annotato con @Before viene eseguito, ogni volta, prima che il metodo della service
    // e/o della controller venga eseguito.
    // execution(*) = rappresenta qualsiasi tipo di ritorno, quindi si applica a metodi di qualsiasi tipo
    // com.magazzino.controller.ControllerBanco.* = intercetta tutti i metodi della classe ControllerBanco,
    // che sta nel pacchetto controller del progetto magazzino
    // (..) = qualsiasi numero di argomenti, inclusi i metodi senza parametri.
    @Before("execution(* com.magazzino.controller.ControllerBanco.*(..))")
    public void beforeDoSomething(JoinPoint jp) { // JoinPoint = oggetto che permette di ottenere informazioni
                                                  // sul metodo che stai intercettando come nome, agomenti e relativa classe

        // jp.getSignature().getName() = stampa la firma e il nome del metodo
        // jp.getArgs() = restituisce gli argomenti passati al metodo service/controller
        // Arrays.toString(...) = converte l'array di argomenti in una stringa leggibile,
        // che può essere stampata facilmente.
        System.out.println("Entrata nel metodo del banco controller: " + jp.getSignature().getName() + " con argomenti " + Arrays.toString(jp.getArgs()));
    }

    // @After = il codice annotato con @After viene eseguito, ogni volta, dopo che il metodo della service
    // e/o della controller è stato eseguito.
    // IL RESTO E' UGUALE A SOPRA
    @After("execution(* com.magazzino.controller.ControllerBanco.*(..))")
    public void afterDoSomething(JoinPoint jp) {
        System.out.println("Uscita dal metodo del banco controller: " + jp.getSignature().getName()+ " con argomenti " + Arrays.toString(jp.getArgs()));
    }
}
