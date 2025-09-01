package com.magazzino.dao;

import com.magazzino.entity.Categoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.magazzino.repository.CategoriaRepository;

import java.util.List;

@Repository
public class DaoCategoria {

    @Autowired
    private CategoriaRepository categoriaRepo;

    // INSERT
    public Categoria insertCategoria(Categoria categoria) throws Exception {
        try {
            return categoriaRepo.save(categoria);
        }
        catch (Exception e) {
            throw new Exception("Inserimento categoria fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public Categoria getCategoriaById(int idCategoria) throws Exception {
        try {
            return categoriaRepo.findById(idCategoria).get();
        }
        catch (Exception e) {
            throw new Exception("Recupero categoria da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public Categoria updateCategoria(Categoria categoria) throws Exception {
        try {
            if(categoriaRepo.existsById(categoria.getId())) {
                return categoriaRepo.save(categoria);
            }
            else {
                throw new Exception("Recupero categoria da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Modifica della categoria fallita!" +   e.getMessage());
        }
    }

    // DELETE
    public Categoria deleteCategoria(int idCategoria) throws Exception {
        try {
            if(categoriaRepo.existsById(idCategoria)) {
                Categoria categoria = categoriaRepo.findById(idCategoria).get();
                categoriaRepo.deleteById(idCategoria);
                return categoria;
            }
            else {
                throw new Exception("Recupero categoria da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione della categoria fallita!" +   e.getMessage());
        }
    }

    // GET ALL
    public List<Categoria> getAllCategoria() throws Exception {
        try {
            return categoriaRepo.findAll();
        }
        catch (Exception e) {
            throw new Exception("Recupero di tutte le categorie fallito!" +   e.getMessage());
        }
    }
}
