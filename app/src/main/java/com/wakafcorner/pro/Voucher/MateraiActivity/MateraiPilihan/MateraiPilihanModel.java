package com.wakafcorner.pro.Voucher.MateraiActivity.MateraiPilihan;


public class MateraiPilihanModel {
    private String mst_materai_kode;
    private String mst_materai_nama;
    private String mst_materai_keterangan;
    private String mst_materai_notasi;
    private String mst_materai_harga;
    private String mst_materai_admin;
    private String mst_materai_total;
    private String mst_materai_poin;
    private String mst_materai_urutan;
    private String mst_materai_status;


    public MateraiPilihanModel() {
    }

    public MateraiPilihanModel(String mst_materai_kode,
                               String mst_materai_nama,
                               String mst_materai_keterangan,
                               String mst_materai_notasi,
                               String mst_materai_harga,
                               String mst_materai_admin,
                               String mst_materai_total,
                               String mst_materai_poin,
                               String mst_materai_urutan,
                               String mst_materai_status) {
        this.mst_materai_kode = mst_materai_kode;
        this.mst_materai_nama = mst_materai_nama;
        this.mst_materai_keterangan = mst_materai_keterangan;
        this.mst_materai_notasi = mst_materai_notasi;
        this.mst_materai_harga = mst_materai_harga;
        this.mst_materai_admin = mst_materai_admin;
        this.mst_materai_total = mst_materai_total;
        this.mst_materai_poin = mst_materai_poin;
        this.mst_materai_urutan = mst_materai_urutan;
        this.mst_materai_status = mst_materai_status;
    }

    public String getMst_materai_kode() {
        return mst_materai_kode;
    }
    public void setMst_materai_kode(String mst_materai_kode) {
        this.mst_materai_kode = mst_materai_kode;
    }

    public String getMst_materai_nama() {
        return mst_materai_nama;
    }
    public void setMst_materai_nama(String mst_materai_nama) {
        this.mst_materai_nama = mst_materai_nama;
    }

    public String getMst_materai_keterangan() {
        return mst_materai_keterangan;
    }
    public void setMst_materai_keterangan(String mst_materai_keterangan) {
        this.mst_materai_keterangan = mst_materai_keterangan;
    }

    public String getMst_materai_notasi() {
        return mst_materai_notasi;
    }
    public void setMst_materai_notasi(String mst_materai_notasi) {
        this.mst_materai_notasi = mst_materai_notasi;
    }


    public String getMst_materai_harga() {return mst_materai_harga;}
    public void setMst_materai_harga(String mst_materai_harga) {
        this.mst_materai_harga = mst_materai_harga;
    }

    public String getMst_materai_admin() {return mst_materai_admin;}
    public void setMst_materai_admin(String mst_materai_admin) {
        this.mst_materai_admin = mst_materai_admin;
    }

    public String getMst_materai_total() {return mst_materai_total;}
    public void setMst_materai_total(String mst_materai_total) {
        this.mst_materai_total = mst_materai_total;
    }

    public String getMst_materai_poin() {return mst_materai_poin;}
    public void setMst_materai_poin(String mst_materai_poin) {
        this.mst_materai_poin = mst_materai_poin;
    }

    public String getMst_materai_urutan() {return mst_materai_urutan;}
    public void setMst_materai_urutan(String mst_materai_urutan) {
        this.mst_materai_urutan = mst_materai_urutan;
    }

    public String getMst_materai_status() {return mst_materai_status;}
    public void setMst_materai_status(String mst_materai_status) {
        this.mst_materai_status = mst_materai_status;
    }

}
