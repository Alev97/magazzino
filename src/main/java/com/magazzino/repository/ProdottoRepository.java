package com.magazzino.repository;

import com.magazzino.entity.Prodotto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdottoRepository extends JpaRepository<Prodotto, Integer> {

    @Query(nativeQuery = true , value = "SELECT p.* FROM prodotto p \n" +
                                        "JOIN sottocategoria s " +
                                            "ON p.sottocategoria_id = s.id \n" +
                                        "JOIN categoria c " +
                                            "ON s.categoria_id = c.id \n" +
                                        "WHERE s.id = :idSottocategoria " +
                                        "AND c.id = :idCategoria")
    public List<Prodotto> getProdottoBySottocategoria_Categoria(@Param("idCategoria") int idCategoria, @Param("idSottocategoria") int idSottocategoria);
}
