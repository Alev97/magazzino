package com.magazzino.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity(name = "movimento")
public class Movimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String tipo;
    private LocalDateTime dataOra;
    private String descrizione;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "ORDINE_ID", referencedColumnName = "id")
    private Ordine ordine;

    public Movimento(int id, String tipo, LocalDateTime dataOra, String descrizione, Ordine ordine) {
        this.descrizione = descrizione;
        this.dataOra = dataOra;
        this.tipo = tipo;
        this.id = id;
        this.ordine = ordine;
    }

    public Movimento() {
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

    public Ordine getOrdine() {
        return ordine;
    }

    public void setOrdine(Ordine ordine) {
        this.ordine = ordine;
    }
}
