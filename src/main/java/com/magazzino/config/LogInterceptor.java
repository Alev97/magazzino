package com.magazzino.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


// Gli interceptor sono componenti che si “inseriscono” nel flusso di gestione delle richieste HTTP,
// permettendo di eseguire codice prima o dopo che il controller risponda.
//
@Component
public class LogInterceptor implements HandlerInterceptor {

    // - afterCompletion = metodo dell'interfaccia HandlerInterceptor. Viene chiamato dopo che la richiesta è
    //   stata completata. Questo significa che viene eseguito dopo che il controller ha gestito la richiesta e
    //   dopo che la risposta è stata inviata al client.
    // - HttpServletRequest request = rappresenta la richiesta HTTP. Si può usare per accedere ai dettagli della
    //   richiesta, come l'URL, i parametri, le intestazioni
    // - HttpServletResponse response = rappresenta la risposta HTTP. Si può usare per accedere alle informazioni sulla
    //   risposta, come il codice di stato e le intestazioni
    // - Object handler = questo parametro ti permette di accedere all'oggetto gestore che ha trattato la richiesta.
    //   Spesso è il controller o il metodo del controller che ha gestito la richiesta.
    // - Exception ex = se si è verificata un'eccezione durante il trattamento della richiesta, verrà passata qui.
    //   Se non c'è eccezione, questo parametro sarà null
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        System.out.println("Fine del servizio!");
    }
}
