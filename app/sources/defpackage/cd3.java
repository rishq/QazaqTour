package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.util.Pair;
import com.canhub.cropper.CropException;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cd3 {
    public static final Rect a = new Rect();
    public static final RectF b = new RectF();
    public static final RectF c = new RectF();
    public static final float[] d = new float[6];
    public static final float[] e = new float[6];
    public static int f;
    public static Pair g;

    public static int a(int i, int i2) {
        int iMax = f;
        int i3 = 1;
        if (iMax == 0) {
            iMax = 2048;
            try {
                EGL egl = EGLContext.getEGL();
                egl.getClass();
                EGL10 egl10 = (EGL10) egl;
                EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
                int[] iArr = new int[1];
                egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr);
                int i4 = iArr[0];
                EGLConfig[] eGLConfigArr = new EGLConfig[i4];
                egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, i4, iArr);
                int[] iArr2 = new int[1];
                int i5 = iArr[0];
                int i6 = 0;
                for (int i7 = 0; i7 < i5; i7++) {
                    egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i7], 12332, iArr2);
                    int i8 = iArr2[0];
                    if (i6 < i8) {
                        i6 = i8;
                    }
                }
                egl10.eglTerminate(eGLDisplayEglGetDisplay);
                iMax = Math.max(i6, 2048);
            } catch (Exception unused) {
            }
            f = iMax;
        }
        if (iMax > 0) {
            while (true) {
                int i9 = i2 / i3;
                int i10 = f;
                if (i9 <= i10 && i / i3 <= i10) {
                    break;
                }
                i3 *= 2;
            }
        }
        return i3;
    }

    public static int b(int i, int i2, int i3, int i4) {
        int i5 = 1;
        if (i2 <= i4 && i <= i3) {
            return 1;
        }
        while ((i2 / 2) / i5 > i4 && (i / 2) / i5 > i3) {
            i5 *= 2;
        }
        return i5;
    }

    public static kz2 c(Context context, Uri uri, float[] fArr, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, boolean z2, boolean z3) {
        context.getClass();
        fArr.getClass();
        int i8 = 1;
        do {
            try {
                uri.getClass();
                return d(context, uri, fArr, i, i2, i3, z, i4, i5, i6, i7, z2, z3, i8);
            } catch (OutOfMemoryError e2) {
                i8 *= 2;
            }
        } while (i8 <= 16);
        StringBuilder sb = new StringBuilder("Failed to handle OOM by sampling (");
        sb.append(i8);
        sb.append("): ");
        sb.append(uri);
        String message = e2.getMessage();
        sb.append(ServerSentEventKt.END_OF_LINE);
        sb.append(message);
        throw new RuntimeException(sb.toString(), e2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e A[Catch: OutOfMemoryError -> 0x0082, TryCatch #7 {OutOfMemoryError -> 0x0082, blocks: (B:32:0x0074, B:34:0x007e, B:37:0x0084), top: B:90:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008b A[Catch: OutOfMemoryError -> 0x009a, TRY_LEAVE, TryCatch #3 {OutOfMemoryError -> 0x009a, blocks: (B:38:0x0087, B:40:0x008b), top: B:84:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9 A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #2 {all -> 0x00e4, blocks: (B:53:0x00cf, B:55:0x00d9), top: B:82:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0101 A[Catch: Exception -> 0x0105, OutOfMemoryError -> 0x0107, TryCatch #10 {Exception -> 0x0105, OutOfMemoryError -> 0x0107, blocks: (B:51:0x00ad, B:61:0x00fb, B:63:0x0101, B:69:0x010a, B:70:0x010d), top: B:96:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static kz2 d(Context context, Uri uri, float[] fArr, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, boolean z2, boolean z3, int i8) throws Throwable {
        Uri uri2;
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        int i9;
        BitmapFactory.Options options;
        Bitmap bitmapH;
        Bitmap bitmap2;
        int length;
        float[] fArr2;
        int i10;
        Bitmap bitmap3;
        int i11;
        int i12;
        Rect rectM = m(fArr, i2, i3, z, i4, i5);
        int iWidth = i6 > 0 ? i6 : rectM.width();
        int iHeight = i7 > 0 ? i7 : rectM.height();
        Bitmap bitmapF = null;
        byte b2 = 1;
        try {
            kz2 kz2VarJ = j(context, uri, rectM, iWidth, iHeight, i8);
            uri2 = uri;
            try {
                bitmap = (Bitmap) kz2VarJ.d;
                try {
                    bitmapCreateBitmap = bitmap;
                    i9 = kz2VarJ.c;
                } catch (Exception unused) {
                    bitmapCreateBitmap = bitmap;
                    i9 = 1;
                }
            } catch (Exception unused2) {
                bitmap = null;
                bitmapCreateBitmap = bitmap;
                i9 = 1;
                if (bitmapCreateBitmap != null) {
                    try {
                        options = new BitmapFactory.Options();
                        int iB = b(rectM.width(), rectM.height(), iWidth, iHeight) * i8;
                        options.inSampleSize = iB;
                        ContentResolver contentResolver = context.getContentResolver();
                        contentResolver.getClass();
                        bitmapH = h(contentResolver, uri2, options);
                        if (bitmapH != null) {
                            try {
                                length = fArr.length;
                                fArr2 = new float[length];
                                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                                for (i10 = 0; i10 < length; i10++) {
                                    fArr2[i10] = fArr2[i10] / options.inSampleSize;
                                }
                                bitmap2 = bitmapH;
                                try {
                                    bitmapF = f(bitmap2, fArr2, i, z, i4, i5, 1.0f, z2, z3);
                                    if (!Intrinsics.f(bitmapF, bitmap2)) {
                                        bitmap2.recycle();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bitmap2.recycle();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bitmap2 = bitmapH;
                            }
                        }
                        return new kz2(bitmapF, iB, b2);
                    } catch (Exception e2) {
                        throw new CropException.FailedToLoadBitmap(uri2, e2.getMessage());
                    } catch (OutOfMemoryError e3) {
                        if (0 != 0) {
                            bitmapF.recycle();
                        }
                        throw e3;
                    }
                }
                if (i > 0) {
                    Matrix matrix = new Matrix();
                    matrix.setRotate(i);
                    i11 = -1;
                    if (z2) {
                        i12 = -1;
                    } else {
                        i12 = 1;
                    }
                    float f2 = i12;
                    if (!z3) {
                        i11 = 1;
                    }
                    matrix.postScale(f2, i11);
                    bitmap3 = bitmapCreateBitmap;
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    if (!Intrinsics.f(bitmapCreateBitmap, bitmap3)) {
                        bitmap3.recycle();
                    }
                    bitmapCreateBitmap.getClass();
                    if (i % 90 != 0) {
                        bitmapCreateBitmap = g(bitmapCreateBitmap, fArr, rectM, i, z, i4, i5);
                    }
                    return new kz2(bitmapCreateBitmap, i9, b2);
                }
                try {
                    Matrix matrix2 = new Matrix();
                    matrix2.setRotate(i);
                    i11 = -1;
                    if (z2) {
                        i12 = -1;
                    } else {
                        i12 = 1;
                    }
                    float f3 = i12;
                    if (!z3) {
                        i11 = 1;
                    }
                    matrix2.postScale(f3, i11);
                    bitmap3 = bitmapCreateBitmap;
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, false);
                        if (!Intrinsics.f(bitmapCreateBitmap, bitmap3)) {
                            bitmap3.recycle();
                        }
                        bitmapCreateBitmap.getClass();
                        try {
                            if (i % 90 != 0) {
                                bitmapCreateBitmap = g(bitmapCreateBitmap, fArr, rectM, i, z, i4, i5);
                            }
                            return new kz2(bitmapCreateBitmap, i9, b2);
                        } catch (OutOfMemoryError e4) {
                            e = e4;
                            bitmapCreateBitmap.recycle();
                            throw e;
                        }
                    } catch (OutOfMemoryError e5) {
                        e = e5;
                        bitmapCreateBitmap = bitmap3;
                        bitmapCreateBitmap.recycle();
                        throw e;
                    }
                } catch (OutOfMemoryError e6) {
                    e = e6;
                    bitmap3 = bitmapCreateBitmap;
                }
                bitmapCreateBitmap.recycle();
                throw e;
            }
        } catch (Exception unused3) {
            uri2 = uri;
        }
        if (bitmapCreateBitmap != null) {
            options = new BitmapFactory.Options();
            int iB2 = b(rectM.width(), rectM.height(), iWidth, iHeight) * i8;
            options.inSampleSize = iB2;
            ContentResolver contentResolver2 = context.getContentResolver();
            contentResolver2.getClass();
            bitmapH = h(contentResolver2, uri2, options);
            if (bitmapH != null) {
                length = fArr.length;
                fArr2 = new float[length];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                while (i10 < length) {
                    fArr2[i10] = fArr2[i10] / options.inSampleSize;
                }
                bitmap2 = bitmapH;
                bitmapF = f(bitmap2, fArr2, i, z, i4, i5, 1.0f, z2, z3);
                if (!Intrinsics.f(bitmapF, bitmap2)) {
                    bitmap2.recycle();
                }
            }
            return new kz2(bitmapF, iB2, b2);
        }
        if (i > 0 || z2 || z3) {
            Matrix matrix3 = new Matrix();
            matrix3.setRotate(i);
            i11 = -1;
            if (z2) {
                i12 = -1;
            } else {
                i12 = 1;
            }
            float f4 = i12;
            if (!z3) {
                i11 = 1;
            }
            matrix3.postScale(f4, i11);
            bitmap3 = bitmapCreateBitmap;
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix3, false);
            if (!Intrinsics.f(bitmapCreateBitmap, bitmap3)) {
                bitmap3.recycle();
            }
            bitmapCreateBitmap.getClass();
        }
        if (i % 90 != 0) {
            bitmapCreateBitmap = g(bitmapCreateBitmap, fArr, rectM, i, z, i4, i5);
        }
        return new kz2(bitmapCreateBitmap, i9, b2);
    }

    public static kz2 e(Bitmap bitmap, float[] fArr, int i, boolean z, int i2, int i3, boolean z2, boolean z3) {
        fArr.getClass();
        byte b2 = 1;
        int i4 = 1;
        do {
            try {
                bitmap.getClass();
                return new kz2(f(bitmap, fArr, i, z, i2, i3, 1.0f / i4, z2, z3), i4, b2);
            } catch (OutOfMemoryError e2) {
                i4 *= 2;
            }
        } while (i4 <= 8);
        throw e2;
    }

    public static Bitmap f(Bitmap bitmap, float[] fArr, int i, boolean z, int i2, int i3, float f2, boolean z2, boolean z3) {
        Rect rectM = m(fArr, bitmap.getWidth(), bitmap.getHeight(), z, i2, i3);
        Matrix matrix = new Matrix();
        matrix.setRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postScale(z2 ? -f2 : f2, z3 ? -f2 : f2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rectM.left, rectM.top, rectM.width(), rectM.height(), matrix, true);
        if (Intrinsics.f(bitmapCreateBitmap, bitmap)) {
            bitmapCreateBitmap = bitmap.copy(bitmap.getConfig(), false);
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        return i % 90 != 0 ? g(bitmap2, fArr, rectM, i, z, i2, i3) : bitmap2;
    }

    public static Bitmap g(Bitmap bitmap, float[] fArr, Rect rect, int i, boolean z, int i2, int i3) {
        int iAbs;
        int iAbs2;
        int iAbs3;
        if (i % 90 == 0) {
            return bitmap;
        }
        double radians = Math.toRadians(i);
        int i4 = (i < 90 || (181 <= i && i < 270)) ? rect.left : rect.right;
        int iAbs4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= fArr.length) {
                iAbs = 0;
                iAbs2 = 0;
                iAbs3 = 0;
                break;
            }
            float f2 = fArr[i5];
            if (f2 >= i4 - 1 && f2 <= i4 + 1) {
                int i6 = i5 + 1;
                iAbs4 = (int) Math.abs(Math.sin(radians) * ((double) (rect.bottom - fArr[i6])));
                iAbs2 = (int) Math.abs(Math.cos(radians) * ((double) (fArr[i6] - rect.top)));
                iAbs3 = (int) Math.abs(((double) (fArr[i6] - rect.top)) / Math.sin(radians));
                iAbs = (int) Math.abs(((double) (rect.bottom - fArr[i6])) / Math.cos(radians));
                break;
            }
            i5 += 2;
        }
        rect.set(iAbs4, iAbs2, iAbs3 + iAbs4, iAbs + iAbs2);
        if (z) {
            k(rect, i2, i3);
        }
        bitmap.getClass();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        if (!bitmap.equals(bitmapCreateBitmap)) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap h(ContentResolver contentResolver, Uri uri, BitmapFactory.Options options) throws CropException.FailedToDecodeImage, FileNotFoundException {
        do {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, a, options);
                    vbh.o(inputStreamOpenInputStream, null);
                    return bitmapDecodeStream;
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                    Unit unit = Unit.a;
                    vbh.o(inputStreamOpenInputStream, null);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        } while (options.inSampleSize <= 512);
        uri.getClass();
        throw new CropException.FailedToDecodeImage(fbu.h(uri, "crop: Failed to decode image: "));
    }

    public static kz2 i(Context context, Uri uri, int i, int i2) throws CropException.FailedToLoadBitmap {
        context.getClass();
        try {
            ContentResolver contentResolver = context.getContentResolver();
            contentResolver.getClass();
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                byte b2 = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, a, options);
                options.inJustDecodeBounds = false;
                vbh.o(inputStreamOpenInputStream, null);
                int i3 = options.outWidth;
                if (i3 == -1 && options.outHeight == -1) {
                    throw new RuntimeException("File is not a picture");
                }
                options.inSampleSize = Math.max(b(i3, options.outHeight, i, i2), a(options.outWidth, options.outHeight));
                return new kz2(h(contentResolver, uri, options), options.inSampleSize, b2);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            throw new CropException.FailedToLoadBitmap(uri, e2.getMessage());
        }
    }

    public static kz2 j(Context context, Uri uri, Rect rect, int i, int i2, int i3) throws CropException.FailedToLoadBitmap {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        byte b2;
        Object obj;
        int i4;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i3 * b(rect.width(), rect.height(), i, i2);
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    inputStreamOpenInputStream.getClass();
                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream);
                } else {
                    inputStreamOpenInputStream.getClass();
                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                }
                do {
                    b2 = 1;
                    obj = null;
                    try {
                        try {
                            bitmapRegionDecoderNewInstance.getClass();
                            kz2 kz2Var = new kz2(bitmapRegionDecoderNewInstance.decodeRegion(rect, options), options.inSampleSize, b2);
                            bitmapRegionDecoderNewInstance.recycle();
                            vbh.o(inputStreamOpenInputStream, null);
                            return kz2Var;
                        } catch (Throwable th) {
                            if (bitmapRegionDecoderNewInstance != null) {
                                bitmapRegionDecoderNewInstance.recycle();
                            }
                            throw th;
                        }
                    } catch (OutOfMemoryError unused) {
                        i4 = options.inSampleSize * 2;
                        options.inSampleSize = i4;
                    }
                } while (i4 <= 512);
                if (bitmapRegionDecoderNewInstance != null) {
                    bitmapRegionDecoderNewInstance.recycle();
                }
                Unit unit = Unit.a;
                vbh.o(inputStreamOpenInputStream, null);
                return new kz2(obj, b2, b2);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    vbh.o(inputStreamOpenInputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e2) {
            throw new CropException.FailedToLoadBitmap(uri, e2.getMessage());
        }
    }

    public static void k(Rect rect, int i, int i2) {
        if (i != i2 || rect.width() == rect.height()) {
            return;
        }
        if (rect.height() > rect.width()) {
            rect.bottom -= rect.height() - rect.width();
        } else {
            rect.right -= rect.width() - rect.height();
        }
    }

    public static float l(float[] fArr) {
        fArr.getClass();
        return Math.max(Math.max(Math.max(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static Rect m(float[] fArr, int i, int i2, boolean z, int i3, int i4) {
        fArr.getClass();
        Rect rect = new Rect(gmk.b(Math.max(0.0f, n(fArr))), gmk.b(Math.max(0.0f, p(fArr))), gmk.b(Math.min(i, o(fArr))), gmk.b(Math.min(i2, l(fArr))));
        if (z) {
            k(rect, i3, i4);
        }
        return rect;
    }

    public static float n(float[] fArr) {
        fArr.getClass();
        return Math.min(Math.min(Math.min(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    public static float o(float[] fArr) {
        fArr.getClass();
        return Math.max(Math.max(Math.max(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    public static float p(float[] fArr) {
        fArr.getClass();
        return Math.min(Math.min(Math.min(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static ad3 q(Bitmap bitmap, Context context, Uri uri) {
        int i;
        context.getClass();
        k1b k1bVar = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    k1b k1bVar2 = new k1b(inputStreamOpenInputStream);
                    inputStreamOpenInputStream.close();
                    k1bVar = k1bVar2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (k1bVar == null) {
            return new ad3(bitmap, 0, false, false);
        }
        int iF = k1bVar.f(1, "Orientation");
        if (iF == 3) {
            i = 180;
        } else if (iF == 5 || iF == 6 || iF == 7) {
            i = 90;
        } else {
            i = iF != 8 ? 0 : 270;
        }
        return new ad3(bitmap, i, iF == 2 || iF == 5, iF == 4 || iF == 7);
    }

    public static Bitmap r(Bitmap bitmap, int i, int i2, dx6 dx6Var) {
        Bitmap bitmapCreateScaledBitmap;
        dx6Var.getClass();
        if (i > 0 && i2 > 0) {
            try {
                dx6 dx6Var2 = dx6.RESIZE_FIT;
                if (dx6Var == dx6Var2 || dx6Var == dx6.RESIZE_INSIDE || dx6Var == dx6.RESIZE_EXACT) {
                    if (dx6Var == dx6.RESIZE_EXACT) {
                        bitmap.getClass();
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
                    } else {
                        bitmap.getClass();
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        float fMax = Math.max(width / i, height / i2);
                        bitmapCreateScaledBitmap = (fMax > 1.0f || dx6Var == dx6Var2) ? Bitmap.createScaledBitmap(bitmap, (int) (width / fMax), (int) (height / fMax), false) : null;
                    }
                    if (bitmapCreateScaledBitmap != null) {
                        if (!bitmapCreateScaledBitmap.equals(bitmap)) {
                            bitmap.recycle();
                        }
                        return bitmapCreateScaledBitmap;
                    }
                }
            } catch (Exception e2) {
                Log.w("AIC", "Failed to resize cropped image, return bitmap before resize", e2);
            }
        }
        bitmap.getClass();
        return bitmap;
    }

    public static Uri s(Context context, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, Uri uri) throws Throwable {
        String str;
        context.getClass();
        bitmap.getClass();
        compressFormat.getClass();
        if (uri == null) {
            try {
                int i2 = bd3.a[compressFormat.ordinal()];
                if (i2 != 1) {
                    str = i2 != 2 ? ".webp" : ".png";
                } else {
                    str = ".jpg";
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        File fileCreateTempFile = File.createTempFile("cropped", str, context.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
                        fileCreateTempFile.getClass();
                        uri = ta20.N(context, fileCreateTempFile);
                    } catch (Exception e2) {
                        Log.e("AIC", String.valueOf(e2.getMessage()));
                        File fileCreateTempFile2 = File.createTempFile("cropped", str, context.getCacheDir());
                        fileCreateTempFile2.getClass();
                        uri = ta20.N(context, fileCreateTempFile2);
                    }
                } else {
                    uri = Uri.fromFile(File.createTempFile("cropped", str, context.getCacheDir()));
                }
                uri.getClass();
            } catch (IOException e3) {
                rbc.i("Failed to create temp file for output image", e3);
                return null;
            }
        }
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
        try {
            bitmap.compress(compressFormat, i, outputStreamOpenOutputStream);
            vbh.o(outputStreamOpenOutputStream, null);
            return uri;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(outputStreamOpenOutputStream, th);
                throw th2;
            }
        }
    }
}
