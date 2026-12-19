package com.wakafcorner.pro.DompetDigital.DokuActivity.DokuPilihan;


public class DokuPilihanModel {
    private String mst_doku_kode;
    private String mst_doku_nama;
    private String mst_doku_keterangan;
    private String mst_doku_notasi;
    private String mst_doku_harga;
    private String mst_doku_admin;
    private String mst_doku_total;
    private String mst_doku_poin;
    private String mst_doku_urutan;
    private String mst_doku_status;


    public DokuPilihanModel() {
    }

    public DokuPilihanModel(String mst_doku_kode,
                            String mst_doku_nama,
                            String mst_doku_keterangan,
                            String mst_doku_notasi,
                            String mst_doku_harga,
                            String mst_doku_admin,
                            String mst_doku_total,
                            String mst_doku_poin,
                            String mst_doku_urutan,
                            String mst_doku_status) {
        this.mst_doku_kode = mst_doku_kode;
        this.mst_doku_nama = mst_doku_nama;
        this.mst_doku_keterangan = mst_doku_keterangan;
        this.mst_doku_notasi = mst_doku_notasi;
        this.mst_doku_harga = mst_doku_harga;
        this.mst_doku_admin = mst_doku_admin;
        this.mst_doku_total = mst_doku_total;
        this.mst_doku_poin = mst_doku_poin;
        this.mst_doku_urutan = mst_doku_urutan;
        this.mst_doku_status = mst_doku_status;
    }

    public String getMst_doku_kode() {
        return mst_doku_kode;
    }
    public void setMst_doku_kode(String mst_doku_kode) {
        this.mst_doku_kode = mst_doku_kode;
    }

    public String getMst_doku_nama() {
        return mst_doku_nama;
    }
    public void setMst_doku_nama(String mst_doku_nama) {
        this.mst_doku_nama = mst_doku_nama;
    }

    public String getMst_doku_keterangan() {
        return mst_doku_keterangan;
    }
    public void setMst_doku_keterangan(String mst_doku_keterangan) {
        this.mst_doku_keterangan = mst_doku_keterangan;
    }

    public String getMst_doku_notasi() {
        return mst_doku_notasi;
    }
    public void setMst_doku_notasi(String mst_doku_notasi) {
        this.mst_doku_notasi = mst_doku_notasi;
    }


    public String getMst_doku_harga() {return mst_doku_harga;}
    public void setMst_doku_harga(String mst_doku_harga) {
        this.mst_doku_harga = mst_doku_harga;
    }

    public String getMst_doku_admin() {return mst_doku_admin;}
    public void setMst_doku_admin(String mst_doku_admin) {
        this.mst_doku_admin = mst_doku_admin;
    }

    public String getMst_doku_total() {return mst_doku_total;}
    public void setMst_doku_total(String mst_doku_total) {
        this.mst_doku_total = mst_doku_total;
    }

    public String getMst_doku_poin() {return mst_doku_poin;}
    public void setMst_doku_poin(String mst_doku_poin) {
        this.mst_doku_poin = mst_doku_poin;
    }

    public String getMst_doku_urutan() {return mst_doku_urutan;}
    public void setMst_doku_urutan(String mst_doku_urutan) {
        this.mst_doku_urutan = mst_doku_urutan;
    }

    public String getMst_doku_status() {return mst_doku_status;}
    public void setMst_doku_status(String mst_doku_status) {
        this.mst_doku_status = mst_doku_status;
    }

}
