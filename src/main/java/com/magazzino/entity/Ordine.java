package com.magazzino.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "ordine")
public class Ordine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int quantita;
    private LocalDateTime dataOra;
    private boolean sospeso;
    private double prezzoTotale;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "CLIENTE_ID", referencedColumnName = "id")
    private Cliente cliente;

    @OneToMany(mappedBy = "ordine", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    private List<OrdineRefProdotto> prodotti = new ArrayList<>();


    public Ordine(int id, int quantita, LocalDateTime dataOra, double prezzoTotale, boolean sospeso, Cliente cliente) {
        this.id = id;
        this.sospeso = sospeso;
        this.dataOra = dataOra;
        this.quantita = quantita;
        this.prezzoTotale = prezzoTotale;
        this.cliente = cliente;
    }

    public Ordine() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isSospeso() {
        return sospeso;
    }

    public void setSospeso(boolean sospeso) {
        this.sospeso = sospeso;
    }

    public LocalDateTime getDataOra() {
        return dataOra;
    }

    public void setDataOra(LocalDateTime dataOra) {
        this.dataOra = dataOra;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public double getPrezzoTotale() {
        return prezzoTotale;
    }

    public void setPrezzoTotale(double prezzoTotale) {
        this.prezzoTotale = prezzoTotale;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public List<OrdineRefProdotto> getProdotti() {
        return prodotti;
    }

    public void setProdotti(List<OrdineRefProdotto> prodotti) {
        this.prodotti = prodotti;
    }
}
