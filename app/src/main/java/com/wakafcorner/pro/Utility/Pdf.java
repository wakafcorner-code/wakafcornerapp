package com.wakafcorner.pro.Utility;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.util.Log;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.wakafcorner.pro.R;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class Pdf extends PrintDocumentAdapter {

    Context context;
    String path;

    public Pdf(Context context, String path) {
        this.context = context;
        this.path = path;
    }

    public static String getAppPath(Context context) {
        //File dir = new File(android.os.Environment.getExternalStorageDirectory()
        File dir = new File(context.getFilesDir()
                + File.separator
                + context.getResources().getString(R.string.app_name)
                + File.separator
        );
        if (!dir.exists())
            dir.mkdir();
        return dir.getPath() + File.separator;
    }

    public static void addNewItem(Document document, String text, int align, Font font) throws DocumentException {
        try {
            Chunk chunk = new Chunk(text, font);
            Paragraph paragraph = new Paragraph(chunk);
            paragraph.setAlignment(align);
            document.add(paragraph);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    public static void addNewImage(Document document, Image image, int align) throws DocumentException {
        try {
            image.setAlignment(align);
            document.add(image);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }


    public static void addNewItemWithLeftAndRight(Document document, String textLeft, String textRight, Font textLeftFont, Font textRightFont) throws DocumentException {
        try {
            Chunk chunkTextLeft = new Chunk(textLeft, textLeftFont);
            Chunk chunkTextRight = new Chunk(textRight, textRightFont);
            /*Paragraph p = new Paragraph(chunkTextLeft);
            p.add(new Chunk(new VerticalPositionMark()));
            p.add(chunkTextRight);
            document.add(p);*/

            Paragraph p_left = new Paragraph(chunkTextLeft);
            Paragraph p_right = new Paragraph(chunkTextLeft);

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.addCell(getCell(chunkTextLeft, PdfPCell.ALIGN_LEFT));
            table.addCell(getCell(chunkTextRight, PdfPCell.ALIGN_RIGHT));
            document.add(table);

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

    }

    public static PdfPCell getCell(Chunk text, int alignment) {
        PdfPCell cell = new PdfPCell(new Phrase(text));
        cell.setPaddingTop(5);
        cell.setPaddingBottom(5);
        cell.setHorizontalAlignment(alignment);
        cell.setBorder(PdfPCell.NO_BORDER);
        return cell;
    }

    public static void addLineSeperator(Document document) throws DocumentException {
        try {
            LineSeparator lineSeparator = new LineSeparator();
            lineSeparator.setLineColor(new BaseColor(0, 0, 0, 68));
            addLineSpace(document);
            document.add(new Chunk(lineSeparator));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

    }

    public static void addLineSpace(Document document) throws DocumentException {
        document.add(new Paragraph(""));
    }

    @Override
    public void onLayout(PrintAttributes oldAttributes, PrintAttributes printAttributes1, CancellationSignal cancellationSignal, LayoutResultCallback layoutResultCallback, Bundle extras) {
        if (cancellationSignal.isCanceled())
            layoutResultCallback.onLayoutCancelled();

        else {
            PrintDocumentInfo.Builder builder = new PrintDocumentInfo.Builder("file name");
            builder.setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                    .setPageCount(PrintDocumentInfo.PAGE_COUNT_UNKNOWN)
                    .build();
            layoutResultCallback.onLayoutFinished(builder.build(), !printAttributes1.equals(printAttributes1));
        }
    }

    @Override
    public void onWrite(PageRange[] pages, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, WriteResultCallback writeResultCallback) {
        InputStream in = null;
        OutputStream out = null;
        try {
            File file = new File(path);
            in = new FileInputStream(file);
            out = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());

            byte[] buff = new byte[16384];
            int size;
            while ((size = in.read(buff)) >= 0 && !cancellationSignal.isCanceled()) {
                out.write(buff, 0, size);
            }
            if (cancellationSignal.isCanceled())
                writeResultCallback.onWriteCancelled();
            else {
                writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
            }
        } catch (Exception e) {
            writeResultCallback.onWriteFailed(e.getMessage());
            Log.e("Wakafcorner ", e.getMessage());
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        } finally {
            try {
                in.close();
                out.close();
            } catch (IOException ex) {
                Log.e("Wakafcorner ", "" + ex.getMessage());
            }
        }
    }
}