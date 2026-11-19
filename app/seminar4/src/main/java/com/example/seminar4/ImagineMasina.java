package com.example.seminar4;

import android.graphics.Bitmap;

public class ImagineMasina {
    private String descriereImagine;
    private Bitmap imagine;
    private String linkPagina;

    public ImagineMasina(String descriereImagine, Bitmap imagine, String linkPagina) {
        this.descriereImagine = descriereImagine;
        this.imagine = imagine;
        this.linkPagina = linkPagina;
    }

    public String getDescriereImagine() {
        return descriereImagine;
    }

    public void setDescriereImagine(String descriereImagine) {
        this.descriereImagine = descriereImagine;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public void setImagine(Bitmap imagine) {
        this.imagine = imagine;
    }

    public String getLinkPagina() {
        return linkPagina;
    }

    public void setLinkPagina(String linkPagina) {
        this.linkPagina = linkPagina;
    }
}
