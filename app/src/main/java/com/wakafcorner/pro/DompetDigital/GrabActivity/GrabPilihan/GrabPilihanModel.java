package com.wakafcorner.pro.DompetDigital.GrabActivity.GrabPilihan;


public class GrabPilihanModel {
    private String mst_grab_kode;
    private String mst_grab_nama;
    private String mst_grab_keterangan;
    private String mst_grab_notasi;
    private String mst_grab_harga;
    private String mst_grab_admin;
    private String mst_grab_total;
    private String mst_grab_poin;
    private String mst_grab_urutan;
    private String mst_grab_status;


    public GrabPilihanModel() {
    }

    public GrabPilihanModel(String mst_grab_kode,
                            String mst_grab_nama,
                            String mst_grab_keterangan,
                            String mst_grab_notasi,
                            String mst_grab_harga,
                            String mst_grab_admin,
                            String mst_grab_total,
                            String mst_grab_poin,
                            String mst_grab_urutan,
                            String mst_grab_status) {
        this.mst_grab_kode = mst_grab_kode;
        this.mst_grab_nama = mst_grab_nama;
        this.mst_grab_keterangan = mst_grab_keterangan;
        this.mst_grab_notasi = mst_grab_notasi;
        this.mst_grab_harga = mst_grab_harga;
        this.mst_grab_admin = mst_grab_admin;
        this.mst_grab_total = mst_grab_total;
        this.mst_grab_poin = mst_grab_poin;
        this.mst_grab_urutan = mst_grab_urutan;
        this.mst_grab_status = mst_grab_status;
    }

    public String getMst_grab_kode() {
        return mst_grab_kode;
    }
    public void setMst_grab_kode(String mst_grab_kode) {
        this.mst_grab_kode = mst_grab_kode;
    }

    public String getMst_grab_nama() {
        return mst_grab_nama;
    }
    public void setMst_grab_nama(String mst_grab_nama) {
        this.mst_grab_nama = mst_grab_nama;
    }

    public String getMst_grab_keterangan() {
        return mst_grab_keterangan;
    }
    public void setMst_grab_keterangan(String mst_grab_keterangan) {
        this.mst_grab_keterangan = mst_grab_keterangan;
    }

    public String getMst_grab_notasi() {
        return mst_grab_notasi;
    }
    public void setMst_grab_notasi(String mst_grab_notasi) {
        this.mst_grab_notasi = mst_grab_notasi;
    }


    public String getMst_grab_harga() {return mst_grab_harga;}
    public void setMst_grab_harga(String mst_grab_harga) {
        this.mst_grab_harga = mst_grab_harga;
    }

    public String getMst_grab_admin() {return mst_grab_admin;}
    public void setMst_grab_admin(String mst_grab_admin) {
        this.mst_grab_admin = mst_grab_admin;
    }

    public String getMst_grab_total() {return mst_grab_total;}
    public void setMst_grab_total(String mst_grab_total) {
        this.mst_grab_total = mst_grab_total;
    }

    public String getMst_grab_poin() {return mst_grab_poin;}
    public void setMst_grab_poin(String mst_grab_poin) {
        this.mst_grab_poin = mst_grab_poin;
    }

    public String getMst_grab_urutan() {return mst_grab_urutan;}
    public void setMst_grab_urutan(String mst_grab_urutan) {
        this.mst_grab_urutan = mst_grab_urutan;
    }

    public String getMst_grab_status() {return mst_grab_status;}
    public void setMst_grab_status(String mst_grab_status) {
        this.mst_grab_status = mst_grab_status;
    }

}
