package com.magazzino.dao;

import com.magazzino.entity.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.magazzino.repository.ClienteRepository;

import java.util.List;

@Component
public class DaoCliente {

    @Autowired
    private ClienteRepository clienteRepo;

    // INSERT
    public Cliente insertCliente(Cliente cliente) throws Exception {
        try {
            return clienteRepo.save(cliente);
        }
        catch (Exception e) {
            throw new Exception("Inserimento cliente fallito!"+ e.getMessage());
        }
    }

    // GET BY ID
    public Cliente getClienteById(int idCliente) throws Exception {
        try {
            return clienteRepo.findById(idCliente).get();
        }
        catch (Exception e) {
            throw new Exception("Recupero cliente da id fallito!" +  e.getMessage());
        }
    }

    // UPDATE
    public Cliente updateCliente(Cliente cliente) throws Exception {
        try {
            if(clienteRepo.existsById(cliente.getId())) {
                return clienteRepo.save(cliente);
            }
            else {
                throw new Exception("Recupero prodotto da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Modifica del prodotto fallita!" +   e.getMessage());
        }
    }

    // DELETE
    public Cliente deleteCliente(int idCliente) throws Exception {
        try {
            if(clienteRepo.existsById(idCliente)) {
                Cliente cliente = clienteRepo.findById(idCliente).get();
                clienteRepo.deleteById(idCliente);
                return cliente;
            }
            else {
                throw new Exception("Recupero cliente da id fallito!");
            }
        }
        catch (Exception e) {
            throw new Exception("Eliminazione del cliente fallita!" +   e.getMessage());
        }
    }

    // GET ALL
    public List<Cliente> getAllClienti() throws Exception {
        try {
            return clienteRepo.findAll();
        }
        catch (Exception e) {
            throw new Exception("Recupero di tutti i clienti fallito!" +   e.getMessage());
        }
    }
}
