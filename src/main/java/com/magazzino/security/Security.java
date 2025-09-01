package com.magazzino.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // indica a Spring che questa classe contiene definizioni di bean e configurazioni da caricare all’avvio
               // dell’applicazione. Diventa una classe di configurazione, e Spring la scansiona e applica le regole qui definite.

// @EnableMethodSecurity // Per poter usare @PreAuthorize, @PostAuthorize o @Secured nelle classi/controller.
                         // senza questa annotazione, le regole scritte direttamente nei controller o nei service con @PreAuthorize
                         // verrebbero ignorate. È utile per controllare l'accesso non solo alle URL, ma anche ai singoli metodi Java.
                         // se volessi usare @EnableMethodSecurity devo cancellare .requestMatchers("/banco/**").hasRole("BANCO")
                         // e aggiungere sopra ogni metodo nella controller @PreAuthorize("hasRole('BANCO')"), stessa cosa per magazzino.
                         // se volessi un metodo accessibile senza autenticazione aggiungo @PreAuthorize("permitAll()") sul metodo
                         // al posto di @PreAuthorize("hasRole('BANCO')") o @PreAuthorize("hasRole('MAG')")

public class Security {

    @Bean // questo dice: il metodo subito sotto restituisce un oggetto che deve diventare un bean, cioè un oggetto gestito da Spring.
          // in questo caso, il metodo restituisce un oggetto SecurityFilterChain, quindi Spring:
          // - lo crea all’avvio dell’applicazione
          // - lo registra nel contesto
          // - lo userà per gestire la sicurezza delle richieste HTTP.
          // tutti i metodi annotati con @Bean devono essere scritti in una classe annotata con @Configuration.

    public SecurityFilterChain filtriSicurezza(HttpSecurity http) throws Exception {
        http // inizio della configurazione HttpSecurity. Tutto quello che viene dopo
             // (csrf().disable(), authorizeHttpRequests(), ecc.) viene applicato a questo oggetto http.

            .csrf().disable() // CSRF sta per Cross-Site Request Forgery, un tipo di attacco web che colpisce le sessioni utente.
                              // Spring Security abilita la protezione CSRF di default (quindi omettere csrf() serebbe inutile),
                              // ma nel contesto di un'API REST, non serve anzi, può bloccare chiamate legittime da Postman
                              // quindi è meglio disattivarla.

            .authorizeHttpRequests() // con questo, iniziamo a dire a Spring quali URL possono essere accessibili e da chi.
                                     // prima si usava authorizeRequests()

            // collegamento alla controller tramite URL
            .requestMatchers("/banco/**").hasRole("BANCO") // solo utenti con ruolo BANCO possono accedere a /banco/**
            .requestMatchers("/maga/**").hasRole("MAGAZ") // solo utenti con ruolo MAGAZ  possono accedere a /mag/**

            .anyRequest().authenticated() // significa che ogni richiesta deve essere fatta da un utente autenticato
                                          // (cioè che ha fatto login con username e password).
                                          // se una richiesta arriva senza credenziali, oppure con credenziali sbagliate,
                                          // il server risponderà con 401 Unauthorized.
                                          // qualsiasi utente autenticato, sia banco che magazzino può accedere agli endpoint.

            // .anyRequest().denyAll() // blocca tutte le altre richieste che non sono /banco/** o /magazzino/**

            .and() // è un modo per collegare più blocchi di configurazione nel HttpSecurity.
                   // utile per configurare più aspetti della sicurezza

            .httpBasic(); // metodo che attiva l'autenticazione Basic HTTP, ovvero username e password, per ogni richiesta http.
                          // le credenziali vengono inviate da postman, nell’header Authorization, codificate in Base64.

        return http.build(); // questo metodo completa la configurazione della sicurezza HTTP.
                             // crea un bean di tipo SecurityFilterChain (il tipo di ritorno del metodo)
                             // che viene restituito e registrato nel contesto Spring.
                             // bean che Spring Security usa per intercettare e proteggere tutte le richieste HTTP.
    }

    @Bean
    public UserDetailsService creaUtentiPerAccesso() { //

        UserDetails utenteBanco = User.withUsername("bancoUser") // UserDetails = tipo richiesto da Spring Security per
                                                                 // funzionare correttamente, rappresenta un utente e deve saper
                                                                 // fornire username, password, ruoli, ecc.
                                                                 // User.withUsername("bancoUser") = creo un utente con username bancoUser

                .password("{noop}pippo") // imposta la password come pippo
                                         // {noop} = identificatore di encoder. Spring Security, per default, si aspetta che le password
                                         // siano codificate (es. con bcrypt, scrypt, ecc.). Se non metto {noop} de errore in runtime.
                                         // con {noop} Spring capisce che la password non è criptata e deve confrontarla così com’è
                                         // con quella che arriva da Postman.

                .roles("BANCO") // assegna all’utente il ruolo ROLE_BANCO (Spring aggiunge ROLE_ automaticamente).
                                // i ruoli servono a limitare l’accesso a certe funzionalità, per esempio solo chi ha ROLE_BANCO
                                // può accedere a certe chiamate API.

                .build(); // crea l’oggetto UserDetails, che viene assegnato a utenteBanco, completo, pronto da usare.

        UserDetails utenteMag = User.withUsername("magUser") // TUTTO COME SOPRA
                .password("{noop}ugo")
                .roles("MAGAZ")
                .build();

        return new InMemoryUserDetailsManager(utenteBanco, utenteMag); // InMemoryUserDetailsManager = classe di Spring Security
                                                                             // che gestisce gli utenti in memoria senza bisogno di un db,
                                                                             // vengono memorizzati in RAM. Implementa l'interfaccia
                                                                             // UserDetailsService.
                                                                             // Nel costruttore gli passo i due utenti
                                                                             // (utenteBanco e utenteMagazzino).
                                                                             // Questo oggetto verrà usato da Spring Security per
                                                                             // cercare gli utenti quando qualcuno si autentica.
                                                                             // Quando una chiamata API arriva con autenticazione Basic,
                                                                             // Spring cerca lo username tra questi utenti e controlla la password.
    }
}
