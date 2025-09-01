package com.magazzino.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class Movimentodto {
    private int id;

    @NotBlank(message = "Il campo Tipo non può essere vuoto!")
    private String tipo;

    @NotNull(message = "Il campo DataOra non può essere vuoto!")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataOra;

    @NotBlank(message = "Il campo Descrizione non può essere vuoto!")
    private String descrizione;

    @Min(value = 1, message = "L'ID dell'ordine deve essere maggiore di zero")
    private int ordinedtoId;

    public Movimentodto(int id, String tipo, LocalDateTime dataOra, String descrizione, int ordinedtoId) {
        this.descrizione = descrizione;
        this.dataOra = dataOra;
        this.tipo = tipo;
        this.id = id;
        this.ordinedtoId = ordinedtoId;
    }

    public Movimentodto() {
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

    public LocalDateTime getDataOra() {
        return dataOra;
    }

    public void setDataOra(LocalDateTime dataOra) {
        this.dataOra = dataOra;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getOrdinedtoId() {
        return ordinedtoId;
    }

    public void setOrdinedtoId(int ordinedtoId) {
        this.ordinedtoId = ordinedtoId;
    }
}
