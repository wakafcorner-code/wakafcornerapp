package com.wakafcorner.pro.BayarTagihan.TvActivity.TvKategoriActivity;


public class TvKategoriModel {
    private String ktg_tv_kode;
    private String ktg_tv_nama;
    private String ktg_tv_icon;
    private String ktg_tv_urutan;
    private String ktg_tv_keterangan;
    private String ktg_tv_notasi;
    private String ktg_tv_status;



    public TvKategoriModel() {
    }

    public TvKategoriModel(String ktg_tv_kode,
                           String ktg_tv_nama,
                           String ktg_tv_icon,
                           String ktg_tv_urutan,
                           String ktg_tv_keterangan,
                           String ktg_tv_notasi,
                           String ktg_tv_status) {
        this.ktg_tv_kode = ktg_tv_kode;
        this.ktg_tv_nama = ktg_tv_nama;
        this.ktg_tv_icon = ktg_tv_icon;
        this.ktg_tv_urutan = ktg_tv_urutan;
        this.ktg_tv_keterangan = ktg_tv_keterangan;
        this.ktg_tv_notasi = ktg_tv_notasi;
        this.ktg_tv_status = ktg_tv_status;
    }

    public String getKtg_tv_kode() {
        return ktg_tv_kode;
    }
    public void setKtg_tv_kode(String ktg_tv_kode) {
        this.ktg_tv_kode = ktg_tv_kode;
    }

    public String getKtg_tv_nama() {
        return ktg_tv_nama;
    }
    public void setKtg_tv_nama(String ktg_tv_nama) {
        this.ktg_tv_nama = ktg_tv_nama;
    }

    public String getKtg_tv_icon() {
        return ktg_tv_icon;
    }
    public void setKtg_tv_icon(String ktg_tv_icon) {
        this.ktg_tv_icon = ktg_tv_icon;
    }

    public String getKtg_tv_urutan() {
        return ktg_tv_urutan;
    }
    public void setKtg_tv_urutan(String ktg_tv_urutan) {
        this.ktg_tv_urutan = ktg_tv_urutan;
    }


    public String getKtg_tv_keterangan() {return ktg_tv_keterangan;}
    public void setKtg_tv_keterangan(String ktg_tv_keterangan) {
        this.ktg_tv_keterangan = ktg_tv_keterangan;
    }

    public String getKtg_tv_notasi() {return ktg_tv_notasi;}
    public void setKtg_tv_notasi(String ktg_tv_notasi) {
        this.ktg_tv_notasi = ktg_tv_notasi;
    }

    public String getKtg_tv_status() {return ktg_tv_status;}
    public void setKtg_tv_status(String ktg_tv_status) {
        this.ktg_tv_status = ktg_tv_status;
    }

}
