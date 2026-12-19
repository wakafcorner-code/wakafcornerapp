package com.wakafcorner.pro.MenuActivity.BonusActivity.BonusPilihan;


public class BonusPilihanModel {
    private String mst_bonus_kode;
    private String mst_bonus_nama;
    private String mst_bonus_poin;
    private String mst_bonus_admin;
    private String mst_bonus_harga;
    private String mst_bonus_total;
    private String mst_bonus_keterangan;
    private String mst_bonus_notasi;
    private String mst_bonus_status;


    public BonusPilihanModel() {
    }

    public BonusPilihanModel(String mst_bonus_kode,
                             String mst_bonus_nama,
                             String mst_bonus_poin,
                             String mst_bonus_admin,
                             String mst_bonus_harga,
                             String mst_bonus_total,
                             String mst_bonus_keterangan,
                             String mst_bonus_notasi,
                             String mst_bonus_status) {
        this.mst_bonus_kode = mst_bonus_kode;
        this.mst_bonus_nama = mst_bonus_nama;
        this.mst_bonus_poin = mst_bonus_poin;
        this.mst_bonus_admin = mst_bonus_admin;
        this.mst_bonus_harga = mst_bonus_harga;
        this.mst_bonus_total = mst_bonus_total;
        this.mst_bonus_keterangan = mst_bonus_keterangan;
        this.mst_bonus_notasi = mst_bonus_notasi;
        this.mst_bonus_status = mst_bonus_status;
    }

    public String getMst_bonus_kode() {
        return mst_bonus_kode;
    }
    public void setMst_bonus_kode(String mst_bonus_kode) {
        this.mst_bonus_kode = mst_bonus_kode;
    }

    public String getMst_bonus_nama() {
        return mst_bonus_nama;
    }
    public void setMst_bonus_nama(String mst_bonus_nama) {
        this.mst_bonus_nama = mst_bonus_nama;
    }

    public String getMst_bonus_poin() {
        return mst_bonus_poin;
    }
    public void setMst_bonus_poin(String mst_bonus_poin) {
        this.mst_bonus_poin = mst_bonus_poin;
    }

    public String getMst_bonus_admin() {
        return mst_bonus_admin;
    }
    public void setMst_bonus_admin(String mst_bonus_admin) {
        this.mst_bonus_admin = mst_bonus_admin;
    }


    public String getMst_bonus_harga() {return mst_bonus_harga;}
    public void setMst_bonus_harga(String mst_bonus_harga) {
        this.mst_bonus_harga = mst_bonus_harga;
    }

    public String getMst_bonus_total() {return mst_bonus_total;}
    public void setMst_bonus_total(String mst_bonus_total) {
        this.mst_bonus_total = mst_bonus_total;
    }

    public String getMst_bonus_keterangan() {return mst_bonus_keterangan;}
    public void setMst_bonus_keterangan(String mst_bonus_keterangan) {
        this.mst_bonus_keterangan = mst_bonus_keterangan;
    }

    public String getMst_bonus_notasi() {return mst_bonus_notasi;}
    public void setMst_bonus_notasi(String mst_bonus_notasi) {
        this.mst_bonus_notasi = mst_bonus_notasi;
    }

    public String getMst_bonus_status() {return mst_bonus_status;}
    public void setMst_bonus_status(String mst_bonus_status) {
        this.mst_bonus_status = mst_bonus_status;
    }

}
