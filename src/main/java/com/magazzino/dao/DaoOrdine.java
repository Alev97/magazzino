package com.magazzino.dao;

import com.magazzino.entity.Ordine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.magazzino.repository.OrdineRepository;

import java.util.List;

@Component
public class DaoOrdine {

    @Autowired
    private OrdineRepository ordineRepo;

    // INSERT
    public Ordine insertOrdine(Ordine ordine) throws Exception {
        try {
            return ordineRepo.save(ordine);
        }
        catch (Exception e) {
            throw new Exception("Inserimento prodotto fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public Ordine getOrdineById(int idOrdine) throws Exception {
        try {
            return ordineRepo.findById(idOrdine).get();
        }
        catch (Exception e) {
            throw new Exception("Recupero ordine da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public Ordine updateOrdine(Ordine ordine) throws Exception {
        try {
            if(ordineRepo.existsById(ordine.getId())) {
                return ordineRepo.save(ordine);
            }
            else {
                throw new Exception("Recupero ordine da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Modifica dell'ordine fallita!" +   e.getMessage());
        }
    }

    // DELETE
    public Ordine deleteOrdine(int idOrdine) throws Exception {
        try {
            if(ordineRepo.existsById(idOrdine)) {
                Ordine ordine = ordineRepo.findById(idOrdine).get();
                ordineRepo.deleteById(idOrdine);
                return ordine;
            }
            else {
                throw new Exception("Recupero ordine da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione dell'ordine fallita!" +   e.getMessage());
        }
    }

    // GET ALL
    public List<Ordine> getAllOrdini() throws Exception {
        try {
            return ordineRepo.findAll();
        }
        catch (Exception e) {
            throw new Exception("Recupero di tutti gli ordini fallito!" +   e.getMessage());
        }
    }

    // GET ORDINE BY CLIENTE ID
    public List<Ordine> getOrdineByClienteId(int idCliente) throws Exception {
        try {
            return ordineRepo.getOrdineByClienteId(idCliente);
        }
        catch (Exception e) {
            throw new Exception("Recupero degli ordini dall'id del cliente fallito!" +   e.getMessage());
        }
    }
}
