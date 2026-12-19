package com.wakafcorner.pro.Utility.Print;

import android.content.Context;

import com.dantsu.escposprinter.connection.DeviceConnection;
import com.dantsu.escposprinter.connection.bluetooth.BluetoothPrintersConnections;
import com.dantsu.escposprinter.exceptions.EscPosConnectionException;

public class PrintBluetooth extends PrintStatus {
    public PrintBluetooth(Context context) {
        super(context);
    }

    public PrintBluetooth(Context context, OnPrintFinished onPrintFinished) {
        super(context, onPrintFinished);
    }

    protected PrinterStatus doInBackground(PrintKonfigurasi... printersData) {
        if (printersData.length == 0) {
            return new PrinterStatus(null, PrintStatus.FINISH_NO_PRINTER);
        }

        PrintKonfigurasi printerData = printersData[0];
        DeviceConnection deviceConnection = printerData.getPrinterConnection();

        this.publishProgress(PrintStatus.PROGRESS_CONNECTING);

        if (deviceConnection == null) {
            printersData[0] = new PrintKonfigurasi(
                    BluetoothPrintersConnections.selectFirstPaired(),
                    printerData.getPrinterDpi(),
                    printerData.getPrinterWidthMM(),
                    printerData.getPrinterNbrCharactersPerLine()
            );
            printersData[0].setTextsToPrint(printerData.getTextsToPrint());
        } else {
            try {
                deviceConnection.connect();
            } catch (EscPosConnectionException e) {
                e.printStackTrace();
            }
        }

        return super.doInBackground(printersData);
    }
}
