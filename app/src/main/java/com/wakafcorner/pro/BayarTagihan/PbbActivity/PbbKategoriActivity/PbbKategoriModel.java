package com.wakafcorner.pro.BayarTagihan.PbbActivity.PbbKategoriActivity;


public class PbbKategoriModel {
    private String ktg_pbb_kode;
    private String ktg_pbb_nama;
    private String ktg_pbb_icon;
    private String ktg_pbb_urutan;
    private String ktg_pbb_keterangan;
    private String ktg_pbb_notasi;
    private String ktg_pbb_status;



    public PbbKategoriModel() {
    }

    public PbbKategoriModel(String ktg_pbb_kode,
                            String ktg_pbb_nama,
                            String ktg_pbb_icon,
                            String ktg_pbb_urutan,
                            String ktg_pbb_keterangan,
                            String ktg_pbb_notasi,
                            String ktg_pbb_status) {
        this.ktg_pbb_kode = ktg_pbb_kode;
        this.ktg_pbb_nama = ktg_pbb_nama;
        this.ktg_pbb_icon = ktg_pbb_icon;
        this.ktg_pbb_urutan = ktg_pbb_urutan;
        this.ktg_pbb_keterangan = ktg_pbb_keterangan;
        this.ktg_pbb_notasi = ktg_pbb_notasi;
        this.ktg_pbb_status = ktg_pbb_status;
    }

    public String getKtg_pbb_kode() {
        return ktg_pbb_kode;
    }
    public void setKtg_pbb_kode(String ktg_pbb_kode) {
        this.ktg_pbb_kode = ktg_pbb_kode;
    }

    public String getKtg_pbb_nama() {
        return ktg_pbb_nama;
    }
    public void setKtg_pbb_nama(String ktg_pbb_nama) {
        this.ktg_pbb_nama = ktg_pbb_nama;
    }

    public String getKtg_pbb_icon() {
        return ktg_pbb_icon;
    }
    public void setKtg_pbb_icon(String ktg_pbb_icon) {
        this.ktg_pbb_icon = ktg_pbb_icon;
    }

    public String getKtg_pbb_urutan() {
        return ktg_pbb_urutan;
    }
    public void setKtg_pbb_urutan(String ktg_pbb_urutan) {
        this.ktg_pbb_urutan = ktg_pbb_urutan;
    }


    public String getKtg_pbb_keterangan() {return ktg_pbb_keterangan;}
    public void setKtg_pbb_keterangan(String ktg_pbb_keterangan) {
        this.ktg_pbb_keterangan = ktg_pbb_keterangan;
    }

    public String getKtg_pbb_notasi() {return ktg_pbb_notasi;}
    public void setKtg_pbb_notasi(String ktg_pbb_notasi) {
        this.ktg_pbb_notasi = ktg_pbb_notasi;
    }

    public String getKtg_pbb_status() {return ktg_pbb_status;}
    public void setKtg_pbb_status(String ktg_pbb_status) {
        this.ktg_pbb_status = ktg_pbb_status;
    }

}
