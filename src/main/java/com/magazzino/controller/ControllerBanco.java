package com.magazzino.controller;

import com.magazzino.dto.Clientedto;
import com.magazzino.dto.Movimentodto;
import com.magazzino.dto.Ordinedto;
import com.magazzino.entity.Cliente;
import com.magazzino.entity.Movimento;
import com.magazzino.entity.Ordine;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.magazzino.service.banco.ServiceBancoImpl;

import java.util.List;

@Validated
@RestController
@RequestMapping(path = "/banco")
public class ControllerBanco {

    @Autowired
    private ServiceBancoImpl serviceBanco;


    // ------------------------ CLIENTE
    @PostMapping(path = "/cliente", consumes = "application/json")
    public Clientedto aggiungiCliente(@Valid @RequestBody Clientedto clientedto) throws Exception {
        return serviceBanco.aggiungiCliente(clientedto);
    }

    @GetMapping(path = "/getCli/{id}", produces = "application/json")
    public Clientedto getClienteById(@PathVariable int id) throws Exception {
        return serviceBanco.getClienteById(id);
    }

    @GetMapping(path = "/getAllCli", produces = "application/json")
    public List<Clientedto> getAllClienti() throws Exception {
        return serviceBanco.getAllClienti();
    }

    @PutMapping(path = "/aggCli/{id}", consumes = "application/json")
    public Clientedto updateCliente(@Valid @RequestBody Clientedto clientedto, @PathVariable int id) throws Exception {
        return serviceBanco.updateCliente(clientedto, id);
    }

    @DeleteMapping(path = "/cancCli/{id}", consumes = "application/json")
    public Cliente deleteCliente(@PathVariable int id) throws Exception {
        return serviceBanco.deleteClienteById(id);
    }


    // ----------------------------- MOVIMENTO
    @PostMapping(path = "/mov", consumes = "application/json")
    public Movimentodto aggiungiMovimento(@Valid @RequestBody Movimentodto movimentodto) throws Exception {
        return serviceBanco.aggiungiMovimento(movimentodto);
    }

    @GetMapping(path = "/getMov/{id}", produces = "application/json")
    public Movimentodto getMovimentodtoById(@PathVariable int id) throws Exception {
        return serviceBanco.getMovimentoById(id);
    }

    @GetMapping(path = "/getAllMov", produces = "application/json")
    public List<Movimentodto> getAllMovimento() throws Exception {
        return serviceBanco.getAllMovimenti();
    }

    @DeleteMapping(path = "/cancMov/{id}", consumes = "application/json")
    public Movimento deleteMovimento(@PathVariable int id) throws Exception {
        return serviceBanco.deleteMovimento(id);
    }

    @PutMapping(path = "/modMov/{id}", consumes = "application/json")
    public Movimentodto aggiornaMovimento(@Valid @RequestBody Movimentodto movimentodto, @PathVariable int id) throws Exception {
        return serviceBanco.updateMovimento(movimentodto, id);
    }


    // -------------------------------- ORDINE
    @PostMapping(path = "/ordine", consumes = "application/json")
    public Ordinedto aggiungiOrdine(@Valid @RequestBody Ordinedto ordinedto) throws Exception {
        return serviceBanco.inserisciOrdine(ordinedto);
    }

    @GetMapping(path = "/getOrd/{id}", produces = "application/json")
    public Ordinedto getOrdinedtoById(@PathVariable int id) throws Exception {
        return serviceBanco.getOrdineById(id);

    }

    @GetMapping(path = "/getAllOrd", produces = "application/json")
    public List<Ordinedto> getAllOrdini() throws Exception {
        return serviceBanco.getAllOrdine();
    }

    @GetMapping(path = "/getOrdiniByIdCliente", produces = "application/json")
    public List<Ordinedto> getOrdiniByIdCliente(@RequestParam @Min(1) int idCliente) throws Exception {
        return serviceBanco.getOrdinedtoByClienteId(idCliente);
    }

    @PutMapping(path = "/aggOrdine/{id}", consumes = "application/json")
    public Ordinedto aggiornaOrdine(@Valid @RequestBody Ordinedto ordinedto, @PathVariable int id) throws Exception {
        return serviceBanco.updateOrdine(ordinedto, id);
    }

    @DeleteMapping(path = "/cancOrdine/{id}")
    public Ordinedto cancellaOrdine(@PathVariable int id) throws Exception {
        return serviceBanco.deleteOrdine(id);
    }
}

