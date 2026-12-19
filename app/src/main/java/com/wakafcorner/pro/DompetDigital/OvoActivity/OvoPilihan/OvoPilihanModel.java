package com.wakafcorner.pro.DompetDigital.OvoActivity.OvoPilihan;


public class OvoPilihanModel {
    private String mst_ovo_kode;
    private String mst_ovo_nama;
    private String mst_ovo_keterangan;
    private String mst_ovo_notasi;
    private String mst_ovo_harga;
    private String mst_ovo_admin;
    private String mst_ovo_total;
    private String mst_ovo_poin;
    private String mst_ovo_urutan;
    private String mst_ovo_status;


    public OvoPilihanModel() {
    }

    public OvoPilihanModel(String mst_ovo_kode,
                           String mst_ovo_nama,
                           String mst_ovo_keterangan,
                           String mst_ovo_notasi,
                           String mst_ovo_harga,
                           String mst_ovo_admin,
                           String mst_ovo_total,
                           String mst_ovo_poin,
                           String mst_ovo_urutan,
                           String mst_ovo_status) {
        this.mst_ovo_kode = mst_ovo_kode;
        this.mst_ovo_nama = mst_ovo_nama;
        this.mst_ovo_keterangan = mst_ovo_keterangan;
        this.mst_ovo_notasi = mst_ovo_notasi;
        this.mst_ovo_harga = mst_ovo_harga;
        this.mst_ovo_admin = mst_ovo_admin;
        this.mst_ovo_total = mst_ovo_total;
        this.mst_ovo_poin = mst_ovo_poin;
        this.mst_ovo_urutan = mst_ovo_urutan;
        this.mst_ovo_status = mst_ovo_status;
    }

    public String getMst_ovo_kode() {
        return mst_ovo_kode;
    }
    public void setMst_ovo_kode(String mst_ovo_kode) {
        this.mst_ovo_kode = mst_ovo_kode;
    }

    public String getMst_ovo_nama() {
        return mst_ovo_nama;
    }
    public void setMst_ovo_nama(String mst_ovo_nama) {
        this.mst_ovo_nama = mst_ovo_nama;
    }

    public String getMst_ovo_keterangan() {
        return mst_ovo_keterangan;
    }
    public void setMst_ovo_keterangan(String mst_ovo_keterangan) {
        this.mst_ovo_keterangan = mst_ovo_keterangan;
    }

    public String getMst_ovo_notasi() {
        return mst_ovo_notasi;
    }
    public void setMst_ovo_notasi(String mst_ovo_notasi) {
        this.mst_ovo_notasi = mst_ovo_notasi;
    }


    public String getMst_ovo_harga() {return mst_ovo_harga;}
    public void setMst_ovo_harga(String mst_ovo_harga) {
        this.mst_ovo_harga = mst_ovo_harga;
    }

    public String getMst_ovo_admin() {return mst_ovo_admin;}
    public void setMst_ovo_admin(String mst_ovo_admin) {
        this.mst_ovo_admin = mst_ovo_admin;
    }

    public String getMst_ovo_total() {return mst_ovo_total;}
    public void setMst_ovo_total(String mst_ovo_total) {
        this.mst_ovo_total = mst_ovo_total;
    }

    public String getMst_ovo_poin() {return mst_ovo_poin;}
    public void setMst_ovo_poin(String mst_ovo_poin) {
        this.mst_ovo_poin = mst_ovo_poin;
    }

    public String getMst_ovo_urutan() {return mst_ovo_urutan;}
    public void setMst_ovo_urutan(String mst_ovo_urutan) {
        this.mst_ovo_urutan = mst_ovo_urutan;
    }

    public String getMst_ovo_status() {return mst_ovo_status;}
    public void setMst_ovo_status(String mst_ovo_status) {
        this.mst_ovo_status = mst_ovo_status;
    }

}
