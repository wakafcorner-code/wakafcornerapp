package com.wakafcorner.pro.Voucher.SpotifyActivity.SpotifyPilihan;


public class SpotifyPilihanModel {
    private String mst_spotify_kode;
    private String mst_spotify_nama;
    private String mst_spotify_keterangan;
    private String mst_spotify_notasi;
    private String mst_spotify_harga;
    private String mst_spotify_admin;
    private String mst_spotify_total;
    private String mst_spotify_poin;
    private String mst_spotify_urutan;
    private String mst_spotify_status;


    public SpotifyPilihanModel() {
    }

    public SpotifyPilihanModel(String mst_spotify_kode,
                               String mst_spotify_nama,
                               String mst_spotify_keterangan,
                               String mst_spotify_notasi,
                               String mst_spotify_harga,
                               String mst_spotify_admin,
                               String mst_spotify_total,
                               String mst_spotify_poin,
                               String mst_spotify_urutan,
                               String mst_spotify_status) {
        this.mst_spotify_kode = mst_spotify_kode;
        this.mst_spotify_nama = mst_spotify_nama;
        this.mst_spotify_keterangan = mst_spotify_keterangan;
        this.mst_spotify_notasi = mst_spotify_notasi;
        this.mst_spotify_harga = mst_spotify_harga;
        this.mst_spotify_admin = mst_spotify_admin;
        this.mst_spotify_total = mst_spotify_total;
        this.mst_spotify_poin = mst_spotify_poin;
        this.mst_spotify_urutan = mst_spotify_urutan;
        this.mst_spotify_status = mst_spotify_status;
    }

    public String getMst_spotify_kode() {
        return mst_spotify_kode;
    }
    public void setMst_spotify_kode(String mst_spotify_kode) {
        this.mst_spotify_kode = mst_spotify_kode;
    }

    public String getMst_spotify_nama() {
        return mst_spotify_nama;
    }
    public void setMst_spotify_nama(String mst_spotify_nama) {
        this.mst_spotify_nama = mst_spotify_nama;
    }

    public String getMst_spotify_keterangan() {
        return mst_spotify_keterangan;
    }
    public void setMst_spotify_keterangan(String mst_spotify_keterangan) {
        this.mst_spotify_keterangan = mst_spotify_keterangan;
    }

    public String getMst_spotify_notasi() {
        return mst_spotify_notasi;
    }
    public void setMst_spotify_notasi(String mst_spotify_notasi) {
        this.mst_spotify_notasi = mst_spotify_notasi;
    }


    public String getMst_spotify_harga() {return mst_spotify_harga;}
    public void setMst_spotify_harga(String mst_spotify_harga) {
        this.mst_spotify_harga = mst_spotify_harga;
    }

    public String getMst_spotify_admin() {return mst_spotify_admin;}
    public void setMst_spotify_admin(String mst_spotify_admin) {
        this.mst_spotify_admin = mst_spotify_admin;
    }

    public String getMst_spotify_total() {return mst_spotify_total;}
    public void setMst_spotify_total(String mst_spotify_total) {
        this.mst_spotify_total = mst_spotify_total;
    }

    public String getMst_spotify_poin() {return mst_spotify_poin;}
    public void setMst_spotify_poin(String mst_spotify_poin) {
        this.mst_spotify_poin = mst_spotify_poin;
    }

    public String getMst_spotify_urutan() {return mst_spotify_urutan;}
    public void setMst_spotify_urutan(String mst_spotify_urutan) {
        this.mst_spotify_urutan = mst_spotify_urutan;
    }

    public String getMst_spotify_status() {return mst_spotify_status;}
    public void setMst_spotify_status(String mst_spotify_status) {
        this.mst_spotify_status = mst_spotify_status;
    }

}
