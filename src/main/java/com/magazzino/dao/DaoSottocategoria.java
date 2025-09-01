package com.magazzino.dao;

import com.magazzino.entity.Categoria;
import com.magazzino.entity.Sottocategoria;
import com.magazzino.repository.SottocategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DaoSottocategoria {

    @Autowired
    SottocategoriaRepository sottoRepo;

    // INSERT
    public Sottocategoria insertSottocategoria(Sottocategoria sottoCat) throws Exception {
        try {
            return sottoRepo.save(sottoCat);
        }
        catch (Exception e) {
            throw new Exception("Inserimento sottocategoria fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public Sottocategoria getSottocategoriaById(int id) throws Exception {
        try {
            return sottoRepo.findById(id).get();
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
    public Sottocategoria deleteSottocategoria(int id) throws Exception {
        try {
            if(sottoRepo.existsById(id)) {
                Sottocategoria sottoCat = sottoRepo.findById(id).get();
                sottoRepo.deleteById(id);
                return sottoCat;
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
