package com.magazzino.dao;

import com.magazzino.entity.UnitaMisura;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.magazzino.repository.UnitaMisuraRepository;

import java.util.List;

@Component
public class DaoUnitaMisura {


    @Autowired
    private UnitaMisuraRepository umRepo;

    // INSERT
    public UnitaMisura insertUnitaMisura(UnitaMisura unitaMisura) throws Exception {
        try {
            return umRepo.save(unitaMisura);
        }
        catch (Exception e) {
            throw new Exception("Inserimento unità di misura fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public UnitaMisura getUnitaMisuraById(int idUnitaMisura) throws Exception {
        try {
            return umRepo.findById(idUnitaMisura).get();
        }
        catch (Exception e) {
            throw new Exception("Recupero unità di misura da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public UnitaMisura updateUnitaMisura(UnitaMisura unitaMisura) throws Exception {
        try {
            if(umRepo.existsById(unitaMisura.getId())) {
                return umRepo.save(unitaMisura);
            }
            else {
                throw new Exception("Recupero unità di misura da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Modifica dell'unità di misura fallita!" +   e.getMessage());
        }
    }

    // DELETE
    public UnitaMisura deleteUnitaMisura(int idUnitaMisura) throws Exception {
        try {
            if(umRepo.existsById(idUnitaMisura)) {
                UnitaMisura unitaMisura = umRepo.findById(idUnitaMisura).get();
                umRepo.deleteById(idUnitaMisura);
                return unitaMisura;
            }
            else {
                throw new Exception("Recupero unitò di misura da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione dell'unità di misura fallita!" +   e.getMessage());
        }
    }

    // GET ALL
    public List<UnitaMisura> getAllMisure() throws Exception {
        try {
            return umRepo.findAll();
        }
        catch (Exception e) {
            throw new Exception("Recupero di tutte le unità di misura fallito!" +   e.getMessage());
        }
    }
}


