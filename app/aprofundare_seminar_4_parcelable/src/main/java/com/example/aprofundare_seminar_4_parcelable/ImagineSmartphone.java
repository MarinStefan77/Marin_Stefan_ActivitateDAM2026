package com.example.aprofundare_seminar_4_parcelable;

import android.graphics.Bitmap;
import android.telephony.mbms.StreamingServiceInfo;

public class ImagineSmartphone {
    private String descriere;
    private String urlImagine;
    private Bitmap imagine;

    public ImagineSmartphone(String descriere, String urlImagine) {
        this.descriere = descriere;
        this.urlImagine = urlImagine;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public String getUrlImagine() {
        return urlImagine;
    }

    public void setUrlImagine(String urlImagine) {
        this.urlImagine = urlImagine;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public void setImagine(Bitmap imagine) {
        this.imagine = imagine;
    }
}
