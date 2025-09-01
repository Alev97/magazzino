package com.magazzino.dao;

import com.magazzino.entity.Sottocategoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.magazzino.repository.SottocategoriaRepository;

import java.util.List;

@Component
public class DaoSotto {

    @Autowired
    private SottocategoriaRepository sottoRepo;

    // INSERT
    public Sottocategoria insertSottocategoria(Sottocategoria sottocategoria) throws Exception {
        try {
            return sottoRepo.save(sottocategoria);
        }
        catch (Exception e) {
            throw new Exception("Inserimento sottocategoria fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public Sottocategoria getSottocategoriaById(int idSottocategoria) throws Exception {
        try {
            return sottoRepo.findById(idSottocategoria).get();
        }
        catch (Exception e) {
            throw new Exception("Recupero sottocategoria da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public Sottocategoria updateSottocategoria(Sottocategoria sottocategoria) throws Exception {
        try {
            if(sottoRepo.existsById(sottocategoria.getId())) {
                return sottoRepo.save(sottocategoria);
            }
            else {
                throw new Exception("Recupero sottocategoria da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Modifica della sottocategoria fallita!" +   e.getMessage());
        }
    }

    // DELETE
    public Sottocategoria deleteSpttocategoria(int id) throws Exception {
        try {
            if(sottoRepo.existsById(id)) {
                Sottocategoria sottocategoria = sottoRepo.findById(id).get();
                sottoRepo.deleteById(id);
                return sottocategoria;
            }
            else {
                throw new Exception("Recupero sottocategoria da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione della sottocategoria fallita!" +   e.getMessage());
        }
    }

    // GET ALL
    public List<Sottocategoria> getAllSottocategoria() throws Exception {
        try {
            return sottoRepo.findAll();
        }
        catch (Exception e) {
            throw new Exception("Recupero di tutte le sottocategorie fallito!" +   e.getMessage());
        }
    }
}
