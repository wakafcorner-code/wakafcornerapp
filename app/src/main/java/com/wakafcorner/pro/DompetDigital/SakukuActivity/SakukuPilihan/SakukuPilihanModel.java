package com.wakafcorner.pro.DompetDigital.SakukuActivity.SakukuPilihan;


public class SakukuPilihanModel {
    private String mst_sakuku_kode;
    private String mst_sakuku_nama;
    private String mst_sakuku_keterangan;
    private String mst_sakuku_notasi;
    private String mst_sakuku_harga;
    private String mst_sakuku_admin;
    private String mst_sakuku_total;
    private String mst_sakuku_poin;
    private String mst_sakuku_urutan;
    private String mst_sakuku_status;


    public SakukuPilihanModel() {
    }

    public SakukuPilihanModel(String mst_sakuku_kode,
                              String mst_sakuku_nama,
                              String mst_sakuku_keterangan,
                              String mst_sakuku_notasi,
                              String mst_sakuku_harga,
                              String mst_sakuku_admin,
                              String mst_sakuku_total,
                              String mst_sakuku_poin,
                              String mst_sakuku_urutan,
                              String mst_sakuku_status) {
        this.mst_sakuku_kode = mst_sakuku_kode;
        this.mst_sakuku_nama = mst_sakuku_nama;
        this.mst_sakuku_keterangan = mst_sakuku_keterangan;
        this.mst_sakuku_notasi = mst_sakuku_notasi;
        this.mst_sakuku_harga = mst_sakuku_harga;
        this.mst_sakuku_admin = mst_sakuku_admin;
        this.mst_sakuku_total = mst_sakuku_total;
        this.mst_sakuku_poin = mst_sakuku_poin;
        this.mst_sakuku_urutan = mst_sakuku_urutan;
        this.mst_sakuku_status = mst_sakuku_status;
    }

    public String getMst_sakuku_kode() {
        return mst_sakuku_kode;
    }
    public void setMst_sakuku_kode(String mst_sakuku_kode) {
        this.mst_sakuku_kode = mst_sakuku_kode;
    }

    public String getMst_sakuku_nama() {
        return mst_sakuku_nama;
    }
    public void setMst_sakuku_nama(String mst_sakuku_nama) {
        this.mst_sakuku_nama = mst_sakuku_nama;
    }

    public String getMst_sakuku_keterangan() {
        return mst_sakuku_keterangan;
    }
    public void setMst_sakuku_keterangan(String mst_sakuku_keterangan) {
        this.mst_sakuku_keterangan = mst_sakuku_keterangan;
    }

    public String getMst_sakuku_notasi() {
        return mst_sakuku_notasi;
    }
    public void setMst_sakuku_notasi(String mst_sakuku_notasi) {
        this.mst_sakuku_notasi = mst_sakuku_notasi;
    }


    public String getMst_sakuku_harga() {return mst_sakuku_harga;}
    public void setMst_sakuku_harga(String mst_sakuku_harga) {
        this.mst_sakuku_harga = mst_sakuku_harga;
    }

    public String getMst_sakuku_admin() {return mst_sakuku_admin;}
    public void setMst_sakuku_admin(String mst_sakuku_admin) {
        this.mst_sakuku_admin = mst_sakuku_admin;
    }

    public String getMst_sakuku_total() {return mst_sakuku_total;}
    public void setMst_sakuku_total(String mst_sakuku_total) {
        this.mst_sakuku_total = mst_sakuku_total;
    }

    public String getMst_sakuku_poin() {return mst_sakuku_poin;}
    public void setMst_sakuku_poin(String mst_sakuku_poin) {
        this.mst_sakuku_poin = mst_sakuku_poin;
    }

    public String getMst_sakuku_urutan() {return mst_sakuku_urutan;}
    public void setMst_sakuku_urutan(String mst_sakuku_urutan) {
        this.mst_sakuku_urutan = mst_sakuku_urutan;
    }

    public String getMst_sakuku_status() {return mst_sakuku_status;}
    public void setMst_sakuku_status(String mst_sakuku_status) {
        this.mst_sakuku_status = mst_sakuku_status;
    }

}
