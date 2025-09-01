package com.magazzino.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;
import java.util.List;

public class Ordinedto {
    private int id;

    @Min(value = 1, message = "La quantità deve essere almeno 1")
    private int quantita;

    @NotNull(message = "La data e ora è obbligatoria")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataOra;

    private boolean sospeso;

    @Positive(message = "Il prezzo totale non può essere negativo")
    private double prezzoTotale;

    @NotNull(message = "L'ID del cliente è obbligatorio")
    @Min(value = 1, message = "L'ID del cliente deve essere maggiore di zero")
    private Integer clientedtoId;

    @NotEmpty(message = "È necessario inserire almeno un prodotto")
    private List<Integer> prodottidtoId;

    public Ordinedto(int id, int quantita, LocalDateTime dataOra, double prezzoTotale, boolean sospeso, Integer clientedtoId, List<Integer> prodottidtoId) {
        this.id = id;
        this.sospeso = sospeso;
        this.dataOra = dataOra;
        this.quantita = quantita;
        this.prezzoTotale = prezzoTotale;
        this.clientedtoId = clientedtoId;
        this.prodottidtoId = prodottidtoId;
    }

    public Ordinedto() {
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

    public Integer getClientedtoId() {
        return clientedtoId;
    }

    public void setClientedtoId(Integer clientedtoId) {
        this.clientedtoId = clientedtoId;
    }


    public List<Integer> getProdottidtoId() {
        return prodottidtoId;
    }

    public void setProdottidtoId(List<Integer> prodottidtoId) {
        this.prodottidtoId = prodottidtoId;
    }
}
