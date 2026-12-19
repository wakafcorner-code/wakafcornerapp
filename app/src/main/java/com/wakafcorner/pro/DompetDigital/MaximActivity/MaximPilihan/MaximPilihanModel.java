package com.wakafcorner.pro.DompetDigital.MaximActivity.MaximPilihan;


public class MaximPilihanModel {
    private String mst_maxim_kode;
    private String mst_maxim_nama;
    private String mst_maxim_keterangan;
    private String mst_maxim_notasi;
    private String mst_maxim_harga;
    private String mst_maxim_admin;
    private String mst_maxim_total;
    private String mst_maxim_poin;
    private String mst_maxim_urutan;
    private String mst_maxim_status;


    public MaximPilihanModel() {
    }

    public MaximPilihanModel(String mst_maxim_kode,
                             String mst_maxim_nama,
                             String mst_maxim_keterangan,
                             String mst_maxim_notasi,
                             String mst_maxim_harga,
                             String mst_maxim_admin,
                             String mst_maxim_total,
                             String mst_maxim_poin,
                             String mst_maxim_urutan,
                             String mst_maxim_status) {
        this.mst_maxim_kode = mst_maxim_kode;
        this.mst_maxim_nama = mst_maxim_nama;
        this.mst_maxim_keterangan = mst_maxim_keterangan;
        this.mst_maxim_notasi = mst_maxim_notasi;
        this.mst_maxim_harga = mst_maxim_harga;
        this.mst_maxim_admin = mst_maxim_admin;
        this.mst_maxim_total = mst_maxim_total;
        this.mst_maxim_poin = mst_maxim_poin;
        this.mst_maxim_urutan = mst_maxim_urutan;
        this.mst_maxim_status = mst_maxim_status;
    }

    public String getMst_maxim_kode() {
        return mst_maxim_kode;
    }
    public void setMst_maxim_kode(String mst_maxim_kode) {
        this.mst_maxim_kode = mst_maxim_kode;
    }

    public String getMst_maxim_nama() {
        return mst_maxim_nama;
    }
    public void setMst_maxim_nama(String mst_maxim_nama) {
        this.mst_maxim_nama = mst_maxim_nama;
    }

    public String getMst_maxim_keterangan() {
        return mst_maxim_keterangan;
    }
    public void setMst_maxim_keterangan(String mst_maxim_keterangan) {
        this.mst_maxim_keterangan = mst_maxim_keterangan;
    }

    public String getMst_maxim_notasi() {
        return mst_maxim_notasi;
    }
    public void setMst_maxim_notasi(String mst_maxim_notasi) {
        this.mst_maxim_notasi = mst_maxim_notasi;
    }


    public String getMst_maxim_harga() {return mst_maxim_harga;}
    public void setMst_maxim_harga(String mst_maxim_harga) {
        this.mst_maxim_harga = mst_maxim_harga;
    }

    public String getMst_maxim_admin() {return mst_maxim_admin;}
    public void setMst_maxim_admin(String mst_maxim_admin) {
        this.mst_maxim_admin = mst_maxim_admin;
    }

    public String getMst_maxim_total() {return mst_maxim_total;}
    public void setMst_maxim_total(String mst_maxim_total) {
        this.mst_maxim_total = mst_maxim_total;
    }

    public String getMst_maxim_poin() {return mst_maxim_poin;}
    public void setMst_maxim_poin(String mst_maxim_poin) {
        this.mst_maxim_poin = mst_maxim_poin;
    }

    public String getMst_maxim_urutan() {return mst_maxim_urutan;}
    public void setMst_maxim_urutan(String mst_maxim_urutan) {
        this.mst_maxim_urutan = mst_maxim_urutan;
    }

    public String getMst_maxim_status() {return mst_maxim_status;}
    public void setMst_maxim_status(String mst_maxim_status) {
        this.mst_maxim_status = mst_maxim_status;
    }

}
