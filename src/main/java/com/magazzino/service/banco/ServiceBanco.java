package com.magazzino.service.banco;

import com.magazzino.dto.Clientedto;
import com.magazzino.dto.Movimentodto;
import com.magazzino.dto.Ordinedto;
import com.magazzino.entity.Cliente;
import com.magazzino.entity.Movimento;
import com.magazzino.entity.Ordine;
import com.magazzino.entity.UnitaMisura;

import java.util.List;

public interface ServiceBanco {

    // ----------------------------- CLIENTE
    public Clientedto aggiungiCliente(Clientedto clientedto) throws Exception;
    public Clientedto getClienteById(int id) throws Exception;
    public List<Clientedto> getAllClienti() throws Exception;
    public Clientedto updateCliente(Clientedto clientedto, int id) throws Exception;
    public Cliente deleteClienteById(int id) throws Exception;

    // ---------------------------- MOVIMENTO
    public Movimentodto aggiungiMovimento(Movimentodto movimentodto) throws Exception;
    public Movimentodto getMovimentoById(int id) throws Exception;
    public List<Movimentodto> getAllMovimenti() throws Exception;
    public Movimentodto updateMovimento(Movimentodto movimento, int id) throws Exception;
    public Movimento deleteMovimento(int id) throws Exception;

    // -------------------------------- ORDINE
    public Ordinedto inserisciOrdine(Ordinedto ordinedto) throws Exception;
    public Ordinedto getOrdineById(int id) throws Exception;
    public List<Ordinedto> getAllOrdine() throws Exception;
    public Ordinedto updateOrdine(Ordinedto ordinedto, int id) throws Exception;
    public Ordinedto deleteOrdine(int id) throws Exception;
    public List<Ordinedto> getOrdinedtoByClienteId(int id) throws Exception;
}
