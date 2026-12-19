package com.wakafcorner.pro.IsiUlang.GameActivity.GamePilihan;


public class GamePilihanModel {
    private String mst_game_kode;
    private String mst_game_kategori;
    private String mst_game_nama;
    private String mst_game_keterangan;
    private String mst_game_notasi;
    private String mst_game_harga;
    private String mst_game_admin;
    private String mst_game_total;
    private String mst_game_poin;
    private String mst_game_urutan;
    private String mst_game_status;


    public GamePilihanModel() {
    }

    public GamePilihanModel(String mst_game_kode,
                            String mst_game_kategori,
                            String mst_game_nama,
                            String mst_game_keterangan,
                            String mst_game_notasi,
                            String mst_game_harga,
                            String mst_game_admin,
                            String mst_game_total,
                            String mst_game_poin,
                            String mst_game_urutan,
                            String mst_game_status) {
        this.mst_game_kode = mst_game_kode;
        this.mst_game_kategori = mst_game_kategori;
        this.mst_game_nama = mst_game_nama;
        this.mst_game_keterangan = mst_game_keterangan;
        this.mst_game_notasi = mst_game_notasi;
        this.mst_game_harga = mst_game_harga;
        this.mst_game_admin = mst_game_admin;
        this.mst_game_total = mst_game_total;
        this.mst_game_poin = mst_game_poin;
        this.mst_game_urutan = mst_game_urutan;
        this.mst_game_status = mst_game_status;
    }

    public String getMst_game_kode() {
        return mst_game_kode;
    }
    public void setMst_game_kode(String mst_game_kode) {
        this.mst_game_kode = mst_game_kode;
    }

    public String getMst_game_kategori() {
        return mst_game_kategori;
    }
    public void setMst_game_kategori(String mst_game_kategori) {
        this.mst_game_kategori = mst_game_kategori;
    }

    public String getMst_game_nama() {
        return mst_game_nama;
    }
    public void setMst_game_nama(String mst_game_nama) {
        this.mst_game_nama = mst_game_nama;
    }

    public String getMst_game_keterangan() {
        return mst_game_keterangan;
    }
    public void setMst_game_keterangan(String mst_game_keterangan) {
        this.mst_game_keterangan = mst_game_keterangan;
    }

    public String getMst_game_notasi() {
        return mst_game_notasi;
    }
    public void setMst_game_notasi(String mst_game_notasi) {
        this.mst_game_notasi = mst_game_notasi;
    }


    public String getMst_game_harga() {return mst_game_harga;}
    public void setMst_game_harga(String mst_game_harga) {
        this.mst_game_harga = mst_game_harga;
    }

    public String getMst_game_admin() {return mst_game_admin;}
    public void setMst_game_admin(String mst_game_admin) {
        this.mst_game_admin = mst_game_admin;
    }

    public String getMst_game_total() {return mst_game_total;}
    public void setMst_game_total(String mst_game_total) {
        this.mst_game_total = mst_game_total;
    }

    public String getMst_game_poin() {return mst_game_poin;}
    public void setMst_game_poin(String mst_game_poin) {
        this.mst_game_poin = mst_game_poin;
    }

    public String getMst_game_urutan() {return mst_game_urutan;}
    public void setMst_game_urutan(String mst_game_urutan) {
        this.mst_game_urutan = mst_game_urutan;
    }

    public String getMst_game_status() {return mst_game_status;}
    public void setMst_game_status(String mst_game_status) {
        this.mst_game_status = mst_game_status;
    }

}
