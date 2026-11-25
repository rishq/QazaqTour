package androidx.camera.core;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.Surface;
import defpackage.chj;
import defpackage.gcg;
import defpackage.hcg;
import defpackage.icg;
import defpackage.jdw;
import defpackage.k530;
import defpackage.oo3;
import defpackage.wfu;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static icg a(wfu wfuVar, byte[] bArr) {
        oo3.x(wfuVar.g() == 256);
        bArr.getClass();
        Surface surface = wfuVar.getSurface();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            chj.F("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        icg icgVarE = wfuVar.e();
        if (icgVarE == null) {
            chj.F("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return icgVarE;
    }

    public static Bitmap b(icg icgVar) {
        if (icgVar.getFormat() != 35) {
            k530.l("Input image format must be YUV_420_888");
            return null;
        }
        int width = icgVar.getWidth();
        int iD = icgVar.d();
        int iK = icgVar.k0()[0].k();
        int iK2 = icgVar.k0()[1].k();
        int iK3 = icgVar.k0()[2].k();
        int iJ = icgVar.k0()[0].j();
        int iJ2 = icgVar.k0()[1].j();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(icgVar.getWidth(), icgVar.d(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(icgVar.k0()[0].h(), iK, icgVar.k0()[1].h(), iK2, icgVar.k0()[2].h(), iK3, iJ, iJ2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, iD) == 0) {
            return bitmapCreateBitmap;
        }
        k530.o("YUV to RGB conversion failed");
        return null;
    }

    public static jdw c(icg icgVar, wfu wfuVar, ByteBuffer byteBuffer, int i) {
        if (icgVar.getFormat() != 35 || icgVar.k0().length != 3) {
            chj.F("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            chj.F("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if ((nativeConvertAndroid420ToABGR(icgVar.k0()[0].h(), icgVar.k0()[0].k(), icgVar.k0()[1].h(), icgVar.k0()[1].k(), icgVar.k0()[2].h(), icgVar.k0()[2].k(), icgVar.k0()[0].j(), icgVar.k0()[1].j(), wfuVar.getSurface(), byteBuffer, icgVar.getWidth(), icgVar.d(), 0, 0, 0, i) != 0 ? hcg.ERROR_CONVERSION : hcg.SUCCESS) == hcg.ERROR_CONVERSION) {
            chj.F("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            chj.D("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "], image count: " + a);
            a = a + 1;
        }
        icg icgVarE = wfuVar.e();
        if (icgVarE == null) {
            chj.F("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        jdw jdwVar = new jdw(icgVarE);
        jdwVar.a(new gcg(icgVarE, icgVar));
        return jdwVar;
    }

    public static void d(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static void e(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            chj.F("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Bitmap bitmap, int i6, int i7, int i8);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
