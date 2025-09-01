package com.magazzino.repository;

import com.magazzino.entity.Sottocategoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SottocategoriaRepository extends JpaRepository<Sottocategoria, Integer> {
}
