package com.magazzino.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class Prodottodto {
    private int id;

    @NotBlank(message = "Il campo Nome non può essere vuoto!")
    private String nome;

    @Positive(message = "Il prezzo del prodotto deve essere positivo")
    private double prezzo;

    @NotBlank(message = "Il campo Descrizione non può essere vuoto!")
    private String descrizione;

    @Positive(message = "La quantità del prodotto deve essere positivo")
    private int quantita;

    @Positive(message = "L'ID dell'unità di misura deve essere positivo")
    private int unitamisuraId;

    @Positive(message = "L'ID della sottocategoria deve essere positivo")
    private int sottocategoriaId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // non devo scriverlo nell'input, sarà visibile solo nel get
    private boolean disponibilita;

    public Prodottodto(int id, String nome, double prezzo, String descrizione, int quantita, boolean disponibilita, int unitamisuraId, int sottocategoriaId) {
        this.id = id;
        this.nome = nome;
        this.prezzo = prezzo;
        this.descrizione = descrizione;
        this.quantita = quantita;
        this.disponibilita = disponibilita;
        this.unitamisuraId = unitamisuraId;
        this.sottocategoriaId = sottocategoriaId;
    }

    public Prodottodto() {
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

    public int getSottocategoriaId() {
        return sottocategoriaId;
    }

    public void setSottocategoriaId(int sottocategoriaId) {
        this.sottocategoriaId = sottocategoriaId;
    }

    public int getUnitamisuraId() {
        return unitamisuraId;
    }

    public void setUnitamisuraId(int unitamisuraId) {
        this.unitamisuraId = unitamisuraId;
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
}
