package com.wakafcorner.pro.BayarTagihan.PdamActivity.PdamKategoriActivity;


public class PdamKategoriModel {
    private String ktg_pdam_kode;
    private String ktg_pdam_nama;
    private String ktg_pdam_icon;
    private String ktg_pdam_urutan;
    private String ktg_pdam_keterangan;
    private String ktg_pdam_notasi;
    private String ktg_pdam_status;


    public PdamKategoriModel() {
    }

    public PdamKategoriModel(String ktg_pdam_kode,
                             String ktg_pdam_nama,
                             String ktg_pdam_icon,
                             String ktg_pdam_urutan,
                             String ktg_pdam_keterangan,
                             String ktg_pdam_notasi,
                             String ktg_pdam_status) {
        this.ktg_pdam_kode = ktg_pdam_kode;
        this.ktg_pdam_nama = ktg_pdam_nama;
        this.ktg_pdam_icon = ktg_pdam_icon;
        this.ktg_pdam_urutan = ktg_pdam_urutan;
        this.ktg_pdam_keterangan = ktg_pdam_keterangan;
        this.ktg_pdam_notasi = ktg_pdam_notasi;
        this.ktg_pdam_status = ktg_pdam_status;
    }

    public String getKtg_pdam_kode() {
        return ktg_pdam_kode;
    }

    public void setKtg_pdam_kode(String ktg_pdam_kode) {
        this.ktg_pdam_kode = ktg_pdam_kode;
    }

    public String getKtg_pdam_nama() {
        return ktg_pdam_nama;
    }

    public void setKtg_pdam_nama(String ktg_pdam_nama) {
        this.ktg_pdam_nama = ktg_pdam_nama;
    }

    public String getKtg_pdam_icon() {
        return ktg_pdam_icon;
    }

    public void setKtg_pdam_icon(String ktg_pdam_icon) {
        this.ktg_pdam_icon = ktg_pdam_icon;
    }

    public String getKtg_pdam_urutan() {
        return ktg_pdam_urutan;
    }

    public void setKtg_pdam_urutan(String ktg_pdam_urutan) {
        this.ktg_pdam_urutan = ktg_pdam_urutan;
    }


    public String getKtg_pdam_keterangan() {
        return ktg_pdam_keterangan;
    }

    public void setKtg_pdam_keterangan(String ktg_pdam_keterangan) {
        this.ktg_pdam_keterangan = ktg_pdam_keterangan;
    }

    public String getKtg_pdam_notasi() {
        return ktg_pdam_notasi;
    }

    public void setKtg_pdam_notasi(String ktg_pdam_notasi) {
        this.ktg_pdam_notasi = ktg_pdam_notasi;
    }

    public String getKtg_pdam_status() {
        return ktg_pdam_status;
    }

    public void setKtg_pdam_status(String ktg_pdam_status) {
        this.ktg_pdam_status = ktg_pdam_status;
    }

}
