package com.magazzino.entity;

import jakarta.persistence.*;

@Entity(name = "sottocategoria")
public class Sottocategoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nome;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "CATEGORIA_ID", referencedColumnName = "id")
    private Categoria categoria;

    public Sottocategoria(int id, String nome,  Categoria categoria) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
    }

    public Sottocategoria() {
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

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria() {
        this.categoria = categoria;
    }
}
