package com.magazzino.dto;

import jakarta.validation.constraints.NotBlank;

public class UnitaMisuradto {
    private int id;

    @NotBlank(message = "Il campo Descrizione non può essere vuoto!")
    private String descrizione;

    public UnitaMisuradto() {
    }

    public UnitaMisuradto(int id, String descrizione) {
        this.id = id;
        this.descrizione = descrizione;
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
}
