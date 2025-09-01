package com.magazzino.dto;

import jakarta.validation.constraints.Positive;

public class OrdineRefProdottodto {

    @Positive(message = "L'ID del prodotto deve essere positivo")
    private int prodottoId;

    @Positive(message = "L'ID dell'ordine deve essere positivo")
    private int ordineId;

    public OrdineRefProdottodto() {
    }

    public OrdineRefProdottodto(int ordineId, int prodottoId) {
        this.ordineId = ordineId;
        this.prodottoId = prodottoId;
    }

    public int getOrdineId() {
        return ordineId;
    }

    public void setOrdineId(int ordineId) {
        this.ordineId = ordineId;
    }

    public int getProdottoId() {
        return prodottoId;
    }

    public void setProdottoId(int prodottoId) {
        this.prodottoId = prodottoId;
    }
}
