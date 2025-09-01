package com.magazzino.entity;

import jakarta.persistence.*;


@Entity(name = "ordinerefprodotto")
public class OrdineRefProdotto {

    // classe fatta perchè la moltiplicità tra ordine e prodotto ManyToMany

    @EmbeddedId
    private OrdineRefProdottoId id;

    @ManyToOne
    @MapsId("ordineId")
    @JoinColumn(name = "ORDINE_ID")
    private Ordine ordine;

    @ManyToOne
    @MapsId("prodottoId")
    @JoinColumn(name = "PRODOTTO_ID")
    private Prodotto prodotto;

    public OrdineRefProdotto() {
    }

    public OrdineRefProdotto(OrdineRefProdottoId id, Prodotto prodotto, Ordine ordine) {
        this.id = id;
        this.prodotto = prodotto;
        this.ordine = ordine;
    }

    public OrdineRefProdottoId getId() {
        return id;
    }

    public void setId(OrdineRefProdottoId id) {
        this.id = id;
    }

    public Prodotto getProdotto() {
        return prodotto;
    }

    public void setProdotto(Prodotto prodotto) {
        this.prodotto = prodotto;
    }

    public Ordine getOrdine() {
        return ordine;
    }

    public void setOrdine(Ordine ordine) {
        this.ordine = ordine;
    }
}
