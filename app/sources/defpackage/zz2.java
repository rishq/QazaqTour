package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zz2 {
    public final ofy a;

    public zz2(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    public void a(File file, File file2, float f, float f2, float f3, float f4) {
        Matrix matrixR0;
        ofy ofyVar = this.a;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        try {
            matrixR0 = gjk.R0(new k1b(file.getAbsolutePath()));
        } catch (IOException e) {
            tfj.k(ofyVar.a(), "PhotoCropper", rr4.l("Failed to read EXIF data: ", file.getAbsolutePath()), e, null, null, 24);
            matrixR0 = null;
        }
        if (matrixR0 != null) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, gmk.b(f), gmk.b(f2), gmk.b(f3), gmk.b(f4), matrixR0, true);
                if (bitmapCreateBitmap != null) {
                    bitmapDecodeFile = bitmapCreateBitmap;
                }
            } catch (Exception e2) {
                tfj.k(ofyVar.a(), "PhotoCropper", rr4.l("Failed to crop bitmap: ", file.getAbsolutePath()), e2, null, null, 24);
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            if (bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                fileOutputStream.flush();
                tfj.b(ofyVar.a(), "PhotoCropper", "image output dimensions: " + bitmapDecodeFile.getWidth() + " x " + bitmapDecodeFile.getHeight(), null, 12);
                tfj.b(ofyVar.a(), "PhotoCropper", "image output file size: " + file2.length() + " bytes", null, 12);
            } else {
                tfj.k(ofyVar.a(), "PhotoCropper", "Failed to compress and write file: " + file2.getAbsolutePath(), null, null, null, 28);
            }
            Unit unit = Unit.a;
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public zz2(ofy ofyVar, gjk gjkVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }
}
