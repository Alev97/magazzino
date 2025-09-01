package com.magazzino.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Component

// WebMvcConfigurer = interfaccia di Spring che ti permette di personalizzare la configurazione MVC
// dell’applicazione senza dover estendere una classe base. Implementando questa interfaccia puoi sovrascrivere
// metodi per aggiungere configurazioni personalizzate, come registrare interceptor, formattatori, cors, ecc.
public class InterceptorsConfig implements WebMvcConfigurer {

    @Autowired
    private LogInterceptor li;

    // addInterceptors = metodo dell'intefaccia WebMvcConfigurer.
    // InterceptorRegistry = permette di aggiungere uno o più interceptor e definire su quali percorsi devono agire.
    public void addInterceptors(InterceptorRegistry ir) {
        ir.addInterceptor(li).addPathPatterns("/**"); // l’interceptor deve essere applicato a tutte le richieste
                                                      // (il pattern /** significa “tutti i percorsi”).

    }
}
