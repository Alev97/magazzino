package com.magazzino.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class Sottocategoriadto {

    private int id;

    @NotBlank(message = "Il campo Nome non può essere vuoto!")
    private String nome;

    @Positive(message = "L'ID della categoria deve essere positivo")
    private int categoria_id;

    public Sottocategoriadto(int id, String nome, int categoria_id) {
        this.id = id;
        this.nome = nome;
        this.categoria_id = categoria_id;
    }

    public Sottocategoriadto() {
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

    public int getCategoria_id() {
        return categoria_id;
    }

    public void setCategoria_id(int categoria_id) {
        this.categoria_id = categoria_id;
    }
}
