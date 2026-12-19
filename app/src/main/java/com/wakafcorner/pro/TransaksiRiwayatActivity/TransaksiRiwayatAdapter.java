package com.wakafcorner.pro.TransaksiRiwayatActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.DepositActivity.DepositDetailActivity;
import com.wakafcorner.pro.DepositActivity.DepositRincianActivity;
import com.wakafcorner.pro.BayarTagihan.BpjsActivity.BpjsDetailActivity;
import com.wakafcorner.pro.BayarTagihan.GasActivity.GasDetailActivity;
import com.wakafcorner.pro.BayarTagihan.HpActivity.HpDetailActivity;
import com.wakafcorner.pro.BayarTagihan.InternetActivity.InternetDetailActivity;
import com.wakafcorner.pro.BayarTagihan.MultifinanceActivity.MultifinanceDetailActivity;
import com.wakafcorner.pro.BayarTagihan.PbbActivity.PbbDetailActivity;
import com.wakafcorner.pro.BayarTagihan.PdamActivity.PdamDetailActivity;
import com.wakafcorner.pro.BayarTagihan.PlnActivity.PlnDetailActivity;
import com.wakafcorner.pro.BayarTagihan.TvActivity.TvDetailActivity;
import com.wakafcorner.pro.DompetDigital.DanaActivity.DanaDetailActivity;
import com.wakafcorner.pro.DompetDigital.DokuActivity.DokuDetailActivity;
import com.wakafcorner.pro.DompetDigital.GopayActivity.GopayDetailActivity;
import com.wakafcorner.pro.DompetDigital.GrabActivity.GrabDetailActivity;
import com.wakafcorner.pro.DompetDigital.IsakuActivity.IsakuDetailActivity;
import com.wakafcorner.pro.DompetDigital.LinkajaActivity.LinkajaDetailActivity;
import com.wakafcorner.pro.DompetDigital.MaximActivity.MaximDetailActivity;
import com.wakafcorner.pro.DompetDigital.OvoActivity.OvoDetailActivity;
import com.wakafcorner.pro.DompetDigital.SakukuActivity.SakukuDetailActivity;
import com.wakafcorner.pro.DompetDigital.ShopeepayActivity.ShopeepayDetailActivity;
import com.wakafcorner.pro.IsiUlang.GameActivity.GameDetailActivity;
import com.wakafcorner.pro.IsiUlang.MasaAktifActivity.MasaAktifDetailActivity;
import com.wakafcorner.pro.IsiUlang.PaketDataActivity.PaketDataDetailActivity;
import com.wakafcorner.pro.IsiUlang.PaketNelfonActivity.PaketNelfonDetailActivity;
import com.wakafcorner.pro.IsiUlang.PaketSmsActivity.PaketSmsDetailActivity;
import com.wakafcorner.pro.IsiUlang.PulsaActivity.PulsaDetailActivity;
import com.wakafcorner.pro.IsiUlang.PulsaTransferActivity.PulsaTransferDetailActivity;
import com.wakafcorner.pro.IsiUlang.TokenPlnActivity.TokenPlnDetailActivity;
import com.wakafcorner.pro.MenuActivity.BonusActivity.BonusDetailActivity;
import com.wakafcorner.pro.SaldoDriver.GojekDriverActivity.GojekDriverDetailActivity;
import com.wakafcorner.pro.SaldoDriver.GrabDriverActivity.GrabDriverDetailActivity;
import com.wakafcorner.pro.SaldoDriver.MaximDriverActivity.MaximDriverDetailActivity;
import com.wakafcorner.pro.SaldoDriver.ShopeeDriverActivity.ShopeeDriverDetailActivity;
import com.wakafcorner.pro.UangElektronikActivity.BrizziActivity.BrizziDetailActivity;
import com.wakafcorner.pro.UangElektronikActivity.EmoneyActivity.EmoneyDetailActivity;
import com.wakafcorner.pro.UangElektronikActivity.TapcashActivity.TapcashDetailActivity;
import com.wakafcorner.pro.Voucher.AlfamartActivity.AlfamartDetailActivity;
import com.wakafcorner.pro.Voucher.AxisActivity.AxisDetailActivity;
import com.wakafcorner.pro.Voucher.BukalapakActivity.BukalapakDetailActivity;
import com.wakafcorner.pro.Voucher.ByuActivity.ByuDetailActivity;
import com.wakafcorner.pro.Voucher.GoogleplayActivity.GoogleplayDetailActivity;
import com.wakafcorner.pro.Voucher.IndomaretActivity.IndomaretDetailActivity;
import com.wakafcorner.pro.Voucher.IndosatActivity.IndosatDetailActivity;
import com.wakafcorner.pro.Voucher.MateraiActivity.MateraiDetailActivity;
import com.wakafcorner.pro.Voucher.MtixActivity.MtixDetailActivity;
import com.wakafcorner.pro.Voucher.SmartfrenActivity.SmartfrenDetailActivity;
import com.wakafcorner.pro.Voucher.SpotifyActivity.SpotifyDetailActivity;
import com.wakafcorner.pro.Voucher.TelkomselActivity.TelkomselDetailActivity;
import com.wakafcorner.pro.Voucher.TixidActivity.TixidDetailActivity;
import com.wakafcorner.pro.Voucher.TokopediaActivity.TokopediaDetailActivity;
import com.wakafcorner.pro.Voucher.TravelokaActivity.TravelokaDetailActivity;
import com.wakafcorner.pro.Voucher.TriActivity.TriDetailActivity;
import com.wakafcorner.pro.Voucher.UnipinActivity.UnipinDetailActivity;
import com.wakafcorner.pro.Voucher.VidioActivity.VidioDetailActivity;
import com.wakafcorner.pro.Voucher.VoucherActivity.VoucherDetailActivity;
import com.wakafcorner.pro.Voucher.WifiidActivity.WifiidDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.TransferActivity.TransferDetailActivity;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Voucher.XlActivity.XlDetailActivity;
import com.squareup.picasso.Picasso;

import java.util.List;

public class TransaksiRiwayatAdapter extends RecyclerView.Adapter<TransaksiRiwayatAdapter.Holder> {

    private List<TransaksiRiwayatModel> mListData;
    private Context mContext;


    public TransaksiRiwayatAdapter(List<TransaksiRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_transaksi, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TransaksiRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_transaksi_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_transaksi_icon);

        holder.txt_trx_transaksi_status.setText(model.getTrx_transaksi_status());
        holder.txt_trx_transaksi_nama.setText(model.getTrx_transaksi_nama());
        holder.txt_trx_transaksi_jumlah.setText("Rp " + model.getTrx_transaksi_jumlah());
        holder.txt_trx_transaksi_nomor.setText(model.getTrx_transaksi_nomor());
        holder.txt_trx_transaksi_tanggal.setText(model.getTrx_transaksi_tanggal());

        if (model.getTrx_transaksi_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_transaksi_notasi.setText(model.getTrx_transaksi_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_transaksi_notasi.setText(model.getTrx_transaksi_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //DEPOSIT
                if (model.getTrx_transaksi_kategori().equals("Deposit")) {
                    if (model.getTrx_transaksi_rc().equals("0")) {
                        try {
                            Intent in = new Intent(mContext, DepositRincianActivity.class);
                            in.putExtra("trx_deposit_kode", model.getTrx_transaksi_kode());
                            in.putExtra("trx_deposit_tripay_reference", model.getTrx_transaksi_nomor());
                            mContext.startActivity(in);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
                    } else {
                        try {
                            Intent in = new Intent(mContext, DepositDetailActivity.class);
                            in.putExtra("trx_deposit_kode", model.getTrx_transaksi_kode());
                            mContext.startActivity(in);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
                    }
                }

                //TRANSFER
                if (model.getTrx_transaksi_kategori().equals("Transfer")) {
                    try {
                        Intent in = new Intent(mContext, TransferDetailActivity.class);
                        in.putExtra("trx_transfer_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //BONUS
                if (model.getTrx_transaksi_kategori().equals("Bonus")) {
                    try {
                        Intent in = new Intent(mContext, BonusDetailActivity.class);
                        in.putExtra("trx_bonus_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //PULSA
                if (model.getTrx_transaksi_kategori().equals("Pulsa")) {
                    try {
                        Intent in = new Intent(mContext, PulsaDetailActivity.class);
                        in.putExtra("trx_pulsa_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }


                //PAKET DATA
                if (model.getTrx_transaksi_kategori().equals("Paket Data")) {
                    try {
                        Intent in = new Intent(mContext, PaketDataDetailActivity.class);
                        in.putExtra("trx_paket_data_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //PAKET NELFON
                if (model.getTrx_transaksi_kategori().equals("Paket Nelfon")) {
                    try {
                        Intent in = new Intent(mContext, PaketNelfonDetailActivity.class);
                        in.putExtra("trx_paket_nelfon_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //PAKET SMS
                if (model.getTrx_transaksi_kategori().equals("Paket SMS")) {
                    try {
                        Intent in = new Intent(mContext, PaketSmsDetailActivity.class);
                        in.putExtra("trx_paket_sms_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TOKEN PLN
                if (model.getTrx_transaksi_kategori().equals("Token PLN")) {
                    try {
                        Intent in = new Intent(mContext, TokenPlnDetailActivity.class);
                        in.putExtra("trx_token_pln_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //MASA AKTIF
                if (model.getTrx_transaksi_kategori().equals("Masa Aktif")) {
                    try {
                        Intent in = new Intent(mContext, MasaAktifDetailActivity.class);
                        in.putExtra("trx_masa_aktif_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //PULSA TRANSFER
                if (model.getTrx_transaksi_kategori().equals("Pulsa Transfer")) {
                    try {
                        Intent in = new Intent(mContext, PulsaTransferDetailActivity.class);
                        in.putExtra("trx_pulsa_transfer_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GAME
                if (model.getTrx_transaksi_kategori().equals("Emoney Lainnya")) {
                    try {
                        Intent in = new Intent(mContext, com.wakafcorner.pro.DompetDigital.EmoneyActivity.EmoneyDetailActivity.class);
                        in.putExtra("trx_emoney_lainnya_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GAME
                if (model.getTrx_transaksi_kategori().equals("Game")) {
                    try {
                        Intent in = new Intent(mContext, GameDetailActivity.class);
                        in.putExtra("trx_game_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TELKOMSEL
                if (model.getTrx_transaksi_kategori().equals("Telkomsel")) {
                    try {
                        Intent in = new Intent(mContext, TelkomselDetailActivity.class);
                        in.putExtra("trx_voucher_telkomsel_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //INDOSAT
                if (model.getTrx_transaksi_kategori().equals("Indosat")) {
                    try {
                        Intent in = new Intent(mContext, IndosatDetailActivity.class);
                        in.putExtra("trx_voucher_indosat_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //AXIS
                if (model.getTrx_transaksi_kategori().equals("Axis")) {
                    try {
                        Intent in = new Intent(mContext, AxisDetailActivity.class);
                        in.putExtra("trx_voucher_axis_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //SMARTFREN
                if (model.getTrx_transaksi_kategori().equals("Smartfren")) {
                    try {
                        Intent in = new Intent(mContext, SmartfrenDetailActivity.class);
                        in.putExtra("trx_voucher_smartfren_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TRI
                if (model.getTrx_transaksi_kategori().equals("Tri")) {
                    try {
                        Intent in = new Intent(mContext, TriDetailActivity.class);
                        in.putExtra("trx_voucher_tri_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //XL
                if (model.getTrx_transaksi_kategori().equals("XL")) {
                    try {
                        Intent in = new Intent(mContext, XlDetailActivity.class);
                        in.putExtra("trx_voucher_xl_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }


                //BYU
                if (model.getTrx_transaksi_kategori().equals("ByU")) {
                    try {
                        Intent in = new Intent(mContext, ByuDetailActivity.class);
                        in.putExtra("trx_voucher_byu_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //VOUCHER
                if (model.getTrx_transaksi_kategori().equals("Voucher")) {
                    try {
                        Intent in = new Intent(mContext, VoucherDetailActivity.class);
                        in.putExtra("trx_voucher_lainnya_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //==================================================================================

                //BPJS
                if (model.getTrx_transaksi_kategori().equals("BPJS")) {
                    try {
                        Intent in = new Intent(mContext, BpjsDetailActivity.class);
                        in.putExtra("trx_bpjs_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //HP
                if (model.getTrx_transaksi_kategori().equals("HP")) {
                    try {
                        Intent in = new Intent(mContext, HpDetailActivity.class);
                        in.putExtra("trx_hp_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TV
                if (model.getTrx_transaksi_kategori().equals("TV")) {
                    try {
                        Intent in = new Intent(mContext, TvDetailActivity.class);
                        in.putExtra("trx_tv_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //PLN
                if (model.getTrx_transaksi_kategori().equals("PLN")) {
                    try {
                        Intent in = new Intent(mContext, PlnDetailActivity.class);
                        in.putExtra("trx_pln_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //INTERNET
                if (model.getTrx_transaksi_kategori().equals("Internet")) {
                    try {
                        Intent in = new Intent(mContext, InternetDetailActivity.class);
                        in.putExtra("trx_internet_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //MULTIFINANCE
                if (model.getTrx_transaksi_kategori().equals("Multifinance")) {
                    try {
                        Intent in = new Intent(mContext, MultifinanceDetailActivity.class);
                        in.putExtra("trx_multifinance_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //PDAM
                if (model.getTrx_transaksi_kategori().equals("PDAM")) {
                    try {
                        Intent in = new Intent(mContext, PdamDetailActivity.class);
                        in.putExtra("trx_pdam_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //PBB
                if (model.getTrx_transaksi_kategori().equals("PBB")) {
                    try {
                        Intent in = new Intent(mContext, PbbDetailActivity.class);
                        in.putExtra("trx_pbb_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GAS
                if (model.getTrx_transaksi_kategori().equals("GAS")) {
                    try {
                        Intent in = new Intent(mContext, GasDetailActivity.class);
                        in.putExtra("trx_gas_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GOPAY
                if (model.getTrx_transaksi_kategori().equals("Gopay")) {
                    try {
                        Intent in = new Intent(mContext, GopayDetailActivity.class);
                        in.putExtra("trx_gopay_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //OVO
                if (model.getTrx_transaksi_kategori().equals("OVO")) {
                    try {
                        Intent in = new Intent(mContext, OvoDetailActivity.class);
                        in.putExtra("trx_ovo_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //LINKAJA
                if (model.getTrx_transaksi_kategori().equals("LinkAja")) {
                    try {
                        Intent in = new Intent(mContext, LinkajaDetailActivity.class);
                        in.putExtra("trx_linkaja_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }


                //MAXIM
                if (model.getTrx_transaksi_kategori().equals("Maxim")) {
                    try {
                        Intent in = new Intent(mContext, MaximDetailActivity.class);
                        in.putExtra("trx_maxim_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //DANA
                if (model.getTrx_transaksi_kategori().equals("Dana")) {
                    try {
                        Intent in = new Intent(mContext, DanaDetailActivity.class);
                        in.putExtra("trx_dana_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //SHOPEEPAY
                if (model.getTrx_transaksi_kategori().equals("ShopeePay")) {
                    try {
                        Intent in = new Intent(mContext, ShopeepayDetailActivity.class);
                        in.putExtra("trx_shopeepay_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //DOKU
                if (model.getTrx_transaksi_kategori().equals("Doku")) {
                    try {
                        Intent in = new Intent(mContext, DokuDetailActivity.class);
                        in.putExtra("trx_doku_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GRAB
                if (model.getTrx_transaksi_kategori().equals("Grab")) {
                    try {
                        Intent in = new Intent(mContext, GrabDetailActivity.class);
                        in.putExtra("trx_grab_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //SAKUKU
                if (model.getTrx_transaksi_kategori().equals("Sakuku")) {
                    try {
                        Intent in = new Intent(mContext, SakukuDetailActivity.class);
                        in.putExtra("trx_sakuku_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //ISAKU
                if (model.getTrx_transaksi_kategori().equals("Isaku")) {
                    try {
                        Intent in = new Intent(mContext, IsakuDetailActivity.class);
                        in.putExtra("trx_isaku_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GOJEK DRIVER
                if (model.getTrx_transaksi_kategori().equals("Gojek Driver")) {
                    try {
                        Intent in = new Intent(mContext, GojekDriverDetailActivity.class);
                        in.putExtra("trx_gojek_driver_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //MAXIM DRIVER
                if (model.getTrx_transaksi_kategori().equals("Maxim Driver")) {
                    try {
                        Intent in = new Intent(mContext, MaximDriverDetailActivity.class);
                        in.putExtra("trx_maxim_driver_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GRAB DRIVER
                if (model.getTrx_transaksi_kategori().equals("Grab Driver")) {
                    try {
                        Intent in = new Intent(mContext, GrabDriverDetailActivity.class);
                        in.putExtra("trx_grab_driver_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //SHOPEE DRIVER
                if (model.getTrx_transaksi_kategori().equals("Shopee Driver")) {
                    try {
                        Intent in = new Intent(mContext, ShopeeDriverDetailActivity.class);
                        in.putExtra("trx_shopee_driver_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //INDOMARET
                if (model.getTrx_transaksi_kategori().equals("Indomaret")) {
                    try {
                        Intent in = new Intent(mContext, IndomaretDetailActivity.class);
                        in.putExtra("trx_indomaret_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //ALFAMART
                if (model.getTrx_transaksi_kategori().equals("Alfamart")) {
                    try {
                        Intent in = new Intent(mContext, AlfamartDetailActivity.class);
                        in.putExtra("trx_alfamart_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TOKOPEDIA
                if (model.getTrx_transaksi_kategori().equals("Tokopedia")) {
                    try {
                        Intent in = new Intent(mContext, TokopediaDetailActivity.class);
                        in.putExtra("trx_tokopedia_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //MATERAI
                if (model.getTrx_transaksi_kategori().equals("Materai")) {
                    try {
                        Intent in = new Intent(mContext, MateraiDetailActivity.class);
                        in.putExtra("trx_materai_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TRAVELOKA
                if (model.getTrx_transaksi_kategori().equals("Traveloka")) {
                    try {
                        Intent in = new Intent(mContext, TravelokaDetailActivity.class);
                        in.putExtra("trx_traveloka_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //M-TIX
                if (model.getTrx_transaksi_kategori().equals("Mtix")) {
                    try {
                        Intent in = new Intent(mContext, MtixDetailActivity.class);
                        in.putExtra("trx_mtix_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TIX-ID
                if (model.getTrx_transaksi_kategori().equals("Tixid")) {
                    try {
                        Intent in = new Intent(mContext, TixidDetailActivity.class);
                        in.putExtra("trx_tixid_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //SPOTIFY
                if (model.getTrx_transaksi_kategori().equals("Spotify")) {
                    try {
                        Intent in = new Intent(mContext, SpotifyDetailActivity.class);
                        in.putExtra("trx_spotify_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //GOOGLEPLAY
                if (model.getTrx_transaksi_kategori().equals("Googleplay")) {
                    try {
                        Intent in = new Intent(mContext, GoogleplayDetailActivity.class);
                        in.putExtra("trx_googleplay_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //VIDIO
                if (model.getTrx_transaksi_kategori().equals("Vidio")) {
                    try {
                        Intent in = new Intent(mContext, VidioDetailActivity.class);
                        in.putExtra("trx_vidio_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //UNIPIN
                if (model.getTrx_transaksi_kategori().equals("Unipin")) {
                    try {
                        Intent in = new Intent(mContext, UnipinDetailActivity.class);
                        in.putExtra("trx_unipin_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //WIFI ID
                if (model.getTrx_transaksi_kategori().equals("Wifiid")) {
                    try {
                        Intent in = new Intent(mContext, WifiidDetailActivity.class);
                        in.putExtra("trx_wifiid_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //BUKALAPAK
                if (model.getTrx_transaksi_kategori().equals("Bukalapak")) {
                    try {
                        Intent in = new Intent(mContext, BukalapakDetailActivity.class);
                        in.putExtra("trx_bukalapak_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //EMONEY
                if (model.getTrx_transaksi_kategori().equals("Emoney")) {
                    try {
                        Intent in = new Intent(mContext, EmoneyDetailActivity.class);
                        in.putExtra("trx_emoney_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //TAP CASH
                if (model.getTrx_transaksi_kategori().equals("Tapcash")) {
                    try {
                        Intent in = new Intent(mContext, TapcashDetailActivity.class);
                        in.putExtra("trx_tapcash_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                //BRIZZI
                if (model.getTrx_transaksi_kategori().equals("Brizzi")) {
                    try {
                        Intent in = new Intent(mContext, BrizziDetailActivity.class);
                        in.putExtra("trx_brizzi_kode", model.getTrx_transaksi_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

            }
        });


    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_riwayat;
        ImageView img_trx_transaksi_icon;
        TextView txt_trx_transaksi_status;
        TextView txt_trx_transaksi_nama;
        TextView txt_trx_transaksi_jumlah;
        TextView txt_trx_transaksi_nomor;
        TextView txt_trx_transaksi_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_transaksi_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_transaksi_icon = itemView.findViewById(R.id.img_trx_transaksi_icon);
            txt_trx_transaksi_status = itemView.findViewById(R.id.txt_trx_transaksi_status);
            txt_trx_transaksi_nama = itemView.findViewById(R.id.txt_trx_transaksi_nama);
            txt_trx_transaksi_jumlah = itemView.findViewById(R.id.txt_trx_transaksi_jumlah);
            txt_trx_transaksi_nomor = itemView.findViewById(R.id.txt_trx_transaksi_nomor);
            txt_trx_transaksi_tanggal = itemView.findViewById(R.id.txt_trx_transaksi_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_transaksi_notasi = itemView.findViewById(R.id.txt_trx_transaksi_notasi);
        }
    }

}
