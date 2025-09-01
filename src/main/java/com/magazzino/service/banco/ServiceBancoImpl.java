package com.magazzino.service.banco;

import com.magazzino.conversione.Conversione;
import com.magazzino.dao.DaoCliente;
import com.magazzino.dao.DaoMovimento;
import com.magazzino.dao.DaoOrdine;
import com.magazzino.dao.DaoProdotto;
import com.magazzino.dto.*;
import com.magazzino.entity.*;
import com.magazzino.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.magazzino.conversione.Conversione.*;


@Service
@Transactional
public class ServiceBancoImpl implements ServiceBanco {

    @Autowired
    private DaoCliente daoCliente;
    @Autowired
    private DaoMovimento daoMov;
    @Autowired
    private DaoOrdine daoOrd;

    @Autowired
    private OrdineRepository ordineRepo;
    @Autowired
    private ProdottoRepository prodRepo;
    @Autowired
    private Conversione conversione;

    // -------------------------- CLIENTE
    @Override
    public Clientedto aggiungiCliente(Clientedto clientedto) throws Exception {
        Cliente cliente = daClientedtoACliente(clientedto);
        Cliente clienteAggiunto = daoCliente.insertCliente(cliente);
        return daClienteAClientedto(clienteAggiunto);
    }

    @Override
    public Clientedto getClienteById(int id) throws Exception {
        Cliente cliente = daoCliente.getClienteById(id);
        return daClienteAClientedto(cliente);
    }

    @Override
    public List<Clientedto> getAllClienti() throws Exception {
        List<Cliente> clienti = daoCliente.getAllClienti();
        List<Clientedto> clientidto = new ArrayList<>();
        for (Cliente cliente : clienti) {
            Clientedto cliDto = daClienteAClientedto(cliente);
            clientidto.add(cliDto);
        }

        return clientidto;
    }

    @Override
    public Clientedto updateCliente(Clientedto clientedto, int id) throws Exception {
        Cliente cliente = daoCliente.getClienteById(clientedto.getId());

        cliente.setNome(clientedto.getNome());
        cliente.setCognome(clientedto.getCognome());
        cliente.setEmail(clientedto.getEmail());
        cliente.setTelefono(clientedto.getTelefono());
        cliente.setCodiceFiscale(clientedto.getCodiceFiscale());
        cliente.setIndirizzo(clientedto.getIndirizzo());
        cliente.setNumeroCarta(clientedto.getNumeroCarta());
        cliente.setPartitaIva(clientedto.getPartitaIva());

        Cliente cliAggiornato = daoCliente.updateCliente(cliente);
        return daClienteAClientedto(cliAggiornato);
    }

    @Override
    public Cliente deleteClienteById(int id) throws Exception {
        return daoCliente.deleteCliente(id);

    }



    // ----------------------------- MOVIMENTO
    @Override
    public Movimentodto aggiungiMovimento(Movimentodto movimentodto) throws Exception {
        try {
            Ordine ordine = ordineRepo.getById(movimentodto.getOrdinedtoId());
            Movimento movimento = daMovimentodtoAMovimento(movimentodto, ordine);
            Movimento movAggiunto = daoMov.insertMovimento(movimento);
            return daMovimentoAMovimentodto(movAggiunto);
        }
        catch (Exception e) {
            throw new Exception("Inserimento movimento fallito!" + e.getMessage());
        }
    }

    @Override
    public Movimentodto getMovimentoById(int id) throws Exception {
        Movimento movimento = daoMov.getMovimentoById(id);
        return daMovimentoAMovimentodto(movimento);
    }

    @Override
    public List<Movimentodto> getAllMovimenti() throws Exception {
        List<Movimento> movimenti = daoMov.getAllMovimenti();
        List<Movimentodto> movimentidto = new ArrayList<>();
        for (Movimento movimento : movimenti) {
            Movimentodto movDto = daMovimentoAMovimentodto(movimento);
            movimentidto.add(movDto);
        }

        return movimentidto;
    }

    @Override
    public Movimentodto updateMovimento(Movimentodto movimentodto, int id) throws Exception {
        Movimento movimento = daoMov.getMovimentoById(movimentodto.getId());

        movimento.setTipo(movimentodto.getTipo());
        movimento.setDataOra(movimentodto.getDataOra());
        movimento.setDescrizione(movimentodto.getDescrizione());

        Movimento movAgg = daoMov.updateMovimento(movimento);
        return daMovimentoAMovimentodto(movAgg);

    }

    @Override
    public Movimento deleteMovimento(int id) throws Exception {
        return daoMov.deleteMovimento(id);
    }


    // ----------------------------- ORDINE
    @Override
    public Ordinedto inserisciOrdine(Ordinedto ordinedto) throws Exception {
        Ordine ordine = conversione.daOrdinedtoAOrdine(ordinedto);
        //Ordine ordineSalvato = daoOrd.insertOrdine(ordine);
        if (ordinedto.getProdottidtoId() == null || ordinedto.getProdottidtoId().isEmpty()) {
            throw new IllegalArgumentException ("Un ordine deve contenere almeno un prodotto.");
        }
        List<OrdineRefProdotto> orpList = new ArrayList<>();
        for (Integer prodottoId : ordinedto.getProdottidtoId()) {
            Prodotto prodotto = prodRepo.findById(prodottoId)
                    .orElseThrow(() -> new RuntimeException("Prodotto non trovato con id: " + prodottoId));

            OrdineRefProdottoId orpid = new OrdineRefProdottoId(ordine.getId(), prodotto.getId()); // ordineId lo gestisce JPA
            OrdineRefProdotto ordineRefProdotto = new OrdineRefProdotto(orpid, prodotto, ordine);
            orpList.add(ordineRefProdotto);

        }
        ordine.setProdotti(orpList);
        Ordine ordineAggiunto = daoOrd.insertOrdine(ordine);
        return daOrdineAOrdinedto(ordineAggiunto);
    }

    @Override
    public Ordinedto getOrdineById(int id) throws Exception {
        Ordine ordine = daoOrd.getOrdineById(id);
        return daOrdineAOrdinedto(ordine);
    }

    @Override
    public List<Ordinedto> getAllOrdine() throws Exception {
        List<Ordine> ordini = daoOrd.getAllOrdini();
        List<Ordinedto> ordinidto = new ArrayList<>();
        for (Ordine ordine : ordini) {
            Ordinedto ordDto = daOrdineAOrdinedto(ordine);
            ordinidto.add(ordDto);
        }

        return ordinidto;
    }

    @Override
    public Ordinedto updateOrdine(Ordinedto ordinedto, int id) throws Exception {
        Ordine ordine = daoOrd.getOrdineById(id);

        ordine.setQuantita(ordinedto.getQuantita());
        ordine.setDataOra(ordinedto.getDataOra());
        ordine.setPrezzoTotale(ordinedto.getPrezzoTotale());
        ordine.setSospeso(ordinedto.isSospeso());

        List<OrdineRefProdotto> nuoviProdotti = new ArrayList<>();
        for (Integer prodottoId : ordinedto.getProdottidtoId()) {
            Prodotto prodotto = prodRepo.findById(prodottoId)
                    .orElseThrow(() -> new Exception("Prodotto non trovato con ID: " + prodottoId));

            OrdineRefProdottoId orpId = new OrdineRefProdottoId(ordine.getId(), prodotto.getId());
            OrdineRefProdotto orp = new OrdineRefProdotto(orpId, prodotto, ordine);
            nuoviProdotti.add(orp);

        }

        ordine.setProdotti(nuoviProdotti);

        Ordine ordineAggiornato = daoOrd.updateOrdine(ordine);
        return daOrdineAOrdinedto(ordineAggiornato);

    }

    @Override
    public Ordinedto deleteOrdine(int id) throws Exception {
        Ordine ordine = daoOrd.deleteOrdine(id);
        return daOrdineAOrdinedto(ordine);

    }

    @Override
    public List<Ordinedto> getOrdinedtoByClienteId(int idCliente) throws Exception {
        List<Ordine> ordini = daoOrd.getOrdineByClienteId(idCliente);
        List<Ordinedto> ordinidto = new ArrayList<>();
        for (Ordine ordine : ordini) {
            Ordinedto ordinedto = daOrdineAOrdinedto(ordine);
            ordinidto.add(ordinedto);
        }
        return ordinidto;
    }


}
