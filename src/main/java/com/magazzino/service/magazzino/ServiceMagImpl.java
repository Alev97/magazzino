package com.magazzino.service.magazzino;

import com.magazzino.conversione.Conversione;
import com.magazzino.dao.DaoCategoria;
import com.magazzino.dao.DaoProdotto;
import com.magazzino.dao.DaoSottocategoria;
import com.magazzino.dao.DaoUnitaMisura;
import com.magazzino.dto.Categoriadto;
import com.magazzino.dto.Prodottodto;
import com.magazzino.dto.Sottocategoriadto;
import com.magazzino.dto.UnitaMisuradto;
import com.magazzino.entity.Categoria;
import com.magazzino.entity.Prodotto;
import com.magazzino.entity.Sottocategoria;
import com.magazzino.entity.UnitaMisura;
import com.magazzino.repository.CategoriaRepository;
import com.magazzino.repository.ProdottoRepository;
import com.magazzino.repository.SottocategoriaRepository;
import com.magazzino.repository.UnitaMisuraRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.magazzino.conversione.Conversione.*;

@Service
@Transactional
public class ServiceMagImpl implements ServiceMag {

    @Autowired
    private DaoProdotto daoProd;
    @Autowired
    private DaoUnitaMisura daoUnita;
    @Autowired
    private DaoSottocategoria daoSotto;
    @Autowired
    private DaoCategoria daoCat;

    @Autowired
    private SottocategoriaRepository sottocategoriaRepository;
    @Autowired
    private UnitaMisuraRepository unitaMisuraRepository;
    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private Conversione  conversione;



    // -----------------------------PRODOTTO

    @Override
    public Prodottodto insertProdotto(Prodottodto prodottodto) throws Exception {
        try {
            UnitaMisura unitaMisura = unitaMisuraRepository.getById(prodottodto.getUnitamisuraId());
            Sottocategoria sottocategoria = sottocategoriaRepository.getById(prodottodto.getSottocategoriaId());
            Prodotto prodotto = conversione.daProdottodtoAProdotto(prodottodto, unitaMisura, sottocategoria);
            aggDisponibilitaProdotto(prodotto);

            Prodotto prodottoAggiunto = daoProd.insertProdotto(prodotto);
            return daProdottoAProdottodto(prodottoAggiunto);
        }
        catch (Exception e) {
            throw new Exception("Inserimento prodotto fallito!" + e.getMessage());
        }
    }

    @Override
    public Prodottodto getProdottoById(int id) throws Exception {
        Prodotto prodotto = daoProd.getProdottoById(id);
        return daProdottoAProdottodto(prodotto);
    }

    @Override
    public List<Prodottodto> getProdottiByCategoria_Sottocategoria(int idSottocategoria, int idCategoria) throws Exception {
        List<Prodotto> prodotti = daoProd.getProdottiBySottocategoria_Categoria(idSottocategoria, idCategoria);
        List<Prodottodto> prodottidto = new ArrayList<>();
        for(Prodotto prodotto : prodotti) {
            Prodottodto prodottodto = daProdottoAProdottodto(prodotto);
            prodottidto.add(prodottodto);
        }
        return prodottidto;
    }

    @Override
    public List<Prodottodto> getAllProdotti() throws Exception {
        List<Prodotto> prodotti = daoProd.getAllProdotti();
        List<Prodottodto> prodottidto = new ArrayList<>();
        for (Prodotto prodotto : prodotti) {
            Prodottodto prodDto = daProdottoAProdottodto(prodotto);
            prodottidto.add(prodDto);
        }

        return prodottidto;
    }

    @Override
    public Prodotto deleteProdottoById(int id) throws Exception {
        return daoProd.deleteProdotto(id);
    }

    @Override
    public Prodottodto aggiornaProdotto(int id, Prodottodto prodDto) throws Exception {
        if(id != prodDto.getId()) {
            throw new Exception("Id del prodotto non valido!");
        }
        Prodotto prodotto = daoProd.getProdottoById(prodDto.getId());

        prodotto.setNome(prodDto.getNome());
        prodotto.setPrezzo(prodDto.getPrezzo());
        prodotto.setDescrizione(prodDto.getDescrizione());
        prodotto.setQuantita(prodDto.getQuantita());
        aggDisponibilitaProdotto(prodotto);

        UnitaMisura unitaMisura = unitaMisuraRepository.getById(prodDto.getUnitamisuraId());
        Sottocategoria sottocategoria = sottocategoriaRepository.getById(prodDto.getSottocategoriaId());


        prodotto.setUnitaMisura(unitaMisura);
        prodotto.setSottocategoria(sottocategoria);

        Prodotto prodAgg = daoProd.updateProdotto(prodotto);
        return daProdottoAProdottodto(prodAgg);
    }

    @Override
    public Prodottodto aggQuantitaProdotto(int id, int nuovaQuantita) throws Exception {
        Prodotto prodotto = daoProd.getProdottoById(id);
        prodotto.setQuantita(nuovaQuantita);
        aggDisponibilitaProdotto(prodotto);

        Prodotto prodottoAggiornato = daoProd.updateProdotto(prodotto);
        return daProdottoAProdottodto(prodottoAggiornato);
    }

    @Override
    public void aggDisponibilitaProdotto(Prodotto prodotto) throws Exception {
        if (prodotto.getQuantita() > 0) {
            prodotto.setDisponibilita(true);
        } else {
            prodotto.setDisponibilita(false);
        }
    }




    // ---------------------------- SOTTOCATEGORIA
    @Override
    public Sottocategoriadto insertSottocategoria(Sottocategoriadto sottoCatdto) throws Exception {
        try {
            Categoria categoria = categoriaRepository.getById(sottoCatdto.getCategoria_id());
            Sottocategoria sottoCat = daSottocategoriadtoASottocategoria(sottoCatdto, categoria);
            Sottocategoria sottoCatAggiunta = daoSotto.insertSottocategoria(sottoCat);
            return daSottocategoriaASottocategoriadto(sottoCatAggiunta);
        }
        catch (Exception e) {
            throw new Exception("Recupero id fallito!" + e.getMessage());
        }

    }

    @Override
    public Sottocategoriadto getSottocategoriaById(int id) throws Exception {
        Sottocategoria sottoCat = daoSotto.getSottocategoriaById(id);
        return daSottocategoriaASottocategoriadto(sottoCat);
    }

    @Override
    public List<Sottocategoriadto> getAllSottocategoria() throws Exception {
        List<Sottocategoria> sottocategorie = daoSotto.getAllSottocategoria();
        List<Sottocategoriadto> sottocategoriadto = new ArrayList<>();
        for (Sottocategoria sottocategoria : sottocategorie) {
            Sottocategoriadto sottoDto = daSottocategoriaASottocategoriadto(sottocategoria);
            sottocategoriadto.add(sottoDto);
        }

        return sottocategoriadto;
    }

    @Override
    public Sottocategoria deleteSottocategoriaById(int id) throws Exception {
        return daoSotto.deleteSottocategoria(id);
    }

    @Override
    public Sottocategoriadto updateSotto(int id, Sottocategoriadto sottocategoriadto) throws Exception {
        if(id != sottocategoriadto.getId()) {
            throw new Exception("Id della sottocategoria non valido!");
        }
        Sottocategoria sotto = daoSotto.getSottocategoriaById(sottocategoriadto.getId());

        sotto.setNome(sottocategoriadto.getNome());
        sotto.setCategoria();

        Sottocategoria sottoAgg = daoSotto.updateSottocategoria(sotto);
        return daSottocategoriaASottocategoriadto(sottoAgg);

    }



    // --------------------------- CATEGORIA
    @Override
    public Categoriadto insertCategoriadto(Categoriadto categoriadto) throws Exception {
        Categoria cat = daCategoriadtoACategoria(categoriadto);
        Categoria catAggiunta = daoCat.insertCategoria(cat);
        return daCategoriaACategoriadto(catAggiunta);
    }

    @Override
    public Categoriadto getCategoriadtoById(int id) throws Exception {
        Categoria cat = daoCat.getCategoriaById(id);
        return daCategoriaACategoriadto(cat);
    }

    @Override
    public List<Categoriadto> getAllCategoriadto() throws Exception {
        List<Categoria> categorie = daoCat.getAllCategoria();
        List<Categoriadto> categoriadto = new ArrayList<>();
        for (Categoria categoria : categorie) {
            Categoriadto catDto = daCategoriaACategoriadto(categoria);
            categoriadto.add(catDto);
        }

        return categoriadto;
    }

    @Override
    public Categoria deleteCategoriaById(int id) throws Exception {
        return daoCat.deleteCategoria(id);
    }

    @Override
    public Categoriadto updateCategoriadto(int id, Categoriadto categoriadto) throws Exception {
        Categoria cat = daoCat.getCategoriaById(categoriadto.getId());
        cat.setNome(categoriadto.getNome());

        Categoria catAgg = daoCat.updateCategoria(cat);
        return daCategoriaACategoriadto(catAgg);
    }



    // ------------------------- UNITA MISURA
    @Override
    public UnitaMisuradto insertUnitaMisuradto(UnitaMisuradto unitaMisuradto) throws Exception {
        UnitaMisura um = daUnitaMisuradtoAUnitaMisura(unitaMisuradto);
        UnitaMisura umAgg = daoUnita.insertUnitaMisura(um);
        return daUnitaMisuraAUnitaMisuradto(umAgg);
    }

    @Override
    public UnitaMisuradto getUnitaMisuraById(int id) throws Exception {
        UnitaMisura um  = daoUnita.getUnitaMisuraById(id);
        return daUnitaMisuraAUnitaMisuradto(um);
    }

    @Override
    public List<UnitaMisuradto> getAllUnitaMisura() throws Exception {
        List<UnitaMisura> listum = daoUnita.getAllMisure();
        List<UnitaMisuradto> listumdto = new ArrayList<>();
        for (UnitaMisura um : listum) {
            UnitaMisuradto umdto = daUnitaMisuraAUnitaMisuradto(um);
            listumdto.add(umdto);
        }

        return listumdto;
    }

    @Override
    public UnitaMisura deleteUnitaMisuraById(int id) throws Exception {
        return daoUnita.deleteUnitaMisura(id);
    }

    @Override
    public UnitaMisuradto updateUnitaMisura(int id, UnitaMisuradto umdto) throws Exception {
        UnitaMisura um  = daoUnita.getUnitaMisuraById(umdto.getId());
        um.setDescrizione(umdto.getDescrizione());

        UnitaMisura umAgg = daoUnita.updateUnitaMisura(um);
        return daUnitaMisuraAUnitaMisuradto(umAgg);
    }







}

