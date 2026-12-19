package com.wakafcorner.pro.IsiUlang.GameActivity.GameKategoriActivity;


public class GameKategoriModel {
    private String ktg_game_kode;
    private String ktg_game_nama;
    private String ktg_game_icon;
    private String ktg_game_urutan;
    private String ktg_game_keterangan;
    private String ktg_game_notasi;
    private String ktg_game_status;



    public GameKategoriModel() {
    }

    public GameKategoriModel(String ktg_game_kode,
                             String ktg_game_nama,
                             String ktg_game_icon,
                             String ktg_game_urutan,
                             String ktg_game_keterangan,
                             String ktg_game_notasi,
                             String ktg_game_status) {
        this.ktg_game_kode = ktg_game_kode;
        this.ktg_game_nama = ktg_game_nama;
        this.ktg_game_icon = ktg_game_icon;
        this.ktg_game_urutan = ktg_game_urutan;
        this.ktg_game_keterangan = ktg_game_keterangan;
        this.ktg_game_notasi = ktg_game_notasi;
        this.ktg_game_status = ktg_game_status;
    }

    public String getKtg_game_kode() {
        return ktg_game_kode;
    }
    public void setKtg_game_kode(String ktg_game_kode) {
        this.ktg_game_kode = ktg_game_kode;
    }

    public String getKtg_game_nama() {
        return ktg_game_nama;
    }
    public void setKtg_game_nama(String ktg_game_nama) {
        this.ktg_game_nama = ktg_game_nama;
    }

    public String getKtg_game_icon() {
        return ktg_game_icon;
    }
    public void setKtg_game_icon(String ktg_game_icon) {
        this.ktg_game_icon = ktg_game_icon;
    }

    public String getKtg_game_urutan() {
        return ktg_game_urutan;
    }
    public void setKtg_game_urutan(String ktg_game_urutan) {
        this.ktg_game_urutan = ktg_game_urutan;
    }


    public String getKtg_game_keterangan() {return ktg_game_keterangan;}
    public void setKtg_game_keterangan(String ktg_game_keterangan) {
        this.ktg_game_keterangan = ktg_game_keterangan;
    }

    public String getKtg_game_notasi() {return ktg_game_notasi;}
    public void setKtg_game_notasi(String ktg_game_notasi) {
        this.ktg_game_notasi = ktg_game_notasi;
    }

    public String getKtg_game_status() {return ktg_game_status;}
    public void setKtg_game_status(String ktg_game_status) {
        this.ktg_game_status = ktg_game_status;
    }

}
