package com.wakafcorner.pro.BayarTagihan.MultifinanceActivity.MultifinanceKategoriActivity;


public class MultifinanceKategoriModel {
    private String ktg_multifinance_kode;
    private String ktg_multifinance_nama;
    private String ktg_multifinance_icon;
    private String ktg_multifinance_urutan;
    private String ktg_multifinance_keterangan;
    private String ktg_multifinance_notasi;
    private String ktg_multifinance_status;



    public MultifinanceKategoriModel() {
    }

    public MultifinanceKategoriModel(String ktg_multifinance_kode,
                                     String ktg_multifinance_nama,
                                     String ktg_multifinance_icon,
                                     String ktg_multifinance_urutan,
                                     String ktg_multifinance_keterangan,
                                     String ktg_multifinance_notasi,
                                     String ktg_multifinance_status) {
        this.ktg_multifinance_kode = ktg_multifinance_kode;
        this.ktg_multifinance_nama = ktg_multifinance_nama;
        this.ktg_multifinance_icon = ktg_multifinance_icon;
        this.ktg_multifinance_urutan = ktg_multifinance_urutan;
        this.ktg_multifinance_keterangan = ktg_multifinance_keterangan;
        this.ktg_multifinance_notasi = ktg_multifinance_notasi;
        this.ktg_multifinance_status = ktg_multifinance_status;
    }

    public String getKtg_multifinance_kode() {
        return ktg_multifinance_kode;
    }
    public void setKtg_multifinance_kode(String ktg_multifinance_kode) {
        this.ktg_multifinance_kode = ktg_multifinance_kode;
    }

    public String getKtg_multifinance_nama() {
        return ktg_multifinance_nama;
    }
    public void setKtg_multifinance_nama(String ktg_multifinance_nama) {
        this.ktg_multifinance_nama = ktg_multifinance_nama;
    }

    public String getKtg_multifinance_icon() {
        return ktg_multifinance_icon;
    }
    public void setKtg_multifinance_icon(String ktg_multifinance_icon) {
        this.ktg_multifinance_icon = ktg_multifinance_icon;
    }

    public String getKtg_multifinance_urutan() {
        return ktg_multifinance_urutan;
    }
    public void setKtg_multifinance_urutan(String ktg_multifinance_urutan) {
        this.ktg_multifinance_urutan = ktg_multifinance_urutan;
    }


    public String getKtg_multifinance_keterangan() {return ktg_multifinance_keterangan;}
    public void setKtg_multifinance_keterangan(String ktg_multifinance_keterangan) {
        this.ktg_multifinance_keterangan = ktg_multifinance_keterangan;
    }

    public String getKtg_multifinance_notasi() {return ktg_multifinance_notasi;}
    public void setKtg_multifinance_notasi(String ktg_multifinance_notasi) {
        this.ktg_multifinance_notasi = ktg_multifinance_notasi;
    }

    public String getKtg_multifinance_status() {return ktg_multifinance_status;}
    public void setKtg_multifinance_status(String ktg_multifinance_status) {
        this.ktg_multifinance_status = ktg_multifinance_status;
    }

}
