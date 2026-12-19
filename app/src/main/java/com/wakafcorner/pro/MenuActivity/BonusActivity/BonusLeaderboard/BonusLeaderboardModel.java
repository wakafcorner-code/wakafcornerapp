package com.wakafcorner.pro.MenuActivity.BonusActivity.BonusLeaderboard;


public class BonusLeaderboardModel {
    private String nomor;
    private String mst_user_nama_lengkap;
    private String mst_user_nomor_hp;
    private String mst_user_email;
    private String mst_poin_jumlah;


    public BonusLeaderboardModel() {
    }

    public BonusLeaderboardModel(String nomor,
                                 String mst_user_nama_lengkap,
                                 String mst_user_nomor_hp,
                                 String mst_user_email,
                                 String mst_poin_jumlah) {
        this.nomor = nomor;
        this.mst_user_nama_lengkap = mst_user_nama_lengkap;
        this.mst_user_nomor_hp = mst_user_nomor_hp;
        this.mst_user_email = mst_user_email;
        this.mst_poin_jumlah = mst_poin_jumlah;
    }

    public String getNomor() {
        return nomor;
    }

    public void setNomor(String nomor) {
        this.nomor = nomor;
    }

    public String getMst_user_nama_lengkap() {
        return mst_user_nama_lengkap;
    }

    public void setMst_user_nama_lengkap(String mst_user_nama_lengkap) {
        this.mst_user_nama_lengkap = mst_user_nama_lengkap;
    }

    public String getMst_user_nomor_hp() {
        return mst_user_nomor_hp;
    }

    public void setMst_user_nomor_hp(String mst_user_nomor_hp) {
        this.mst_user_nomor_hp = mst_user_nomor_hp;
    }

    public String getMst_user_email() {
        return mst_user_email;
    }

    public void setMst_user_email(String mst_user_email) {
        this.mst_user_email = mst_user_email;
    }

    public String getMst_poin_jumlah() {
        return mst_poin_jumlah;
    }

    public void setMst_poin_jumlah(String mst_poin_jumlah) {
        this.mst_poin_jumlah = mst_poin_jumlah;
    }

}
