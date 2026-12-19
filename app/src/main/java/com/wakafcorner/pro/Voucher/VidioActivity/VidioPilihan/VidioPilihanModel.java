package com.wakafcorner.pro.Voucher.VidioActivity.VidioPilihan;


public class VidioPilihanModel {
    private String mst_vidio_kode;
    private String mst_vidio_nama;
    private String mst_vidio_keterangan;
    private String mst_vidio_notasi;
    private String mst_vidio_harga;
    private String mst_vidio_admin;
    private String mst_vidio_total;
    private String mst_vidio_poin;
    private String mst_vidio_urutan;
    private String mst_vidio_status;


    public VidioPilihanModel() {
    }

    public VidioPilihanModel(String mst_vidio_kode,
                             String mst_vidio_nama,
                             String mst_vidio_keterangan,
                             String mst_vidio_notasi,
                             String mst_vidio_harga,
                             String mst_vidio_admin,
                             String mst_vidio_total,
                             String mst_vidio_poin,
                             String mst_vidio_urutan,
                             String mst_vidio_status) {
        this.mst_vidio_kode = mst_vidio_kode;
        this.mst_vidio_nama = mst_vidio_nama;
        this.mst_vidio_keterangan = mst_vidio_keterangan;
        this.mst_vidio_notasi = mst_vidio_notasi;
        this.mst_vidio_harga = mst_vidio_harga;
        this.mst_vidio_admin = mst_vidio_admin;
        this.mst_vidio_total = mst_vidio_total;
        this.mst_vidio_poin = mst_vidio_poin;
        this.mst_vidio_urutan = mst_vidio_urutan;
        this.mst_vidio_status = mst_vidio_status;
    }

    public String getMst_vidio_kode() {
        return mst_vidio_kode;
    }
    public void setMst_vidio_kode(String mst_vidio_kode) {
        this.mst_vidio_kode = mst_vidio_kode;
    }

    public String getMst_vidio_nama() {
        return mst_vidio_nama;
    }
    public void setMst_vidio_nama(String mst_vidio_nama) {
        this.mst_vidio_nama = mst_vidio_nama;
    }

    public String getMst_vidio_keterangan() {
        return mst_vidio_keterangan;
    }
    public void setMst_vidio_keterangan(String mst_vidio_keterangan) {
        this.mst_vidio_keterangan = mst_vidio_keterangan;
    }

    public String getMst_vidio_notasi() {
        return mst_vidio_notasi;
    }
    public void setMst_vidio_notasi(String mst_vidio_notasi) {
        this.mst_vidio_notasi = mst_vidio_notasi;
    }


    public String getMst_vidio_harga() {return mst_vidio_harga;}
    public void setMst_vidio_harga(String mst_vidio_harga) {
        this.mst_vidio_harga = mst_vidio_harga;
    }

    public String getMst_vidio_admin() {return mst_vidio_admin;}
    public void setMst_vidio_admin(String mst_vidio_admin) {
        this.mst_vidio_admin = mst_vidio_admin;
    }

    public String getMst_vidio_total() {return mst_vidio_total;}
    public void setMst_vidio_total(String mst_vidio_total) {
        this.mst_vidio_total = mst_vidio_total;
    }

    public String getMst_vidio_poin() {return mst_vidio_poin;}
    public void setMst_vidio_poin(String mst_vidio_poin) {
        this.mst_vidio_poin = mst_vidio_poin;
    }

    public String getMst_vidio_urutan() {return mst_vidio_urutan;}
    public void setMst_vidio_urutan(String mst_vidio_urutan) {
        this.mst_vidio_urutan = mst_vidio_urutan;
    }

    public String getMst_vidio_status() {return mst_vidio_status;}
    public void setMst_vidio_status(String mst_vidio_status) {
        this.mst_vidio_status = mst_vidio_status;
    }

}
