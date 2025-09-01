package com.magazzino.dao;

import com.magazzino.entity.OrdineRefProdotto;
import com.magazzino.entity.OrdineRefProdottoId;
import com.magazzino.entity.UnitaMisura;
import com.magazzino.repository.OrdineRefProdottoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DaoOrdineRefProdotto {

    @Autowired
    private OrdineRefProdottoRepository orpRepo;

    // INSERT
    public OrdineRefProdotto insertOrdineRefProdotto(OrdineRefProdotto orp) throws Exception {
        try {
            return orpRepo.save(orp);
        }
        catch (Exception e) {
            throw new Exception("Inserimento OrdineRefProdotto fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public OrdineRefProdotto getOrdineRefProdottoById(int ordineId, int prodottoId) throws Exception {
        try {
            OrdineRefProdottoId id = new OrdineRefProdottoId(ordineId, prodottoId);
            return orpRepo.findById(id).orElseThrow(() -> new Exception("Nessun OrdineRefProdotto trovato con id: " + id));
        }
        catch (Exception e) {
            throw new Exception("Recupero OrdineRefProdotto da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public OrdineRefProdotto updateOrdineRefProdotto(OrdineRefProdotto orp) throws Exception {
        try {
            if(orpRepo.existsById(orp.getId())) {
                return orpRepo.save(orp);
            }
            else {
                throw new Exception("OrdineRefProdotto con id: " + orp.getId() + " non esiste.");
            }
        }
        catch (Exception e) {
            throw new Exception("Modifica di OrdineRefProdotto fallita!" +   e.getMessage());
        }
    }

    // DELETE
    public OrdineRefProdotto deleteOrdineRefProdotto(int ordineId, int prodottoId) throws Exception {
        try {
            OrdineRefProdottoId id = new OrdineRefProdottoId(ordineId, prodottoId);
            if(orpRepo.existsById(id)) {
                OrdineRefProdotto orp = orpRepo.findById(id).get();
                orpRepo.deleteById(id);
                return orp;
            }
            else {
                throw new Exception("OrdineRefProdotto con id: " + ordineId + " non esiste.");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione di ORP fallita!" +   e.getMessage());
        }
    }

}
