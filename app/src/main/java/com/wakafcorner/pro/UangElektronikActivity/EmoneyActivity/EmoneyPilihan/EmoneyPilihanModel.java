package com.wakafcorner.pro.UangElektronikActivity.EmoneyActivity.EmoneyPilihan;


public class EmoneyPilihanModel {
    private String mst_emoney_kode;
    private String mst_emoney_nama;
    private String mst_emoney_keterangan;
    private String mst_emoney_notasi;
    private String mst_emoney_harga;
    private String mst_emoney_admin;
    private String mst_emoney_total;
    private String mst_emoney_poin;
    private String mst_emoney_urutan;
    private String mst_emoney_status;


    public EmoneyPilihanModel() {
    }

    public EmoneyPilihanModel(String mst_emoney_kode,
                              String mst_emoney_nama,
                              String mst_emoney_keterangan,
                              String mst_emoney_notasi,
                              String mst_emoney_harga,
                              String mst_emoney_admin,
                              String mst_emoney_total,
                              String mst_emoney_poin,
                              String mst_emoney_urutan,
                              String mst_emoney_status) {
        this.mst_emoney_kode = mst_emoney_kode;
        this.mst_emoney_nama = mst_emoney_nama;
        this.mst_emoney_keterangan = mst_emoney_keterangan;
        this.mst_emoney_notasi = mst_emoney_notasi;
        this.mst_emoney_harga = mst_emoney_harga;
        this.mst_emoney_admin = mst_emoney_admin;
        this.mst_emoney_total = mst_emoney_total;
        this.mst_emoney_poin = mst_emoney_poin;
        this.mst_emoney_urutan = mst_emoney_urutan;
        this.mst_emoney_status = mst_emoney_status;
    }

    public String getMst_emoney_kode() {
        return mst_emoney_kode;
    }
    public void setMst_emoney_kode(String mst_emoney_kode) {
        this.mst_emoney_kode = mst_emoney_kode;
    }

    public String getMst_emoney_nama() {
        return mst_emoney_nama;
    }
    public void setMst_emoney_nama(String mst_emoney_nama) {
        this.mst_emoney_nama = mst_emoney_nama;
    }

    public String getMst_emoney_keterangan() {
        return mst_emoney_keterangan;
    }
    public void setMst_emoney_keterangan(String mst_emoney_keterangan) {
        this.mst_emoney_keterangan = mst_emoney_keterangan;
    }

    public String getMst_emoney_notasi() {
        return mst_emoney_notasi;
    }
    public void setMst_emoney_notasi(String mst_emoney_notasi) {
        this.mst_emoney_notasi = mst_emoney_notasi;
    }


    public String getMst_emoney_harga() {return mst_emoney_harga;}
    public void setMst_emoney_harga(String mst_emoney_harga) {
        this.mst_emoney_harga = mst_emoney_harga;
    }

    public String getMst_emoney_admin() {return mst_emoney_admin;}
    public void setMst_emoney_admin(String mst_emoney_admin) {
        this.mst_emoney_admin = mst_emoney_admin;
    }

    public String getMst_emoney_total() {return mst_emoney_total;}
    public void setMst_emoney_total(String mst_emoney_total) {
        this.mst_emoney_total = mst_emoney_total;
    }

    public String getMst_emoney_poin() {return mst_emoney_poin;}
    public void setMst_emoney_poin(String mst_emoney_poin) {
        this.mst_emoney_poin = mst_emoney_poin;
    }

    public String getMst_emoney_urutan() {return mst_emoney_urutan;}
    public void setMst_emoney_urutan(String mst_emoney_urutan) {
        this.mst_emoney_urutan = mst_emoney_urutan;
    }

    public String getMst_emoney_status() {return mst_emoney_status;}
    public void setMst_emoney_status(String mst_emoney_status) {
        this.mst_emoney_status = mst_emoney_status;
    }

}
