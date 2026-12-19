package com.wakafcorner.pro.DompetDigital.GopayActivity.GopayPilihan;


public class GopayPilihanModel {
    private String mst_gopay_kode;
    private String mst_gopay_nama;
    private String mst_gopay_keterangan;
    private String mst_gopay_notasi;
    private String mst_gopay_harga;
    private String mst_gopay_admin;
    private String mst_gopay_total;
    private String mst_gopay_poin;
    private String mst_gopay_urutan;
    private String mst_gopay_status;


    public GopayPilihanModel() {
    }

    public GopayPilihanModel(String mst_gopay_kode,
                             String mst_gopay_nama,
                             String mst_gopay_keterangan,
                             String mst_gopay_notasi,
                             String mst_gopay_harga,
                             String mst_gopay_admin,
                             String mst_gopay_total,
                             String mst_gopay_poin,
                             String mst_gopay_urutan,
                             String mst_gopay_status) {
        this.mst_gopay_kode = mst_gopay_kode;
        this.mst_gopay_nama = mst_gopay_nama;
        this.mst_gopay_keterangan = mst_gopay_keterangan;
        this.mst_gopay_notasi = mst_gopay_notasi;
        this.mst_gopay_harga = mst_gopay_harga;
        this.mst_gopay_admin = mst_gopay_admin;
        this.mst_gopay_total = mst_gopay_total;
        this.mst_gopay_poin = mst_gopay_poin;
        this.mst_gopay_urutan = mst_gopay_urutan;
        this.mst_gopay_status = mst_gopay_status;
    }

    public String getMst_gopay_kode() {
        return mst_gopay_kode;
    }
    public void setMst_gopay_kode(String mst_gopay_kode) {
        this.mst_gopay_kode = mst_gopay_kode;
    }

    public String getMst_gopay_nama() {
        return mst_gopay_nama;
    }
    public void setMst_gopay_nama(String mst_gopay_nama) {
        this.mst_gopay_nama = mst_gopay_nama;
    }

    public String getMst_gopay_keterangan() {
        return mst_gopay_keterangan;
    }
    public void setMst_gopay_keterangan(String mst_gopay_keterangan) {
        this.mst_gopay_keterangan = mst_gopay_keterangan;
    }

    public String getMst_gopay_notasi() {
        return mst_gopay_notasi;
    }
    public void setMst_gopay_notasi(String mst_gopay_notasi) {
        this.mst_gopay_notasi = mst_gopay_notasi;
    }


    public String getMst_gopay_harga() {return mst_gopay_harga;}
    public void setMst_gopay_harga(String mst_gopay_harga) {
        this.mst_gopay_harga = mst_gopay_harga;
    }

    public String getMst_gopay_admin() {return mst_gopay_admin;}
    public void setMst_gopay_admin(String mst_gopay_admin) {
        this.mst_gopay_admin = mst_gopay_admin;
    }

    public String getMst_gopay_total() {return mst_gopay_total;}
    public void setMst_gopay_total(String mst_gopay_total) {
        this.mst_gopay_total = mst_gopay_total;
    }

    public String getMst_gopay_poin() {return mst_gopay_poin;}
    public void setMst_gopay_poin(String mst_gopay_poin) {
        this.mst_gopay_poin = mst_gopay_poin;
    }

    public String getMst_gopay_urutan() {return mst_gopay_urutan;}
    public void setMst_gopay_urutan(String mst_gopay_urutan) {
        this.mst_gopay_urutan = mst_gopay_urutan;
    }

    public String getMst_gopay_status() {return mst_gopay_status;}
    public void setMst_gopay_status(String mst_gopay_status) {
        this.mst_gopay_status = mst_gopay_status;
    }

}
