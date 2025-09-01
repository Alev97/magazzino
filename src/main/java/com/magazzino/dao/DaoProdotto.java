package com.magazzino.dao;

import com.magazzino.entity.Prodotto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.magazzino.repository.ProdottoRepository;

import java.util.List;
import java.util.Optional;

@Component
public class DaoProdotto {

    @Autowired
    private ProdottoRepository prodottoRepo;

    // INSERT
    public Prodotto insertProdotto(Prodotto prodotto) throws Exception {
        try {
            return prodottoRepo.save(prodotto);
        }
        catch (Exception e) {
            throw new Exception("Inserimento prodotto fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public Prodotto getProdottoById(int id) throws Exception {
        try {
            return prodottoRepo.findById(id).get();
        }
        catch (Exception e) {
            throw new Exception("Recupero prodotto da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public Prodotto updateProdotto(Prodotto prodotto) throws Exception {
        if (prodottoRepo.existsById(prodotto.getId())) {
            return prodottoRepo.save(prodotto);
        } else {
            throw new Exception("Prodotto non trovato con id: " + prodotto.getId());
        }
    }


    // DELETE
    public Prodotto deleteProdotto(int id) throws Exception {
        try {
            if(prodottoRepo.existsById(id)) {
                Prodotto prodotto = prodottoRepo.findById(id).get();
                prodottoRepo.deleteById(id);
                return prodotto;
            }
            else {
                throw new Exception("Recupero prodotto da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione del prodotto fallita!" +   e.getMessage());
        }
    }

    // GET ALL
    public List<Prodotto> getAllProdotti() throws Exception {
        try {
            return prodottoRepo.findAll();
        }
        catch (Exception e) {
            throw new Exception("Recupero di tutti i prodotti fallito!" +   e.getMessage());
        }
    }

    // GET PRODOTTI BY CATEGORIA
    public List<Prodotto> getProdottiBySottocategoria_Categoria(int idSottocategoria, int idCategoria) throws Exception {
        try {
            List<Prodotto> prodotti = prodottoRepo.getProdottoBySottocategoria_Categoria(idSottocategoria, idCategoria);
            return prodotti;
        }
        catch (Exception e) {
            throw new Exception("Errore nel recupero dei prodotti per categoria e sottocategoria!" +   e.getMessage(), e);
        }
    }





}
