package com.magazzino.repository;

import com.magazzino.entity.Ordine;
import com.magazzino.entity.Prodotto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdineRepository extends JpaRepository<Ordine, Integer> {

    @Query(nativeQuery = true, value = "SELECT * " +
                                       "FROM ordine o " +
                                       "WHERE o.cliente_id = :idCliente")
    public List<Ordine> getOrdineByClienteId(@Param("idCliente") int idCliente);
}
