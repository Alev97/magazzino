package com.magazzino.dto;

import jakarta.validation.constraints.NotBlank;

public class Clientedto {
    private int id;

    @NotBlank(message = "Il campo Nome non può essere vuoto!")
    private String nome;

    @NotBlank(message = "Il campo Cognome non può essere vuoto!")
    private String cognome;

    private String indirizzo;

    @NotBlank(message = "Il campo CF non può essere vuoto!")
    private String codiceFiscale;

    private String email;
    private String telefono;

    @NotBlank(message = "Il campo Numero Carta non può essere vuoto!")
    private String numeroCarta;
    private String partitaIva;

    public Clientedto(int id, String nome, String cognome, String indirizzo, String codiceFiscale, String email, String telefono, String numeroCarta, String partitaIva) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.codiceFiscale = codiceFiscale;
        this.email = email;
        this.telefono = telefono;
        this.numeroCarta = numeroCarta;
        this.partitaIva = partitaIva;

    }

    public Clientedto() {
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPartitaIva() {
        return partitaIva;
    }

    public void setPartitaIva(String partitaIva) {
        this.partitaIva = partitaIva;
    }

    public String getNumeroCarta() {
        return numeroCarta;
    }

    public void setNumeroCarta(String numeroCarta) {
        this.numeroCarta = numeroCarta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
