package com.wakafcorner.pro.DompetDigital.DanaActivity.DanaPilihan;


public class DanaPilihanModel {
    private String mst_dana_kode;
    private String mst_dana_nama;
    private String mst_dana_keterangan;
    private String mst_dana_notasi;
    private String mst_dana_harga;
    private String mst_dana_admin;
    private String mst_dana_total;
    private String mst_dana_poin;
    private String mst_dana_urutan;
    private String mst_dana_status;


    public DanaPilihanModel() {
    }

    public DanaPilihanModel(String mst_dana_kode,
                            String mst_dana_nama,
                            String mst_dana_keterangan,
                            String mst_dana_notasi,
                            String mst_dana_harga,
                            String mst_dana_admin,
                            String mst_dana_total,
                            String mst_dana_poin,
                            String mst_dana_urutan,
                            String mst_dana_status) {
        this.mst_dana_kode = mst_dana_kode;
        this.mst_dana_nama = mst_dana_nama;
        this.mst_dana_keterangan = mst_dana_keterangan;
        this.mst_dana_notasi = mst_dana_notasi;
        this.mst_dana_harga = mst_dana_harga;
        this.mst_dana_admin = mst_dana_admin;
        this.mst_dana_total = mst_dana_total;
        this.mst_dana_poin = mst_dana_poin;
        this.mst_dana_urutan = mst_dana_urutan;
        this.mst_dana_status = mst_dana_status;
    }

    public String getMst_dana_kode() {
        return mst_dana_kode;
    }
    public void setMst_dana_kode(String mst_dana_kode) {
        this.mst_dana_kode = mst_dana_kode;
    }

    public String getMst_dana_nama() {
        return mst_dana_nama;
    }
    public void setMst_dana_nama(String mst_dana_nama) {
        this.mst_dana_nama = mst_dana_nama;
    }

    public String getMst_dana_keterangan() {
        return mst_dana_keterangan;
    }
    public void setMst_dana_keterangan(String mst_dana_keterangan) {
        this.mst_dana_keterangan = mst_dana_keterangan;
    }

    public String getMst_dana_notasi() {
        return mst_dana_notasi;
    }
    public void setMst_dana_notasi(String mst_dana_notasi) {
        this.mst_dana_notasi = mst_dana_notasi;
    }


    public String getMst_dana_harga() {return mst_dana_harga;}
    public void setMst_dana_harga(String mst_dana_harga) {
        this.mst_dana_harga = mst_dana_harga;
    }

    public String getMst_dana_admin() {return mst_dana_admin;}
    public void setMst_dana_admin(String mst_dana_admin) {
        this.mst_dana_admin = mst_dana_admin;
    }

    public String getMst_dana_total() {return mst_dana_total;}
    public void setMst_dana_total(String mst_dana_total) {
        this.mst_dana_total = mst_dana_total;
    }

    public String getMst_dana_poin() {return mst_dana_poin;}
    public void setMst_dana_poin(String mst_dana_poin) {
        this.mst_dana_poin = mst_dana_poin;
    }

    public String getMst_dana_urutan() {return mst_dana_urutan;}
    public void setMst_dana_urutan(String mst_dana_urutan) {
        this.mst_dana_urutan = mst_dana_urutan;
    }

    public String getMst_dana_status() {return mst_dana_status;}
    public void setMst_dana_status(String mst_dana_status) {
        this.mst_dana_status = mst_dana_status;
    }

}
