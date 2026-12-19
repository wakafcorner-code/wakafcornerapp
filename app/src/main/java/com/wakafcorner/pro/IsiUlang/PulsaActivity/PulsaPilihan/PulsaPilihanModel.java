package com.wakafcorner.pro.IsiUlang.PulsaActivity.PulsaPilihan;


public class PulsaPilihanModel {
    private String mst_pulsa_kode;
    private String mst_pulsa_operator;
    private String mst_pulsa_nama;
    private String mst_pulsa_keterangan;
    private String mst_pulsa_notasi;
    private String mst_pulsa_harga;
    private String mst_pulsa_admin;
    private String mst_pulsa_total;
    private String mst_pulsa_poin;
    private String mst_pulsa_urutan;
    private String mst_pulsa_status;


    public PulsaPilihanModel() {
    }

    public PulsaPilihanModel(String mst_pulsa_kode,
                             String mst_pulsa_operator,
                             String mst_pulsa_nama,
                             String mst_pulsa_keterangan,
                             String mst_pulsa_notasi,
                             String mst_pulsa_harga,
                             String mst_pulsa_admin,
                             String mst_pulsa_total,
                             String mst_pulsa_poin,
                             String mst_pulsa_urutan,
                             String mst_pulsa_status) {
        this.mst_pulsa_kode = mst_pulsa_kode;
        this.mst_pulsa_operator = mst_pulsa_operator;
        this.mst_pulsa_nama = mst_pulsa_nama;
        this.mst_pulsa_keterangan = mst_pulsa_keterangan;
        this.mst_pulsa_notasi = mst_pulsa_notasi;
        this.mst_pulsa_harga = mst_pulsa_harga;
        this.mst_pulsa_admin = mst_pulsa_admin;
        this.mst_pulsa_total = mst_pulsa_total;
        this.mst_pulsa_poin = mst_pulsa_poin;
        this.mst_pulsa_urutan = mst_pulsa_urutan;
        this.mst_pulsa_status = mst_pulsa_status;
    }

    public String getMst_pulsa_kode() {
        return mst_pulsa_kode;
    }
    public void setMst_pulsa_kode(String mst_pulsa_kode) {
        this.mst_pulsa_kode = mst_pulsa_kode;
    }

    public String getMst_pulsa_operator() {
        return mst_pulsa_operator;
    }
    public void setMst_pulsa_operator(String mst_pulsa_operator) {
        this.mst_pulsa_operator = mst_pulsa_operator;
    }

    public String getMst_pulsa_nama() {
        return mst_pulsa_nama;
    }
    public void setMst_pulsa_nama(String mst_pulsa_nama) {
        this.mst_pulsa_nama = mst_pulsa_nama;
    }

    public String getMst_pulsa_keterangan() {
        return mst_pulsa_keterangan;
    }
    public void setMst_pulsa_keterangan(String mst_pulsa_keterangan) {
        this.mst_pulsa_keterangan = mst_pulsa_keterangan;
    }

    public String getMst_pulsa_notasi() {
        return mst_pulsa_notasi;
    }
    public void setMst_pulsa_notasi(String mst_pulsa_notasi) {
        this.mst_pulsa_notasi = mst_pulsa_notasi;
    }


    public String getMst_pulsa_harga() {return mst_pulsa_harga;}
    public void setMst_pulsa_harga(String mst_pulsa_harga) {
        this.mst_pulsa_harga = mst_pulsa_harga;
    }

    public String getMst_pulsa_admin() {return mst_pulsa_admin;}
    public void setMst_pulsa_admin(String mst_pulsa_admin) {
        this.mst_pulsa_admin = mst_pulsa_admin;
    }

    public String getMst_pulsa_total() {return mst_pulsa_total;}
    public void setMst_pulsa_total(String mst_pulsa_total) {
        this.mst_pulsa_total = mst_pulsa_total;
    }

    public String getMst_pulsa_poin() {return mst_pulsa_poin;}
    public void setMst_pulsa_poin(String mst_pulsa_poin) {
        this.mst_pulsa_poin = mst_pulsa_poin;
    }

    public String getMst_pulsa_urutan() {return mst_pulsa_urutan;}
    public void setMst_pulsa_urutan(String mst_pulsa_urutan) {
        this.mst_pulsa_urutan = mst_pulsa_urutan;
    }

    public String getMst_pulsa_status() {return mst_pulsa_status;}
    public void setMst_pulsa_status(String mst_pulsa_status) {
        this.mst_pulsa_status = mst_pulsa_status;
    }

}
