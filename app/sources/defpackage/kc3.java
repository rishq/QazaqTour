package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kc3 implements rat {
    public static final xao c = xao.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final xao d = new xao("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, xao.e);
    public final lwh b;

    public kc3(lwh lwhVar) {
        this.b = lwhVar;
    }

    @Override // defpackage.rat
    public final oaa k(bbo bboVar) {
        return oaa.TRANSFORMED;
    }

    @Override // defpackage.uaa
    public final boolean q(Object obj, File file, bbo bboVar) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) ((iat) obj).get();
        xao xaoVar = d;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) bboVar.c(xaoVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = mfj.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) bboVar.c(c)).intValue();
        OutputStream wm3Var = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    lwh lwhVar = this.b;
                    if (lwhVar != null) {
                        try {
                            wm3Var = new wm3(fileOutputStream, lwhVar);
                        } catch (IOException e) {
                            e = e;
                            wm3Var = fileOutputStream;
                            if (Log.isLoggable("BitmapEncoder", 3)) {
                                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                            }
                            if (wm3Var != null) {
                                try {
                                    wm3Var.close();
                                } catch (IOException unused) {
                                }
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            wm3Var = fileOutputStream;
                            if (wm3Var != null) {
                                try {
                                    wm3Var.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        wm3Var = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, wm3Var);
                    wm3Var.close();
                    try {
                        wm3Var.close();
                    } catch (IOException unused3) {
                    }
                    z = true;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + ta20.E(bitmap) + " in " + mfj.a(jElapsedRealtimeNanos) + ", options format: " + bboVar.c(xaoVar) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
