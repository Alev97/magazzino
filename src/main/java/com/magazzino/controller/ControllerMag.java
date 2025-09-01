package com.magazzino.controller;

import com.magazzino.dto.Categoriadto;
import com.magazzino.dto.Prodottodto;
import com.magazzino.dto.Sottocategoriadto;
import com.magazzino.dto.UnitaMisuradto;
import com.magazzino.entity.Categoria;
import com.magazzino.entity.Prodotto;
import com.magazzino.entity.Sottocategoria;
import com.magazzino.entity.UnitaMisura;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.magazzino.service.magazzino.ServiceMag;

import java.util.List;

@Validated
@RestController
@RequestMapping(path = "/mag")
public class ControllerMag {

    @Autowired
    private ServiceMag serviceMag;

    // -----------------------PRODOTTO

    // url postman = http://localhost:8080/mag/prodotto
    @PostMapping(path = "/prodotto", consumes = "application/json")
    public Prodottodto aggiungiProdotto(@Valid @RequestBody Prodottodto prodottodto) throws Exception {
        return serviceMag.insertProdotto(prodottodto);
    }

    @GetMapping(path = "/getProd/{id}", produces = "application/json")
    public Prodottodto getProdottoById(@PathVariable int id) throws Exception {
        return serviceMag.getProdottoById(id);
    }

    // url di postman = http://localhost:8080/mag/getProdsbyCat?idSottocategoria=1&idCategoria=1
    @GetMapping(path = "/getProdsbyCat", produces = "application/json")
    public List<Prodottodto> getProdottiBySottocategoriaEcategoria(@Min(1) @RequestParam int idSottocategoria, @Min(1)@RequestParam int idCategoria) throws Exception {
        return serviceMag.getProdottiByCategoria_Sottocategoria(idSottocategoria, idCategoria);
    }


    @GetMapping(path = "/getAllProds", produces = "application/json")
    public List<Prodottodto> getAllProdotti() throws Exception{
        return serviceMag.getAllProdotti();
    }

    @DeleteMapping(path = "/cancProd/{id}", consumes = "application/json")
    public Prodotto deleteProdottoById(@PathVariable int id) throws Exception {
        return serviceMag.deleteProdottoById(id);
    }

    @PutMapping(path = "/aggProd/{id}", consumes = "application/json")
    public Prodottodto updateProdotto(@PathVariable int id, @Valid @RequestBody Prodottodto prodottodto) throws Exception {
        return serviceMag.aggiornaProdotto(id, prodottodto);
    }

    // -------------------------- SOTTOCATEGORIA
    @PostMapping(path = "/sotto", consumes = "application/json")
    public Sottocategoriadto insertSotto(@Valid @RequestBody Sottocategoriadto sottocategoriadto) throws Exception {
        return serviceMag.insertSottocategoria(sottocategoriadto);
    }

    @GetMapping(path = "/getSotto/{id}", produces = "application/json")
    public Sottocategoriadto getSottoById(@PathVariable int id) throws Exception {
        return serviceMag.getSottocategoriaById(id);
    }

    @GetMapping(path = "/getAllSotto", produces = "application/json")
    public List<Sottocategoriadto> getAllSotto() throws Exception{
        return serviceMag.getAllSottocategoria();
    }

    @DeleteMapping(path = "/deleteSotto/{id}", consumes = "application/json")
    public Sottocategoria deleteSotto(@PathVariable int id) throws Exception {
        return serviceMag.deleteSottocategoriaById(id);
    }

    @PutMapping(path = "/aggSotto/{id}", consumes = "application/json")
    public Sottocategoriadto updateSotto(@PathVariable int id, @Valid @RequestBody Sottocategoriadto sottoDto) throws Exception {
        return serviceMag.updateSotto(id, sottoDto);
    }


    //------------------------ CATEGORIA
    @PostMapping(path = "/cat", consumes = "application/json")
    public Categoriadto insertCat(@Valid @RequestBody Categoriadto catDto) throws Exception {
        return serviceMag.insertCategoriadto(catDto);
    }

    @GetMapping(path = "/getCat/{id}", produces = "application/json")
    public Categoriadto getCatById(@PathVariable int id) throws Exception {
        return serviceMag.getCategoriadtoById(id);
    }

    @GetMapping(path = "/getAllCat", produces = "application/json")
    public List<Categoriadto> getAllCat() throws Exception{
        return serviceMag.getAllCategoriadto();
    }

    @DeleteMapping(path = "/cancCat/{id}", produces = "application/json")
    public Categoria deleteCatById(@PathVariable int id) throws Exception {
        return serviceMag.deleteCategoriaById(id);
    }

    @PutMapping(path = "/aggCat/{id}", consumes = "application/json")
    public Categoriadto updateCat(@PathVariable int id, @Valid @RequestBody Categoriadto catDto) throws Exception {
        return serviceMag.updateCategoriadto(id, catDto);
    }


    // ------------------------ UNITA MISURA
    @PostMapping(path = "/um", consumes = "application/json")
    public UnitaMisuradto insertUM(@Valid @RequestBody UnitaMisuradto unitaMisuradto) throws Exception {
        return serviceMag.insertUnitaMisuradto(unitaMisuradto);
    }

    @GetMapping(path = "/getUm/{id}", produces = "application/json")
    public UnitaMisuradto getUMById(@PathVariable int id) throws Exception {
        return serviceMag.getUnitaMisuraById(id);
    }

    @GetMapping(path = "/getAllUm", produces = "application/json")
    public List<UnitaMisuradto> getAllUM() throws Exception{
        return serviceMag.getAllUnitaMisura();
    }

    @DeleteMapping(path = "/cancUm/{id}", consumes = "application/json")
    public UnitaMisura deleteUMById(@PathVariable int id) throws Exception {
        return serviceMag.deleteUnitaMisuraById(id);
    }

    @PutMapping(path = "/aggUm/{id}", consumes = "application/json")
    public UnitaMisuradto updateUM(@PathVariable int id, @Valid @RequestBody UnitaMisuradto unitaMisuradto) throws Exception {
        return serviceMag.updateUnitaMisura(id, unitaMisuradto);
    }
}


