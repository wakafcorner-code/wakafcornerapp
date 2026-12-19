package com.wakafcorner.pro.Voucher.MtixActivity.MtixPilihan;


public class MtixPilihanModel {
    private String mst_mtix_kode;
    private String mst_mtix_nama;
    private String mst_mtix_keterangan;
    private String mst_mtix_notasi;
    private String mst_mtix_harga;
    private String mst_mtix_admin;
    private String mst_mtix_total;
    private String mst_mtix_poin;
    private String mst_mtix_urutan;
    private String mst_mtix_status;


    public MtixPilihanModel() {
    }

    public MtixPilihanModel(String mst_mtix_kode,
                            String mst_mtix_nama,
                            String mst_mtix_keterangan,
                            String mst_mtix_notasi,
                            String mst_mtix_harga,
                            String mst_mtix_admin,
                            String mst_mtix_total,
                            String mst_mtix_poin,
                            String mst_mtix_urutan,
                            String mst_mtix_status) {
        this.mst_mtix_kode = mst_mtix_kode;
        this.mst_mtix_nama = mst_mtix_nama;
        this.mst_mtix_keterangan = mst_mtix_keterangan;
        this.mst_mtix_notasi = mst_mtix_notasi;
        this.mst_mtix_harga = mst_mtix_harga;
        this.mst_mtix_admin = mst_mtix_admin;
        this.mst_mtix_total = mst_mtix_total;
        this.mst_mtix_poin = mst_mtix_poin;
        this.mst_mtix_urutan = mst_mtix_urutan;
        this.mst_mtix_status = mst_mtix_status;
    }

    public String getMst_mtix_kode() {
        return mst_mtix_kode;
    }
    public void setMst_mtix_kode(String mst_mtix_kode) {
        this.mst_mtix_kode = mst_mtix_kode;
    }

    public String getMst_mtix_nama() {
        return mst_mtix_nama;
    }
    public void setMst_mtix_nama(String mst_mtix_nama) {
        this.mst_mtix_nama = mst_mtix_nama;
    }

    public String getMst_mtix_keterangan() {
        return mst_mtix_keterangan;
    }
    public void setMst_mtix_keterangan(String mst_mtix_keterangan) {
        this.mst_mtix_keterangan = mst_mtix_keterangan;
    }

    public String getMst_mtix_notasi() {
        return mst_mtix_notasi;
    }
    public void setMst_mtix_notasi(String mst_mtix_notasi) {
        this.mst_mtix_notasi = mst_mtix_notasi;
    }


    public String getMst_mtix_harga() {return mst_mtix_harga;}
    public void setMst_mtix_harga(String mst_mtix_harga) {
        this.mst_mtix_harga = mst_mtix_harga;
    }

    public String getMst_mtix_admin() {return mst_mtix_admin;}
    public void setMst_mtix_admin(String mst_mtix_admin) {
        this.mst_mtix_admin = mst_mtix_admin;
    }

    public String getMst_mtix_total() {return mst_mtix_total;}
    public void setMst_mtix_total(String mst_mtix_total) {
        this.mst_mtix_total = mst_mtix_total;
    }

    public String getMst_mtix_poin() {return mst_mtix_poin;}
    public void setMst_mtix_poin(String mst_mtix_poin) {
        this.mst_mtix_poin = mst_mtix_poin;
    }

    public String getMst_mtix_urutan() {return mst_mtix_urutan;}
    public void setMst_mtix_urutan(String mst_mtix_urutan) {
        this.mst_mtix_urutan = mst_mtix_urutan;
    }

    public String getMst_mtix_status() {return mst_mtix_status;}
    public void setMst_mtix_status(String mst_mtix_status) {
        this.mst_mtix_status = mst_mtix_status;
    }

}
