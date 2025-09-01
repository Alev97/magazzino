package com.magazzino.entity;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;


@Embeddable
public class OrdineRefProdottoId implements Serializable {

    private Integer ordineId;
    private Integer prodottoId;

    public OrdineRefProdottoId() {
    }

    public OrdineRefProdottoId(Integer ordineId, Integer prodottoId) {
        this.ordineId = ordineId;
        this.prodottoId = prodottoId;
    }


    public Integer getOrdineId() {
        return ordineId;
    }

    public void setOrdineId(Integer ordineId) {
        this.ordineId = ordineId;
    }

    public Integer getProdottoId() {
        return prodottoId;
    }

    public void setProdottoId(Integer prodottoId) {
        this.prodottoId = prodottoId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrdineRefProdottoId)) return false;
        OrdineRefProdottoId that = (OrdineRefProdottoId) o;
        return Objects.equals(ordineId, that.ordineId) &&
                Objects.equals(prodottoId, that.prodottoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ordineId, prodottoId);
    }

    @Override
    public String toString() {
        return "ordineId=" + ordineId +
                ", prodottoId=" + prodottoId;
    }
}
