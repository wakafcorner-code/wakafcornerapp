package com.wakafcorner.pro.BayarTagihan.InternetActivity.InternetKategoriActivity;


public class InternetKategoriModel {
    private String ktg_internet_kode;
    private String ktg_internet_nama;
    private String ktg_internet_icon;
    private String ktg_internet_urutan;
    private String ktg_internet_keterangan;
    private String ktg_internet_notasi;
    private String ktg_internet_status;



    public InternetKategoriModel() {
    }

    public InternetKategoriModel(String ktg_internet_kode,
                                 String ktg_internet_nama,
                                 String ktg_internet_icon,
                                 String ktg_internet_urutan,
                                 String ktg_internet_keterangan,
                                 String ktg_internet_notasi,
                                 String ktg_internet_status) {
        this.ktg_internet_kode = ktg_internet_kode;
        this.ktg_internet_nama = ktg_internet_nama;
        this.ktg_internet_icon = ktg_internet_icon;
        this.ktg_internet_urutan = ktg_internet_urutan;
        this.ktg_internet_keterangan = ktg_internet_keterangan;
        this.ktg_internet_notasi = ktg_internet_notasi;
        this.ktg_internet_status = ktg_internet_status;
    }

    public String getKtg_internet_kode() {
        return ktg_internet_kode;
    }
    public void setKtg_internet_kode(String ktg_internet_kode) {
        this.ktg_internet_kode = ktg_internet_kode;
    }

    public String getKtg_internet_nama() {
        return ktg_internet_nama;
    }
    public void setKtg_internet_nama(String ktg_internet_nama) {
        this.ktg_internet_nama = ktg_internet_nama;
    }

    public String getKtg_internet_icon() {
        return ktg_internet_icon;
    }
    public void setKtg_internet_icon(String ktg_internet_icon) {
        this.ktg_internet_icon = ktg_internet_icon;
    }

    public String getKtg_internet_urutan() {
        return ktg_internet_urutan;
    }
    public void setKtg_internet_urutan(String ktg_internet_urutan) {
        this.ktg_internet_urutan = ktg_internet_urutan;
    }


    public String getKtg_internet_keterangan() {return ktg_internet_keterangan;}
    public void setKtg_internet_keterangan(String ktg_internet_keterangan) {
        this.ktg_internet_keterangan = ktg_internet_keterangan;
    }

    public String getKtg_internet_notasi() {return ktg_internet_notasi;}
    public void setKtg_internet_notasi(String ktg_internet_notasi) {
        this.ktg_internet_notasi = ktg_internet_notasi;
    }

    public String getKtg_internet_status() {return ktg_internet_status;}
    public void setKtg_internet_status(String ktg_internet_status) {
        this.ktg_internet_status = ktg_internet_status;
    }

}
