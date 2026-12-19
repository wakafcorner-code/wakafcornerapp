package com.wakafcorner.pro.DompetDigital.LinkajaActivity.LinkajaPilihan;


public class LinkajaPilihanModel {
    private String mst_linkaja_kode;
    private String mst_linkaja_nama;
    private String mst_linkaja_keterangan;
    private String mst_linkaja_notasi;
    private String mst_linkaja_harga;
    private String mst_linkaja_admin;
    private String mst_linkaja_total;
    private String mst_linkaja_poin;
    private String mst_linkaja_urutan;
    private String mst_linkaja_status;


    public LinkajaPilihanModel() {
    }

    public LinkajaPilihanModel(String mst_linkaja_kode,
                               String mst_linkaja_nama,
                               String mst_linkaja_keterangan,
                               String mst_linkaja_notasi,
                               String mst_linkaja_harga,
                               String mst_linkaja_admin,
                               String mst_linkaja_total,
                               String mst_linkaja_poin,
                               String mst_linkaja_urutan,
                               String mst_linkaja_status) {
        this.mst_linkaja_kode = mst_linkaja_kode;
        this.mst_linkaja_nama = mst_linkaja_nama;
        this.mst_linkaja_keterangan = mst_linkaja_keterangan;
        this.mst_linkaja_notasi = mst_linkaja_notasi;
        this.mst_linkaja_harga = mst_linkaja_harga;
        this.mst_linkaja_admin = mst_linkaja_admin;
        this.mst_linkaja_total = mst_linkaja_total;
        this.mst_linkaja_poin = mst_linkaja_poin;
        this.mst_linkaja_urutan = mst_linkaja_urutan;
        this.mst_linkaja_status = mst_linkaja_status;
    }

    public String getMst_linkaja_kode() {
        return mst_linkaja_kode;
    }
    public void setMst_linkaja_kode(String mst_linkaja_kode) {
        this.mst_linkaja_kode = mst_linkaja_kode;
    }

    public String getMst_linkaja_nama() {
        return mst_linkaja_nama;
    }
    public void setMst_linkaja_nama(String mst_linkaja_nama) {
        this.mst_linkaja_nama = mst_linkaja_nama;
    }

    public String getMst_linkaja_keterangan() {
        return mst_linkaja_keterangan;
    }
    public void setMst_linkaja_keterangan(String mst_linkaja_keterangan) {
        this.mst_linkaja_keterangan = mst_linkaja_keterangan;
    }

    public String getMst_linkaja_notasi() {
        return mst_linkaja_notasi;
    }
    public void setMst_linkaja_notasi(String mst_linkaja_notasi) {
        this.mst_linkaja_notasi = mst_linkaja_notasi;
    }


    public String getMst_linkaja_harga() {return mst_linkaja_harga;}
    public void setMst_linkaja_harga(String mst_linkaja_harga) {
        this.mst_linkaja_harga = mst_linkaja_harga;
    }

    public String getMst_linkaja_admin() {return mst_linkaja_admin;}
    public void setMst_linkaja_admin(String mst_linkaja_admin) {
        this.mst_linkaja_admin = mst_linkaja_admin;
    }

    public String getMst_linkaja_total() {return mst_linkaja_total;}
    public void setMst_linkaja_total(String mst_linkaja_total) {
        this.mst_linkaja_total = mst_linkaja_total;
    }

    public String getMst_linkaja_poin() {return mst_linkaja_poin;}
    public void setMst_linkaja_poin(String mst_linkaja_poin) {
        this.mst_linkaja_poin = mst_linkaja_poin;
    }

    public String getMst_linkaja_urutan() {return mst_linkaja_urutan;}
    public void setMst_linkaja_urutan(String mst_linkaja_urutan) {
        this.mst_linkaja_urutan = mst_linkaja_urutan;
    }

    public String getMst_linkaja_status() {return mst_linkaja_status;}
    public void setMst_linkaja_status(String mst_linkaja_status) {
        this.mst_linkaja_status = mst_linkaja_status;
    }

}
