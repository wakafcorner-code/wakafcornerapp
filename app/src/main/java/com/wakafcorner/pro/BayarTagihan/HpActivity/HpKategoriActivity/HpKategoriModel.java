package com.wakafcorner.pro.BayarTagihan.HpActivity.HpKategoriActivity;


public class HpKategoriModel {
    private String ktg_hp_kode;
    private String ktg_hp_nama;
    private String ktg_hp_icon;
    private String ktg_hp_urutan;
    private String ktg_hp_keterangan;
    private String ktg_hp_notasi;
    private String ktg_hp_status;



    public HpKategoriModel() {
    }

    public HpKategoriModel(String ktg_hp_kode,
                           String ktg_hp_nama,
                           String ktg_hp_icon,
                           String ktg_hp_urutan,
                           String ktg_hp_keterangan,
                           String ktg_hp_notasi,
                           String ktg_hp_status) {
        this.ktg_hp_kode = ktg_hp_kode;
        this.ktg_hp_nama = ktg_hp_nama;
        this.ktg_hp_icon = ktg_hp_icon;
        this.ktg_hp_urutan = ktg_hp_urutan;
        this.ktg_hp_keterangan = ktg_hp_keterangan;
        this.ktg_hp_notasi = ktg_hp_notasi;
        this.ktg_hp_status = ktg_hp_status;
    }

    public String getKtg_hp_kode() {
        return ktg_hp_kode;
    }
    public void setKtg_hp_kode(String ktg_hp_kode) {
        this.ktg_hp_kode = ktg_hp_kode;
    }

    public String getKtg_hp_nama() {
        return ktg_hp_nama;
    }
    public void setKtg_hp_nama(String ktg_hp_nama) {
        this.ktg_hp_nama = ktg_hp_nama;
    }

    public String getKtg_hp_icon() {
        return ktg_hp_icon;
    }
    public void setKtg_hp_icon(String ktg_hp_icon) {
        this.ktg_hp_icon = ktg_hp_icon;
    }

    public String getKtg_hp_urutan() {
        return ktg_hp_urutan;
    }
    public void setKtg_hp_urutan(String ktg_hp_urutan) {
        this.ktg_hp_urutan = ktg_hp_urutan;
    }


    public String getKtg_hp_keterangan() {return ktg_hp_keterangan;}
    public void setKtg_hp_keterangan(String ktg_hp_keterangan) {
        this.ktg_hp_keterangan = ktg_hp_keterangan;
    }

    public String getKtg_hp_notasi() {return ktg_hp_notasi;}
    public void setKtg_hp_notasi(String ktg_hp_notasi) {
        this.ktg_hp_notasi = ktg_hp_notasi;
    }

    public String getKtg_hp_status() {return ktg_hp_status;}
    public void setKtg_hp_status(String ktg_hp_status) {
        this.ktg_hp_status = ktg_hp_status;
    }

}
