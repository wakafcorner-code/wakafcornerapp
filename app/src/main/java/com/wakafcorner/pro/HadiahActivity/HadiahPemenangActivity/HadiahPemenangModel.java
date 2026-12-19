package com.wakafcorner.pro.HadiahActivity.HadiahPemenangActivity;


public class HadiahPemenangModel {
    private String nomor;
    private String mst_user_nama_lengkap;
    private String mst_user_nomor_hp;
    private String trx_hadiah_nama;
    private String trx_hadiah_harga;
    private String trx_hadiah_tanggal;


    public HadiahPemenangModel() {
    }

    public HadiahPemenangModel(String nomor,
                               String trx_hadiah_nama,
                               String trx_hadiah_harga,
                               String trx_hadiah_tanggal,
                               String mst_user_nama_lengkap,
                               String mst_user_nomor_hp) {
        this.nomor = nomor;
        this.trx_hadiah_nama = trx_hadiah_nama;
        this.trx_hadiah_harga = trx_hadiah_harga;
        this.trx_hadiah_tanggal = trx_hadiah_tanggal;
        this.mst_user_nama_lengkap = mst_user_nama_lengkap;
        this.mst_user_nomor_hp = mst_user_nomor_hp;
    }

    public String getNomor() {
        return nomor;
    }

    public void setNomor(String nomor) {
        this.nomor = nomor;
    }

    public String getMst_user_nama_lengkap() {
        return mst_user_nama_lengkap;
    }

    public void setMst_user_nama_lengkap(String mst_user_nama_lengkap) {
        this.mst_user_nama_lengkap = mst_user_nama_lengkap;
    }

    public String getMst_user_nomor_hp() {
        return mst_user_nomor_hp;
    }

    public void setMst_user_nomor_hp(String mst_user_nomor_hp) {
        this.mst_user_nomor_hp = mst_user_nomor_hp;
    }

    public String getTrx_hadiah_nama() {
        return trx_hadiah_nama;
    }

    public void setTrx_hadiah_nama(String trx_hadiah_nama) {
        this.trx_hadiah_nama = trx_hadiah_nama;
    }

    public String getTrx_hadiah_harga() {
        return trx_hadiah_harga;
    }

    public void setTrx_hadiah_harga(String trx_hadiah_harga) {
        this.trx_hadiah_harga = trx_hadiah_harga;
    }

    public String getTrx_hadiah_tanggal() {
        return trx_hadiah_tanggal;
    }

    public void setTrx_hadiah_tanggal(String trx_hadiah_tanggal) {
        this.trx_hadiah_tanggal = trx_hadiah_tanggal;
    }

}
