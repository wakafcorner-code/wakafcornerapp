package com.wakafcorner.pro.PoinActivity;


public class PoinModel {
    private String trx_poin_nama;
    private String trx_poin_keterangan;
    private String trx_poin_jumlah;
    private String trx_poin_tanggal;


    public PoinModel() {
    }

    public PoinModel(String trx_poin_nama,
                     String trx_poin_keterangan,
                     String trx_poin_jumlah,
                     String trx_poin_tanggal) {
        this.trx_poin_nama = trx_poin_nama;
        this.trx_poin_keterangan = trx_poin_keterangan;
        this.trx_poin_jumlah = trx_poin_jumlah;
        this.trx_poin_tanggal = trx_poin_tanggal;
    }


    public String getTrx_poin_nama() {
        return trx_poin_nama;
    }

    public void setTrx_poin_nama(String trx_poin_nama) {
        this.trx_poin_nama = trx_poin_nama;
    }

    public String getTrx_poin_keterangan() {
        return trx_poin_keterangan;
    }

    public void setTrx_poin_keterangan(String trx_poin_keterangan) {
        this.trx_poin_keterangan = trx_poin_keterangan;
    }

    public String getTrx_poin_jumlah() {
        return trx_poin_jumlah;
    }

    public void setTrx_poin_jumlah(String trx_poin_jumlah) {
        this.trx_poin_jumlah = trx_poin_jumlah;
    }

    public String getTrx_poin_tanggal() {
        return trx_poin_tanggal;
    }

    public void setTrx_poin_tanggal(String trx_poin_tanggal) {
        this.trx_poin_tanggal = trx_poin_tanggal;
    }

}
