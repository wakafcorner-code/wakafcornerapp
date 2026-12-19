package com.wakafcorner.pro.DompetDigital.IsakuActivity.IsakuPilihan;


public class IsakuPilihanModel {
    private String mst_isaku_kode;
    private String mst_isaku_nama;
    private String mst_isaku_keterangan;
    private String mst_isaku_notasi;
    private String mst_isaku_harga;
    private String mst_isaku_admin;
    private String mst_isaku_total;
    private String mst_isaku_poin;
    private String mst_isaku_urutan;
    private String mst_isaku_status;


    public IsakuPilihanModel() {
    }

    public IsakuPilihanModel(String mst_isaku_kode,
                             String mst_isaku_nama,
                             String mst_isaku_keterangan,
                             String mst_isaku_notasi,
                             String mst_isaku_harga,
                             String mst_isaku_admin,
                             String mst_isaku_total,
                             String mst_isaku_poin,
                             String mst_isaku_urutan,
                             String mst_isaku_status) {
        this.mst_isaku_kode = mst_isaku_kode;
        this.mst_isaku_nama = mst_isaku_nama;
        this.mst_isaku_keterangan = mst_isaku_keterangan;
        this.mst_isaku_notasi = mst_isaku_notasi;
        this.mst_isaku_harga = mst_isaku_harga;
        this.mst_isaku_admin = mst_isaku_admin;
        this.mst_isaku_total = mst_isaku_total;
        this.mst_isaku_poin = mst_isaku_poin;
        this.mst_isaku_urutan = mst_isaku_urutan;
        this.mst_isaku_status = mst_isaku_status;
    }

    public String getMst_isaku_kode() {
        return mst_isaku_kode;
    }
    public void setMst_isaku_kode(String mst_isaku_kode) {
        this.mst_isaku_kode = mst_isaku_kode;
    }

    public String getMst_isaku_nama() {
        return mst_isaku_nama;
    }
    public void setMst_isaku_nama(String mst_isaku_nama) {
        this.mst_isaku_nama = mst_isaku_nama;
    }

    public String getMst_isaku_keterangan() {
        return mst_isaku_keterangan;
    }
    public void setMst_isaku_keterangan(String mst_isaku_keterangan) {
        this.mst_isaku_keterangan = mst_isaku_keterangan;
    }

    public String getMst_isaku_notasi() {
        return mst_isaku_notasi;
    }
    public void setMst_isaku_notasi(String mst_isaku_notasi) {
        this.mst_isaku_notasi = mst_isaku_notasi;
    }


    public String getMst_isaku_harga() {return mst_isaku_harga;}
    public void setMst_isaku_harga(String mst_isaku_harga) {
        this.mst_isaku_harga = mst_isaku_harga;
    }

    public String getMst_isaku_admin() {return mst_isaku_admin;}
    public void setMst_isaku_admin(String mst_isaku_admin) {
        this.mst_isaku_admin = mst_isaku_admin;
    }

    public String getMst_isaku_total() {return mst_isaku_total;}
    public void setMst_isaku_total(String mst_isaku_total) {
        this.mst_isaku_total = mst_isaku_total;
    }

    public String getMst_isaku_poin() {return mst_isaku_poin;}
    public void setMst_isaku_poin(String mst_isaku_poin) {
        this.mst_isaku_poin = mst_isaku_poin;
    }

    public String getMst_isaku_urutan() {return mst_isaku_urutan;}
    public void setMst_isaku_urutan(String mst_isaku_urutan) {
        this.mst_isaku_urutan = mst_isaku_urutan;
    }

    public String getMst_isaku_status() {return mst_isaku_status;}
    public void setMst_isaku_status(String mst_isaku_status) {
        this.mst_isaku_status = mst_isaku_status;
    }

}
