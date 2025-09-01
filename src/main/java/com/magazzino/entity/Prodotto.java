package com.magazzino.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity(name = "prodotto")
public class Prodotto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nome;
    private double prezzo;
    private String descrizione;
    private int quantita;
    private boolean disponibilita;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "UNITAMISURA_ID", referencedColumnName = "id")
    private UnitaMisura unitaMisura;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "SOTTOCATEGORIA_ID", referencedColumnName = "id")
    private Sottocategoria sottocategoria;

    @OneToMany(mappedBy = "prodotto", cascade = CascadeType.ALL)
    private List<OrdineRefProdotto> ordini = new ArrayList<>();

    public Prodotto(int id, String nome, double prezzo, String descrizione, int quantita, boolean disponibilita, UnitaMisura unitaMisura, Sottocategoria sottocategoria) {
        this.id = id;
        this.nome = nome;
        this.prezzo = prezzo;
        this.descrizione = descrizione;
        this.quantita = quantita;
        this.disponibilita = disponibilita;
        this.unitaMisura = unitaMisura;
        this.sottocategoria = sottocategoria;
    }

    public Prodotto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public UnitaMisura getUnitaMisura() {
        return unitaMisura;
    }

    public void setUnitaMisura(UnitaMisura unitaMisura) {

        this.unitaMisura = unitaMisura;
    }

    public Sottocategoria getSottocategoria() {
        return sottocategoria;
    }

    public void setSottocategoria(Sottocategoria sottocategoria) {
        this.sottocategoria = sottocategoria;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public boolean isDisponibilita() {
        return disponibilita;
    }

    public void setDisponibilita(boolean disponibilita) {
        this.disponibilita = disponibilita;
    }

    public List<OrdineRefProdotto> getOrdini() {
        return ordini;
    }

    public void setOrdini(List<OrdineRefProdotto> ordini) {
        this.ordini = ordini;
    }
}
