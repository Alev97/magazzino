package com.magazzino.dao;

import com.magazzino.entity.Movimento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.magazzino.repository.MovimentoRepository;

import java.util.List;

@Component
public class DaoMovimento {

    @Autowired
    private MovimentoRepository movRepo;

    // INSERT
    public Movimento insertMovimento(Movimento movimento) throws Exception {
        try {
            return movRepo.save(movimento);
        }
        catch (Exception e) {
            throw new Exception("Inserimento movimento fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public Movimento getMovimentoById(int idMovimento) throws Exception {
        try {
            return movRepo.findById(idMovimento).get();
        }
        catch (Exception e) {
            throw new Exception("Recupero movimento da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public Movimento updateMovimento(Movimento movimento) throws Exception {
        try {
            if(movRepo.existsById(movimento.getId())) {
                return movRepo.save(movimento);
            }
            else {
                throw new Exception("Recupero movimento da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Modifica del movimento fallita!" +   e.getMessage());
        }
    }

    // DELETE
    public Movimento deleteMovimento(int idMovimento) throws Exception {
        try {
            if(movRepo.existsById(idMovimento)) {
                Movimento movimento = movRepo.findById(idMovimento).get();
                movRepo.deleteById(idMovimento);
                return movimento;
            }
            else {
                throw new Exception("Recupero movimento da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione del movimento fallita!" +   e.getMessage());
        }
    }

    // GET ALL
    public List<Movimento> getAllMovimenti() throws Exception {
        try {
            return movRepo.findAll();
        }
        catch (Exception e) {
            throw new Exception("Recupero di tutti i movimenti fallito!" +   e.getMessage());
        }
    }
}
