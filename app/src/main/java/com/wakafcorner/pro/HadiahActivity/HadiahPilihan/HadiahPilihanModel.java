package com.wakafcorner.pro.HadiahActivity.HadiahPilihan;


public class HadiahPilihanModel {
    private String mst_hadiah_kode;
    private String mst_hadiah_nama;
    private String mst_hadiah_jenis;
    private String mst_hadiah_harga;
    private String mst_hadiah_sisa;
    private String mst_hadiah_periode;
    private String mst_hadiah_foto;
    private String mst_hadiah_keterangan;
    private String mst_hadiah_status;


    public HadiahPilihanModel() {
    }

    public HadiahPilihanModel(String mst_hadiah_kode,
                              String mst_hadiah_nama,
                              String mst_hadiah_jenis,
                              String mst_hadiah_harga,
                              String mst_hadiah_sisa,
                              String mst_hadiah_periode,
                              String mst_hadiah_foto,
                              String mst_hadiah_keterangan,
                              String mst_hadiah_status) {
        this.mst_hadiah_kode = mst_hadiah_kode;
        this.mst_hadiah_nama = mst_hadiah_nama;
        this.mst_hadiah_jenis = mst_hadiah_jenis;
        this.mst_hadiah_harga = mst_hadiah_harga;
        this.mst_hadiah_sisa = mst_hadiah_sisa;
        this.mst_hadiah_periode = mst_hadiah_periode;
        this.mst_hadiah_foto = mst_hadiah_foto;
        this.mst_hadiah_keterangan = mst_hadiah_keterangan;
        this.mst_hadiah_status = mst_hadiah_status;
    }


    public String getMst_hadiah_kode() {
        return mst_hadiah_kode;
    }

    public void setMst_hadiah_kode(String mst_hadiah_kode) {
        this.mst_hadiah_kode = mst_hadiah_kode;
    }

    public String getMst_hadiah_nama() {
        return mst_hadiah_nama;
    }

    public void setMst_hadiah_nama(String mst_hadiah_nama) {
        this.mst_hadiah_nama = mst_hadiah_nama;
    }

    public String getMst_hadiah_jenis() {
        return mst_hadiah_jenis;
    }

    public void setMst_hadiah_jenis(String mst_hadiah_jenis) {
        this.mst_hadiah_jenis = mst_hadiah_jenis;
    }

    public String getMst_hadiah_harga() {
        return mst_hadiah_harga;
    }

    public void setMst_hadiah_harga(String mst_hadiah_harga) {
        this.mst_hadiah_harga = mst_hadiah_harga;
    }

    public String getMst_hadiah_sisa() {
        return mst_hadiah_sisa;
    }

    public void setMst_hadiah_sisa(String mst_hadiah_sisa) {
        this.mst_hadiah_sisa = mst_hadiah_sisa;
    }

    public String getMst_hadiah_periode() {
        return mst_hadiah_periode;
    }

    public void setMst_hadiah_periode(String mst_hadiah_periode) {
        this.mst_hadiah_periode = mst_hadiah_periode;
    }

    public String getMst_hadiah_foto() {
        return mst_hadiah_foto;
    }

    public void setMst_hadiah_foto(String mst_hadiah_foto) {
        this.mst_hadiah_foto = mst_hadiah_foto;
    }

    public String getMst_hadiah_keterangan() {
        return mst_hadiah_keterangan;
    }

    public void setMst_hadiah_keterangan(String mst_hadiah_keterangan) {
        this.mst_hadiah_keterangan = mst_hadiah_keterangan;
    }

    public String getMst_hadiah_status() {
        return mst_hadiah_status;
    }

    public void setMst_hadiah_status(String mst_hadiah_periode) {
        this.mst_hadiah_status = mst_hadiah_status;
    }

}
