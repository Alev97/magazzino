package com.magazzino.dto;

import jakarta.validation.constraints.NotNull;

public class Categoriadto {
    private int id;

    @NotNull(message = "Il campo Nome non può essere vuoto!")
    private String nome;

    public Categoriadto(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Categoriadto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
