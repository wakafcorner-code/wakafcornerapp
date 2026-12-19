package com.wakafcorner.pro.Voucher.TriActivity.TriKategoriActivity;


public class TriKategoriModel {
    private String ktg_voucher_tri_kode;
    private String ktg_voucher_tri_nama;
    private String ktg_voucher_tri_icon;
    private String ktg_voucher_tri_urutan;
    private String ktg_voucher_tri_keterangan;
    private String ktg_voucher_tri_notasi;
    private String ktg_voucher_tri_status;



    public TriKategoriModel() {
    }

    public TriKategoriModel(String ktg_voucher_tri_kode,
                                  String ktg_voucher_tri_nama,
                                  String ktg_voucher_tri_icon,
                                  String ktg_voucher_tri_urutan,
                                  String ktg_voucher_tri_keterangan,
                                  String ktg_voucher_tri_notasi,
                                  String ktg_voucher_tri_status) {
        this.ktg_voucher_tri_kode = ktg_voucher_tri_kode;
        this.ktg_voucher_tri_nama = ktg_voucher_tri_nama;
        this.ktg_voucher_tri_icon = ktg_voucher_tri_icon;
        this.ktg_voucher_tri_urutan = ktg_voucher_tri_urutan;
        this.ktg_voucher_tri_keterangan = ktg_voucher_tri_keterangan;
        this.ktg_voucher_tri_notasi = ktg_voucher_tri_notasi;
        this.ktg_voucher_tri_status = ktg_voucher_tri_status;
    }

    public String getKtg_voucher_tri_kode() {
        return ktg_voucher_tri_kode;
    }
    public void setKtg_voucher_tri_kode(String ktg_voucher_tri_kode) {
        this.ktg_voucher_tri_kode = ktg_voucher_tri_kode;
    }

    public String getKtg_voucher_tri_nama() {
        return ktg_voucher_tri_nama;
    }
    public void setKtg_voucher_tri_nama(String ktg_voucher_tri_nama) {
        this.ktg_voucher_tri_nama = ktg_voucher_tri_nama;
    }

    public String getKtg_voucher_tri_icon() {
        return ktg_voucher_tri_icon;
    }
    public void setKtg_voucher_tri_icon(String ktg_voucher_tri_icon) {
        this.ktg_voucher_tri_icon = ktg_voucher_tri_icon;
    }

    public String getKtg_voucher_tri_urutan() {
        return ktg_voucher_tri_urutan;
    }
    public void setKtg_voucher_tri_urutan(String ktg_voucher_tri_urutan) {
        this.ktg_voucher_tri_urutan = ktg_voucher_tri_urutan;
    }


    public String getKtg_voucher_tri_keterangan() {return ktg_voucher_tri_keterangan;}
    public void setKtg_voucher_tri_keterangan(String ktg_voucher_tri_keterangan) {
        this.ktg_voucher_tri_keterangan = ktg_voucher_tri_keterangan;
    }

    public String getKtg_voucher_tri_notasi() {return ktg_voucher_tri_notasi;}
    public void setKtg_voucher_tri_notasi(String ktg_voucher_tri_notasi) {
        this.ktg_voucher_tri_notasi = ktg_voucher_tri_notasi;
    }

    public String getKtg_voucher_tri_status() {return ktg_voucher_tri_status;}
    public void setKtg_voucher_tri_status(String ktg_voucher_tri_status) {
        this.ktg_voucher_tri_status = ktg_voucher_tri_status;
    }

}
