package com.magazzino.conversione;

import com.magazzino.dto.*;
import com.magazzino.entity.*;
import com.magazzino.repository.ClienteRepository;
import com.magazzino.repository.ProdottoRepository;
import com.magazzino.repository.SottocategoriaRepository;
import com.magazzino.repository.UnitaMisuraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class Conversione {

    @Autowired
    private ProdottoRepository prodRepo;
    @Autowired
    private ClienteRepository cliRepo;


    // -------------------------------------- CLIENTE
    public static Cliente daClientedtoACliente(Clientedto clientedto) {
        return new Cliente(clientedto.getId(), clientedto.getNome(), clientedto.getCognome(), clientedto.getIndirizzo(), clientedto.getCodiceFiscale(), clientedto.getEmail(), clientedto.getTelefono(), clientedto.getNumeroCarta(), clientedto.getPartitaIva());
    }

    public static Clientedto daClienteAClientedto(Cliente cliente) {
        return new Clientedto(cliente.getId(), cliente.getNome(),  cliente.getCognome(), cliente.getIndirizzo(), cliente.getCodiceFiscale(), cliente.getEmail(),  cliente.getTelefono(), cliente.getNumeroCarta(), cliente.getPartitaIva()) ;
    }

    // -------------------------------------- PRODOTTO
    /*
    public static Prodotto daProdottodtoAProdotto(Prodottodto prodottodto, UnitaMisura unitaMisura, Sottocategoria sottocategoria) {
        boolean disponibilita = prodottodto.getQuantita() > 0;
        return new Prodotto(prodottodto.getId(), prodottodto.getNome(), prodottodto.getPrezzo(), prodottodto.getDescrizione(), prodottodto.getQuantita(), disponibilita, unitaMisura, sottocategoria);
    }
    */

    public static Prodotto daProdottodtoAProdotto(Prodottodto prodottodto, UnitaMisura unitaMisura, Sottocategoria sottocategoria) {
        boolean disponibilita = prodottodto.getQuantita() > 0;
        return new Prodotto(
                prodottodto.getId(),
                prodottodto.getNome(),
                prodottodto.getPrezzo(),
                prodottodto.getDescrizione(),
                prodottodto.getQuantita(),
                disponibilita,
                unitaMisura,  // uso direttamente il parametro
                sottocategoria // uso direttamente il parametro
        );
    }

    public static Prodottodto daProdottoAProdottodto(Prodotto prodotto) {
        return new Prodottodto(prodotto.getId(), prodotto.getNome(), prodotto.getPrezzo(), prodotto.getDescrizione(), prodotto.getQuantita(), prodotto.isDisponibilita(),prodotto.getUnitaMisura().getId(), prodotto.getSottocategoria().getId());
    }


    // -------------------------------- ORDINE
    public Ordine daOrdinedtoAOrdine(Ordinedto ordinedto) {
        Cliente cliente = cliRepo.findById(ordinedto.getClientedtoId())
                .orElseThrow(() -> new RuntimeException("Cliente non trovato con id: " + ordinedto.getClientedtoId()));

        return new Ordine(
                ordinedto.getId(),
                ordinedto.getQuantita(),
                ordinedto.getDataOra(),
                ordinedto.getPrezzoTotale(),
                ordinedto.isSospeso(),
                cliente
        );

    }


    public static Ordinedto daOrdineAOrdinedto(Ordine ordine) {
        List<Integer> prodIdList = new ArrayList<>();
        for (OrdineRefProdotto ordineRefProdotto : ordine.getProdotti()) {
            Prodotto prodotto = ordineRefProdotto.getProdotto();
            prodIdList.add(ordineRefProdotto.getProdotto().getId());
        }
        return new Ordinedto(
                ordine.getId(),
                ordine.getQuantita(),
                ordine.getDataOra(),
                ordine.getPrezzoTotale(),
                ordine.isSospeso(),
                ordine.getCliente().getId(),
                prodIdList
        );
    }


    // ----------------------------- CATEGORIA
    public static Categoria daCategoriadtoACategoria(Categoriadto categoriadto) {
        return new Categoria(categoriadto.getId(), categoriadto.getNome());
    }

    public static Categoriadto daCategoriaACategoriadto(Categoria categoria) {
        return new Categoriadto(categoria.getId(), categoria.getNome());
    }

    // ----------------------------- UNITA' DI MISURA
    public static UnitaMisura daUnitaMisuradtoAUnitaMisura(UnitaMisuradto misuradto) {
        return new UnitaMisura(misuradto.getId(), misuradto.getDescrizione());
    }

    public static UnitaMisuradto daUnitaMisuraAUnitaMisuradto(UnitaMisura unitaMisura) {
        return new UnitaMisuradto(unitaMisura.getId(), unitaMisura.getDescrizione());
    }

    // ---------------------------------- SOTTOCATEGORIA
    public static Sottocategoria daSottocategoriadtoASottocategoria(Sottocategoriadto dto, Categoria categoria) {
        return new Sottocategoria(dto.getId(), dto.getNome(), categoria);
    }

    public static Sottocategoriadto daSottocategoriaASottocategoriadto(Sottocategoria sottocategoria) {
        return new Sottocategoriadto(sottocategoria.getId(), sottocategoria.getNome(), sottocategoria.getCategoria().getId());
    }

    // ------------------------------------- MOVIMENTO
    public static Movimento daMovimentodtoAMovimento(Movimentodto movimentodto, Ordine ordine) throws Exception {
        return new Movimento(movimentodto.getId(), movimentodto.getTipo(), movimentodto.getDataOra(), movimentodto.getDescrizione(), ordine);
    }

    public static Movimentodto daMovimentoAMovimentodto(Movimento movimento) throws Exception {
        return new Movimentodto(movimento.getId(), movimento.getTipo(), movimento.getDataOra(), movimento.getDescrizione(), movimento.getOrdine().getId());
    }

    //----------------------------------- ORDINE REF PRODOTTO
    public static OrdineRefProdotto daORPdtoAORP(OrdineRefProdottodto orpDto, Ordine ordine, Prodotto prodotto) throws Exception {
        OrdineRefProdottoId id = new OrdineRefProdottoId(orpDto.getOrdineId(), orpDto.getProdottoId());
        return new OrdineRefProdotto(id, prodotto, ordine);
    }

    public static OrdineRefProdottodto daORPAORPdto(OrdineRefProdotto orp) {
        return new OrdineRefProdottodto(orp.getOrdine().getId(), orp.getProdotto().getId());
    }

}
