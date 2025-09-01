package com.magazzino.repository;

import com.magazzino.entity.OrdineRefProdotto;
import com.magazzino.entity.OrdineRefProdottoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdineRefProdottoRepository extends JpaRepository<OrdineRefProdotto, OrdineRefProdottoId> {
}
