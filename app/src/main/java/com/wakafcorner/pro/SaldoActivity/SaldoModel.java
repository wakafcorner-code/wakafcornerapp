package com.wakafcorner.pro.SaldoActivity;

public class SaldoModel {
    private String trx_mutasi_tipe;
    private String trx_mutasi_keterangan;
    private String trx_mutasi_harga;
    private String trx_mutasi_saldo;
    private String trx_mutasi_tanggal;


    public SaldoModel() {
    }

    public SaldoModel(String trx_mutasi_tipe,
                     String trx_mutasi_keterangan,
                     String trx_mutasi_harga,
                     String trx_mutasi_saldo,
                     String trx_mutasi_tanggal) {
        this.trx_mutasi_tipe = trx_mutasi_tipe;
        this.trx_mutasi_keterangan = trx_mutasi_keterangan;
        this.trx_mutasi_harga = trx_mutasi_harga;
        this.trx_mutasi_saldo = trx_mutasi_saldo;
        this.trx_mutasi_tanggal = trx_mutasi_tanggal;
    }


    public String getTrx_mutasi_tipe() {
        return trx_mutasi_tipe;
    }

    public void setTrx_mutasi_tipe(String trx_mutasi_tipe) {
        this.trx_mutasi_tipe = trx_mutasi_tipe;
    }

    public String getTrx_mutasi_keterangan() {
        return trx_mutasi_keterangan;
    }

    public void setTrx_mutasi_keterangan(String trx_mutasi_keterangan) {
        this.trx_mutasi_keterangan = trx_mutasi_keterangan;
    }

    public String getTrx_mutasi_harga() {
        return trx_mutasi_harga;
    }

    public void setTrx_mutasi_harga(String trx_mutasi_harga) {
        this.trx_mutasi_harga = trx_mutasi_harga;
    }

    public String getTrx_mutasi_saldo() {
        return trx_mutasi_saldo;
    }

    public void setTrx_mutasi_saldo(String trx_mutasi_saldo) {
        this.trx_mutasi_saldo = trx_mutasi_saldo;
    }

    public String getTrx_mutasi_tanggal() {
        return trx_mutasi_tanggal;
    }

    public void setTrx_mutasi_tanggal(String trx_mutasi_tanggal) {
        this.trx_mutasi_tanggal = trx_mutasi_tanggal;
    }
}
