package com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukKategoriSection;


public class ProdukKategoriListModel {
    private String ktg_produk_kode;
    private String ktg_produk_nama;
    private String ktg_produk_icon;
    private String ktg_produk_keterangan;
    private String ktg_produk_status;


    public ProdukKategoriListModel() {
    }

    public ProdukKategoriListModel(String ktg_produk_kode,
                                   String ktg_produk_nama,
                                   String ktg_produk_icon,
                                   String ktg_produk_keterangan,
                                   String ktg_produk_status) {
        this.ktg_produk_kode = ktg_produk_kode;
        this.ktg_produk_nama = ktg_produk_nama;
        this.ktg_produk_icon = ktg_produk_icon;
        this.ktg_produk_keterangan = ktg_produk_keterangan;
        this.ktg_produk_status = ktg_produk_status;
    }

    public String getKtg_produk_kode() {
        return ktg_produk_kode;
    }

    public void setKtg_produk_kode(String ktg_produk_kode) {
        this.ktg_produk_kode = ktg_produk_kode;
    }

    public String getKtg_produk_nama() {
        return ktg_produk_nama;
    }

    public void setKtg_produk_nama(String ktg_produk_nama) {
        this.ktg_produk_nama = ktg_produk_nama;
    }

    public String getKtg_produk_icon() {
        return ktg_produk_icon;
    }

    public void setKtg_produk_icon(String ktg_produk_icon) {
        this.ktg_produk_icon = ktg_produk_icon;
    }

    public String getKtg_produk_keterangan() {
        return ktg_produk_keterangan;
    }

    public void setKtg_produk_keterangan(String ktg_produk_keterangan) {
        this.ktg_produk_keterangan = ktg_produk_keterangan;
    }

    public String getKtg_produk_status() {
        return ktg_produk_status;
    }

    public void setKtg_produk_status(String ktg_produk_status) {
        this.ktg_produk_status = ktg_produk_status;
    }
}
