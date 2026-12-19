package com.wakafcorner.pro.Voucher.ByuActivity.ByuKategoriActivity;


public class ByuKategoriModel {
    private String ktg_voucher_byu_kode;
    private String ktg_voucher_byu_nama;
    private String ktg_voucher_byu_icon;
    private String ktg_voucher_byu_urutan;
    private String ktg_voucher_byu_keterangan;
    private String ktg_voucher_byu_notasi;
    private String ktg_voucher_byu_status;



    public ByuKategoriModel() {
    }

    public ByuKategoriModel(String ktg_voucher_byu_kode,
                                  String ktg_voucher_byu_nama,
                                  String ktg_voucher_byu_icon,
                                  String ktg_voucher_byu_urutan,
                                  String ktg_voucher_byu_keterangan,
                                  String ktg_voucher_byu_notasi,
                                  String ktg_voucher_byu_status) {
        this.ktg_voucher_byu_kode = ktg_voucher_byu_kode;
        this.ktg_voucher_byu_nama = ktg_voucher_byu_nama;
        this.ktg_voucher_byu_icon = ktg_voucher_byu_icon;
        this.ktg_voucher_byu_urutan = ktg_voucher_byu_urutan;
        this.ktg_voucher_byu_keterangan = ktg_voucher_byu_keterangan;
        this.ktg_voucher_byu_notasi = ktg_voucher_byu_notasi;
        this.ktg_voucher_byu_status = ktg_voucher_byu_status;
    }

    public String getKtg_voucher_byu_kode() {
        return ktg_voucher_byu_kode;
    }
    public void setKtg_voucher_byu_kode(String ktg_voucher_byu_kode) {
        this.ktg_voucher_byu_kode = ktg_voucher_byu_kode;
    }

    public String getKtg_voucher_byu_nama() {
        return ktg_voucher_byu_nama;
    }
    public void setKtg_voucher_byu_nama(String ktg_voucher_byu_nama) {
        this.ktg_voucher_byu_nama = ktg_voucher_byu_nama;
    }

    public String getKtg_voucher_byu_icon() {
        return ktg_voucher_byu_icon;
    }
    public void setKtg_voucher_byu_icon(String ktg_voucher_byu_icon) {
        this.ktg_voucher_byu_icon = ktg_voucher_byu_icon;
    }

    public String getKtg_voucher_byu_urutan() {
        return ktg_voucher_byu_urutan;
    }
    public void setKtg_voucher_byu_urutan(String ktg_voucher_byu_urutan) {
        this.ktg_voucher_byu_urutan = ktg_voucher_byu_urutan;
    }


    public String getKtg_voucher_byu_keterangan() {return ktg_voucher_byu_keterangan;}
    public void setKtg_voucher_byu_keterangan(String ktg_voucher_byu_keterangan) {
        this.ktg_voucher_byu_keterangan = ktg_voucher_byu_keterangan;
    }

    public String getKtg_voucher_byu_notasi() {return ktg_voucher_byu_notasi;}
    public void setKtg_voucher_byu_notasi(String ktg_voucher_byu_notasi) {
        this.ktg_voucher_byu_notasi = ktg_voucher_byu_notasi;
    }

    public String getKtg_voucher_byu_status() {return ktg_voucher_byu_status;}
    public void setKtg_voucher_byu_status(String ktg_voucher_byu_status) {
        this.ktg_voucher_byu_status = ktg_voucher_byu_status;
    }

}
