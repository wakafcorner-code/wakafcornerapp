package com.wakafcorner.pro.Utility.Print;

import android.Manifest;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.dantsu.escposprinter.connection.DeviceConnection;
import com.dantsu.escposprinter.connection.bluetooth.BluetoothConnection;
import com.dantsu.escposprinter.connection.bluetooth.BluetoothPrintersConnections;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.R;

import java.util.ArrayList;
import java.util.List;

public class Print {
    //UKURAN KERTAS
    private static float paperWidth = 48f;
    private static int charsPerLine = 32;

    public static PrintKonfigurasi getAsyncEscPosPrinter(DeviceConnection printerConnection, String data) {
        PrintKonfigurasi printer = new PrintKonfigurasi(printerConnection, 203, paperWidth, charsPerLine);
        return printer.addTextToPrint(data);
    }

    //PERMISSION
    private static BluetoothConnection bluetoothConnection = null;
    public static final int PERMISSION_BLUETOOTH = 1;
    public static final int PERMISSION_BLUETOOTH_ADMIN = 2;
    public static final int PERMISSION_BLUETOOTH_CONNECT = 3;
    public static final int PERMISSION_BLUETOOTH_SCAN = 4;

    //CARI PRINTER
    public static void aksi_cari_bluetooth(Context context, String data) {
        try {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH}, PERMISSION_BLUETOOTH);
            } else if (ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_ADMIN) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_ADMIN}, PERMISSION_BLUETOOTH_ADMIN);
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_CONNECT}, PERMISSION_BLUETOOTH_CONNECT);
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_SCAN}, PERMISSION_BLUETOOTH_SCAN);
            } else {
                View popupView = ((Activity) context).getLayoutInflater().inflate(R.layout.list_item_pilihan_bluetooth, null);

                final PopupWindow popupWindow = new PopupWindow(popupView,
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        true);

                RadioGroup radioGroupPaperSize = popupView.findViewById(R.id.radio_group_paper_size);
                ListView bluetoothListView = popupView.findViewById(R.id.list_bluetooth_devices);
                CardView buttonConfirm = popupView.findViewById(R.id.btn_print_struk);

                final String appPackageName = "ru.a402d.rawbtprinter";
                PackageManager pm = context.getPackageManager();

                // check app installed
                PackageInfo pi = null;
                if (pm != null) {
                    try {
                        pi = pm.getPackageInfo(appPackageName, 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                    }
                }


                BluetoothConnection[] bluetoothDevicesList = (new BluetoothPrintersConnections()).getList();
                if (bluetoothDevicesList != null && bluetoothDevicesList.length > 0) {
                    List<String> bluetoothDeviceNames = new ArrayList<>();
                    for (BluetoothConnection device : bluetoothDevicesList) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                            bluetoothDeviceNames.add(device.getDevice().getAlias());
                        } else {
                            bluetoothDeviceNames.add(device.getDevice().getName());
                        }
                    }

                    if (pi != null) {
                        bluetoothDeviceNames.add("RawBT");
                    }

                    boolean rawBtInstalled = (pi != null);

                    ArrayAdapter<String> bluetoothAdapter = new ArrayAdapter<>(context, android.R.layout.simple_list_item_1, bluetoothDeviceNames);
                    bluetoothListView.setAdapter(bluetoothAdapter);

                    bluetoothListView.setOnItemClickListener((parent, view, position, id) -> {
                        if (rawBtInstalled && position == bluetoothDeviceNames.size() - 1) {
                            try {

                                int selectedId = radioGroupPaperSize.getCheckedRadioButtonId();

                                if (selectedId == R.id.radio_58mm) {
                                    paperWidth = 58f;
                                    charsPerLine = 42;
                                } else if (selectedId == R.id.radio_48mm){
                                    paperWidth = 48f;
                                    charsPerLine = 32;
                                } else if (selectedId == R.id.radio_80mm) {
                                    paperWidth = 80f;
                                    charsPerLine = 48;
                                }

                                Intent intent = new Intent(Intent.ACTION_SEND);
                                intent.setPackage("ru.a402d.rawbtprinter");
                                intent.setType("text/plain");
                                intent.putExtra(Intent.EXTRA_TEXT, format_struk(data, charsPerLine));
                                context.startActivity(Intent.createChooser(intent, "Pilih aplikasi untuk mencetak"));
                            } catch (ActivityNotFoundException e) {
                                e.printStackTrace();
                                Toast.makeText(context, "RawBT tidak ditemukan!", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            bluetoothConnection = bluetoothDevicesList[position];
                            Toast.makeText(context, "Printer bluetooth dipilih ~ " + bluetoothDeviceNames.get(position), Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    // JIKA TIDAK ADA BLUETOOTH YANG TERKONEKSI
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                    alertDialog.setTitle("Hubungkan ke printer");
                    alertDialog.setMessage("Silahkan hubungkan ke printer bluetooth terlebih dahulu. Disarankan menggunakan printer dengan ukuran kertas 48MM / 58MM untuk mendapatkan hasil yang maksimal.");
                    alertDialog.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            dialog.dismiss();
                            Intent intent = new Intent();
                            intent.setAction(Settings.ACTION_BLUETOOTH_SETTINGS);
                            context.startActivity(intent);
                        }
                    });
                    alertDialog.setNegativeButton("NANTI", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int i) {
                            dialog.dismiss();
                        }
                    });
                    AlertDialog alert = alertDialog.create();
                    alert.setCanceledOnTouchOutside(true);
                    alert.setOnShowListener(new DialogInterface.OnShowListener() {
                        @Override
                        public void onShow(DialogInterface dialog) {
                            Button positive = ((AlertDialog) dialog).getButton(AlertDialog.BUTTON_POSITIVE);
                            positive.setTextColor(ContextCompat.getColor(context, R.color.biru));

                            Button negative = ((AlertDialog) dialog).getButton(AlertDialog.BUTTON_NEGATIVE);
                            negative.setTextColor(ContextCompat.getColor(context, R.color.hitam));
                        }
                    });
                    alert.show();
                }

                buttonConfirm.setOnClickListener(v -> {

                    int selectedId = radioGroupPaperSize.getCheckedRadioButtonId();

                    if (selectedId == R.id.radio_58mm) {
                        paperWidth = 58f;
                        charsPerLine = 42;
                    } else if (selectedId == R.id.radio_48mm){
                        paperWidth = 48f;
                        charsPerLine = 32;
                    } else if (selectedId == R.id.radio_80mm) {
                        paperWidth = 80f;
                        charsPerLine = 48;
                    }

                    if (bluetoothConnection != null) {
                        Toast.makeText(context, "Sedang melakukan print...", Toast.LENGTH_SHORT).show();
                        getAsyncEscPosPrinter(bluetoothConnection, data);
                        popupWindow.dismiss();
                        aksi_print(context, data);
                    } else {
                        Toast.makeText(context, "Pilih perangkat bluetooth!", Toast.LENGTH_SHORT).show();
                    }
                });

                popupWindow.setAnimationStyle(R.style.PopupAnimation);

                // Tampilkan PopupWindow di tengah layar
                popupWindow.setOutsideTouchable(true);
                popupWindow.setTouchable(true);
                popupWindow.setFocusable(true);
                popupWindow.showAtLocation(((Activity) context).findViewById(android.R.id.content), Gravity.CENTER, 0, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //LAKUKAN PRINT
    public static void aksi_print(Context context, String data) {
        try {
            BluetoothAdapter mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
            if (mBluetoothAdapter == null) {
                Toast.makeText(context, "HP kamu tidak support bluetooth", Toast.LENGTH_SHORT).show();
            } else if (!mBluetoothAdapter.isEnabled()) {
                if (ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH}, PERMISSION_BLUETOOTH);
                } else if (ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_ADMIN) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_ADMIN}, PERMISSION_BLUETOOTH_ADMIN);
                } else if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S && ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_CONNECT}, PERMISSION_BLUETOOTH_CONNECT);
                } else if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S && ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_SCAN}, PERMISSION_BLUETOOTH_SCAN);
                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        Toast.makeText(context, "Bluetooth belum diaktifkan :(", Toast.LENGTH_LONG).show();
                    } else {
                        mBluetoothAdapter.enable();
                        Toast.makeText(context, "Bluetooth kamu baru saja diaktifkan, tekan sekali lagi untuk memulai print!", Toast.LENGTH_LONG).show();
                    }
                }
            } else {
                if (bluetoothConnection != null) {
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH}, PERMISSION_BLUETOOTH);
                    } else if (ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_ADMIN) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_ADMIN}, PERMISSION_BLUETOOTH_ADMIN);
                    } else if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S && ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_CONNECT}, PERMISSION_BLUETOOTH_CONNECT);
                    } else if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S && ContextCompat.checkSelfPermission(context, Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.BLUETOOTH_SCAN}, PERMISSION_BLUETOOTH_SCAN);
                    } else {
                        new PrintBluetooth(
                                context,
                                new PrintStatus.OnPrintFinished() {
                                    @Override
                                    public void onError(PrintKonfigurasi printKonfigurasi, int codeException) {
                                        Log.e("Async.OnPrintFinished", "PrintStatus.OnPrintFinished : An error occurred !");
                                        bluetoothConnection = null;
                                    }

                                    @Override
                                    public void onSuccess(PrintKonfigurasi printKonfigurasi) {
                                        Log.i("Async.OnPrintFinished", "PrintStatus.OnPrintFinished : Print is finished !");
                                        bluetoothConnection = null;
                                    }
                                }
                        )
                                .execute(getAsyncEscPosPrinter(bluetoothConnection, data));
                    }
                } else {
                    aksi_cari_bluetooth(context, data);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    public static String teks_left(String teks) {
        int maxLineLength = 16;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < teks.length(); i += maxLineLength) {
            int endIndex = Math.min(i + maxLineLength, teks.length());
            String line = teks.substring(i, endIndex);
            stringBuilder.append("[L]" + line + "\n");
        }
        return stringBuilder.toString();
    }

    public static String teks_right(String teks) {
        int maxLineLength = 16;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < teks.length(); i += maxLineLength) {
            int endIndex = Math.min(i + maxLineLength, teks.length());
            String line = teks.substring(i, endIndex);
            stringBuilder.append("[R]" + line + "\n");
        }
        return stringBuilder.toString();
    }

    public static String teks_centre(String teks) {
        int maxLineLength = 32;
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray = teks.split("\\s+");
        String tmpString = "";
        for (String singleWord : stringArray) {
            if ((tmpString + singleWord + " ").length() > maxLineLength) {
                stringBuilder.append("[C]" + tmpString + "\n");
                tmpString = singleWord + " ";
            } else {
                tmpString = tmpString + singleWord + " ";
            }
        }

        if (tmpString.length() > 0) {
            stringBuilder.append("[C]" + tmpString + "\n");
        }
        return stringBuilder.toString();
    }

    public static String teks_centre_token_pln(String teks) {
        int maxLineLength = 32;
        final String ESC = "\u001B";
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray = teks.split("\\s+");
        String tmpString = "";

        for (String singleWord : stringArray) {
            if ((tmpString + singleWord + " ").length() > maxLineLength) {
                stringBuilder.append(ESC + "a1" + ESC + "!" + (char) 48 + tmpString.trim() + ESC + "!" + (char) 0 + "\n");
                tmpString = singleWord + " ";
            } else {
                tmpString = tmpString + singleWord + " ";
            }
        }

        if (tmpString.length() > 0) {
            stringBuilder.append(ESC + "a1" + ESC + "!" + (char) 48 + tmpString.trim() + ESC + "!" + (char) 0 + "\n");
        }

        return stringBuilder.toString();
    }

    public static String format_struk(String data, int charsPerLine) {
        // ESC ASCII KODE RAWBT
        final String ESC = "\u001B";

        StringBuilder format_data = new StringBuilder();
        String[] lines = data.split("\n");

        for (String line : lines) {
            if (line.contains("[L]") && line.contains("[R]")) {

                // PISAHKAN BAGIAN KIRI DAN KANAN
                String bagian_kiri = line.substring(line.indexOf("[L]") + 3, line.indexOf("[R]")).trim();
                String bagian_kanan = line.substring(line.indexOf("[R]") + 3).trim();

                // HITUNG JARAK DIANTARA TEKS
                int padding = charsPerLine - (strip_format(bagian_kiri).length() + strip_format(bagian_kanan).length());
                if (padding > 0) {
                    format_data.append(ESC).append("a0")
                            .append(format_teks(bagian_kiri))
                            .append(repeat(" ", padding))
                            .append(format_teks(bagian_kanan))
                            .append("\n");
                } else {
                    // JIKA TIDAK CUKUP RUANG PECAH BARIS
                    format_data.append(ESC).append("a0").append(format_teks(bagian_kiri)).append("\n");
                    format_data.append(ESC).append("a2").append(format_teks(bagian_kanan)).append("\n");
                }
            } else if (line.contains("[C]")) {
                format_data.append(ESC).append("a1").append(format_teks(line.substring(3).trim())).append("\n");
            } else if (line.contains("[L]")) {
                format_data.append(ESC).append("a0").append(format_teks(line.substring(3).trim())).append("\n");
            } else if (line.contains("[R]")) {
                String bagian_kanan = line.substring(line.indexOf("[R]") + 3).trim();

                int padding = charsPerLine - strip_format(bagian_kanan).length();
                if (padding > 0) {
                    format_data.append(ESC).append("a0")
                            .append(repeat(" ", padding))
                            .append(format_teks(bagian_kanan))
                            .append("\n");
                } else {
                    format_data.append(ESC).append("a2").append(format_teks(bagian_kanan)).append("\n");
                }
            } else {
                format_data.append(format_teks(line)).append("\n");
            }
        }
        return format_data.toString();
    }

    private static String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    private static String format_teks(String text) {
        final String ESC = "\u001B";

        return text.replace("<b>", ESC + "E1")
                .replace("</b>", ESC + "E0");
    }

    private static String strip_format(String text) {
        return text.replace("<b>", "")
                .replace("</b>", "");
    }
}