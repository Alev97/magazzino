package com.magazzino.service.magazzino;

import com.magazzino.dto.Categoriadto;
import com.magazzino.dto.Prodottodto;
import com.magazzino.dto.Sottocategoriadto;
import com.magazzino.dto.UnitaMisuradto;
import com.magazzino.entity.Categoria;
import com.magazzino.entity.Prodotto;
import com.magazzino.entity.Sottocategoria;
import com.magazzino.entity.UnitaMisura;

import java.util.List;

public interface ServiceMag {

    // ------------------- PRODOTTO
    public Prodottodto insertProdotto(Prodottodto prodottodto) throws Exception;
    public Prodottodto getProdottoById(int id) throws Exception;
    public List<Prodottodto> getProdottiByCategoria_Sottocategoria(int idSottocategoria, int idCategoria) throws Exception;
    public List<Prodottodto> getAllProdotti() throws Exception;
    public Prodotto deleteProdottoById(int id) throws Exception;
    public Prodottodto aggiornaProdotto(int id, Prodottodto prodottodto) throws Exception;
    public Prodottodto aggQuantitaProdotto(int id, int nuovaQuantita) throws Exception;
    public void aggDisponibilitaProdotto(Prodotto prodotto) throws Exception;


    // --------------------- SOTTOCATEGORIA
    public Sottocategoriadto insertSottocategoria(Sottocategoriadto sottoCatdto) throws Exception;
    public Sottocategoriadto getSottocategoriaById(int id) throws Exception;
    public List<Sottocategoriadto> getAllSottocategoria() throws Exception;
    public Sottocategoria deleteSottocategoriaById(int id) throws Exception;
    public Sottocategoriadto updateSotto(int id, Sottocategoriadto  sottocategoriadto) throws Exception;


    // --------------------- CATEGORIA
    public Categoriadto insertCategoriadto(Categoriadto categoriadto) throws Exception;
    public Categoriadto getCategoriadtoById(int id) throws Exception;
    public List<Categoriadto> getAllCategoriadto() throws Exception;
    public Categoria deleteCategoriaById(int id) throws Exception;
    public Categoriadto updateCategoriadto(int id, Categoriadto categoriadto) throws Exception;


    // ------------------------ UNITA MISURA
    public UnitaMisuradto insertUnitaMisuradto(UnitaMisuradto unitaMisuradto) throws Exception;
    public UnitaMisuradto getUnitaMisuraById(int id) throws Exception;
    public List<UnitaMisuradto> getAllUnitaMisura() throws Exception;
    public UnitaMisura deleteUnitaMisuraById(int id) throws Exception;
    public UnitaMisuradto updateUnitaMisura(int id, UnitaMisuradto umdto) throws Exception;
}
