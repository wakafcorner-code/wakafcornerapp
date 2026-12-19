package com.wakafcorner.pro.MenuActivity.InboxActivity;


public class InboxModel {
    private String mst_inbox_kode;
    private String mst_inbox_user_kode;
    private String mst_inbox_jenis;
    private String mst_inbox_gambar;
    private String mst_inbox_judul;
    private String mst_inbox_isi;
    private String mst_inbox_tanggal;
    private String mst_inbox_status;


    public InboxModel() {
    }

    public InboxModel(String mst_inbox_kode,
                      String mst_inbox_user_kode,
                      String mst_inbox_jenis,
                      String mst_inbox_gambar,
                      String mst_inbox_judul,
                      String mst_inbox_isi,
                      String mst_inbox_tanggal,
                      String mst_inbox_status) {
        this.mst_inbox_kode = mst_inbox_kode;
        this.mst_inbox_user_kode = mst_inbox_user_kode;
        this.mst_inbox_jenis = mst_inbox_jenis;
        this.mst_inbox_gambar = mst_inbox_gambar;
        this.mst_inbox_judul = mst_inbox_judul;
        this.mst_inbox_isi = mst_inbox_isi;
        this.mst_inbox_tanggal = mst_inbox_tanggal;
        this.mst_inbox_status = mst_inbox_status;
    }

    public String getMst_inbox_kode() {
        return mst_inbox_kode;
    }

    public void setMst_inbox_kode(String mst_inbox_kode) {
        this.mst_inbox_kode = mst_inbox_kode;
    }

    public String getMst_inbox_user_kode() {
        return mst_inbox_user_kode;
    }

    public void setMst_inbox_user_kode(String mst_inbox_user_kode) {
        this.mst_inbox_user_kode = mst_inbox_user_kode;
    }

    public String getMst_inbox_jenis() {
        return mst_inbox_jenis;
    }

    public void setMst_inbox_jenis(String mst_inbox_jenis) {
        this.mst_inbox_jenis = mst_inbox_jenis;
    }

    public String getMst_inbox_gambar() {
        return mst_inbox_gambar;
    }

    public void setMst_inbox_gambar(String mst_inbox_gambar) {
        this.mst_inbox_gambar = mst_inbox_gambar;
    }

    public String getMst_inbox_judul() {
        return mst_inbox_judul;
    }

    public void setMst_inbox_judul(String mst_inbox_judul) {
        this.mst_inbox_judul = mst_inbox_judul;
    }

    public String getMst_inbox_isi() {
        return mst_inbox_isi;
    }

    public void setMst_inbox_isi(String mst_inbox_isi) {
        this.mst_inbox_isi = mst_inbox_isi;
    }

    public String getMst_inbox_tanggal() {
        return mst_inbox_tanggal;
    }

    public void setMst_inbox_tanggal(String mst_inbox_tanggal) {
        this.mst_inbox_tanggal = mst_inbox_tanggal;
    }

    public String getMst_inbox_status() {
        return mst_inbox_status;
    }

    public void setMst_inbox_status(String mst_inbox_status) {
        this.mst_inbox_status = mst_inbox_status;
    }

}
