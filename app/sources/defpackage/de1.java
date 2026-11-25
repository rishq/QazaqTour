package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import io.ktor.server.engine.DefaultUncaughtExceptionHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class de1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ de1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0311  */
    /* JADX WARN: Code duplicated, block: B:149:0x031a  */
    /* JADX WARN: Code duplicated, block: B:150:0x031c  */
    /* JADX WARN: Code duplicated, block: B:151:0x031e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0320  */
    /* JADX WARN: Code duplicated, block: B:154:0x0326  */
    /* JADX WARN: Code duplicated, block: B:244:0x0483 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x0485  */
    /* JADX WARN: Code duplicated, block: B:248:0x0496  */
    /* JADX WARN: Code duplicated, block: B:250:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:252:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:255:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
    /* JADX WARN: Code duplicated, block: B:260:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:267:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:269:0x050c  */
    /* JADX WARN: Code duplicated, block: B:278:0x0537  */
    /* JADX WARN: Code duplicated, block: B:280:0x053c  */
    /* JADX WARN: Code duplicated, block: B:282:0x0543  */
    /* JADX WARN: Code duplicated, block: B:314:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[Catch: all -> 0x0099, LOOP:2: B:20:0x0048->B:32:0x0089, LOOP_END, TryCatch #3 {all -> 0x0099, blocks: (B:17:0x0037, B:20:0x0048, B:22:0x0059, B:24:0x0065, B:26:0x006f, B:28:0x007d, B:32:0x0089, B:33:0x008e), top: B:307:0x0037 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        b1b b1bVar;
        boolean z;
        byte b;
        boolean z2;
        int i;
        int iMin;
        double dMax;
        Bitmap bitmapDecodeStream;
        Exception exc;
        Matrix matrix;
        float width;
        float height;
        RectF rectF;
        float f;
        Bitmap.Config config;
        Bitmap bitmapCreateBitmap;
        boolean z3;
        k1b k1bVar;
        int iF;
        boolean z4;
        int i2;
        boolean z5;
        int i3 = 2;
        boolean z6 = true;
        int i4 = 0;
        switch (this.b) {
            case 0:
                return Float.valueOf(((Number) ((w5x) this.c).getValue()).floatValue());
            case 1:
                return cn3.g0((Object[]) this.c);
            case 2:
                t93 t93Var = (t93) this.c;
                boolean z7 = t93Var.b;
                double d = t93Var.d;
                double d2 = t93Var.a;
                double d3 = t93Var.c;
                return Double.valueOf((z7 ? Math.max(d3 - d2, d + d2) : Math.max(d3 + d2, d - d2)) - 180.0d);
            case 3:
                oc3 oc3Var = (oc3) this.c;
                BitmapFactory.Options options = new BitmapFactory.Options();
                dbo dboVar = oc3Var.b;
                ndg ndgVar = oc3Var.a;
                lc3 lc3Var = new lc3(ndgVar.e());
                j1s j1sVar = new j1s(lc3Var);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(new cm3(j1sVar.b(), (byte) 1), null, options);
                Exception exc2 = (Exception) lc3Var.c;
                if (exc2 != null) {
                    throw exc2;
                }
                options.inJustDecodeBounds = false;
                Paint paint = r1b.a;
                String str = options.outMimeType;
                n1b n1bVar = oc3Var.d;
                Set set = t1b.a;
                int i5 = s1b.a[n1bVar.ordinal()];
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            k530.a();
                            return null;
                        }
                        k1bVar = new k1b(new m1b(new cm3(j1sVar.b(), (byte) 1)));
                        iF = k1bVar.f(1, "Orientation");
                        if (iF != 2 || iF == 7 || iF == 4 || iF == 5) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        switch (k1bVar.f(1, "Orientation")) {
                            case 3:
                            case 4:
                                i2 = 180;
                                break;
                            case 5:
                            case 8:
                                i2 = 270;
                                break;
                            case 6:
                            case 7:
                                i2 = 90;
                                break;
                            default:
                                i2 = 0;
                                break;
                        }
                        b1bVar = new b1b(z4, i2);
                    } else {
                        b1bVar = b1b.c;
                    }
                } else if (str == null || !t1b.a.contains(str)) {
                    b1bVar = b1b.c;
                } else {
                    k1bVar = new k1b(new m1b(new cm3(j1sVar.b(), (byte) 1)));
                    iF = k1bVar.f(1, "Orientation");
                    if (iF != 2) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    switch (k1bVar.f(1, "Orientation")) {
                        case 3:
                        case 4:
                            i2 = 180;
                            break;
                        case 5:
                        case 8:
                            i2 = 270;
                            break;
                        case 6:
                        case 7:
                            i2 = 90;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    b1bVar = new b1b(z4, i2);
                }
                int i6 = b1bVar.b;
                boolean z8 = b1bVar.a;
                Exception exc3 = (Exception) lc3Var.c;
                if (exc3 != null) {
                    throw exc3;
                }
                options.inMutable = false;
                ColorSpace colorSpace = dboVar.c;
                Context context = dboVar.a;
                dhw dhwVar = dboVar.d;
                if (colorSpace != null) {
                    options.inPreferredColorSpace = colorSpace;
                }
                options.inPremultiplied = dboVar.h;
                Bitmap.Config config2 = dboVar.b;
                if ((z8 || i6 > 0) && (config2 == null || config2 == Bitmap.Config.HARDWARE)) {
                    config2 = Bitmap.Config.ARGB_8888;
                }
                if (dboVar.g && config2 == Bitmap.Config.ARGB_8888 && Intrinsics.f(options.outMimeType, "image/jpeg")) {
                    config2 = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config3 = options.outConfig;
                Bitmap.Config config4 = Bitmap.Config.RGBA_F16;
                if (config3 == config4 && config2 != Bitmap.Config.HARDWARE) {
                    config2 = config4;
                }
                options.inPreferredConfig = config2;
                al6 al6VarC = ndgVar.c();
                try {
                    if (!(al6VarC instanceof zat) || !Intrinsics.f(dhwVar, dhw.c)) {
                        int i7 = options.outWidth;
                        if (i7 <= 0 || (i = options.outHeight) <= 0) {
                            z = z8;
                            b = 1;
                            options.inSampleSize = 1;
                            z2 = false;
                            options.inScaled = false;
                        } else {
                            int i8 = (i6 == 90 || i6 == 270) ? i : i7;
                            if (i6 != 90 && i6 != 270) {
                                i7 = i;
                            }
                            xtu xtuVar = dboVar.e;
                            dhw dhwVar2 = dhw.c;
                            int iD = Intrinsics.f(dhwVar, dhwVar2) ? i8 : i.d(dhwVar.a, xtuVar);
                            int iD2 = Intrinsics.f(dhwVar, dhwVar2) ? i7 : i.d(dhwVar.b, xtuVar);
                            int iHighestOneBit = Integer.highestOneBit(i8 / iD);
                            int iHighestOneBit2 = Integer.highestOneBit(i7 / iD2);
                            int[] iArr = uh8.a;
                            int i9 = iArr[xtuVar.ordinal()];
                            if (i9 != 1) {
                                if (i9 == 2) {
                                    iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                                } else {
                                    k530.a();
                                }
                                return null;
                            }
                            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                            if (iMin < 1) {
                                iMin = 1;
                            }
                            options.inSampleSize = iMin;
                            z = z8;
                            double d4 = iMin;
                            double d5 = ((double) iD) / (((double) i8) / d4);
                            double d6 = ((double) iD2) / (((double) i7) / d4);
                            int i10 = iArr[xtuVar.ordinal()];
                            if (i10 == 1) {
                                dMax = Math.max(d5, d6);
                            } else {
                                if (i10 != 2) {
                                    k530.a();
                                    return null;
                                }
                                dMax = Math.min(d5, d6);
                            }
                            if (dboVar.f && dMax > 1.0d) {
                                dMax = 1.0d;
                            }
                            boolean z9 = dMax == 1.0d;
                            options.inScaled = !z9;
                            if (!z9) {
                                if (dMax > 1.0d) {
                                    options.inDensity = gmk.a(2.147483647E9d / dMax);
                                    options.inTargetDensity = Integer.MAX_VALUE;
                                } else {
                                    options.inDensity = Integer.MAX_VALUE;
                                    options.inTargetDensity = gmk.a(2.147483647E9d * dMax);
                                }
                            }
                        }
                        bitmapDecodeStream = BitmapFactory.decodeStream(new cm3(j1sVar, b), null, options);
                        j1sVar.close();
                        exc = (Exception) lc3Var.c;
                        if (exc == null) {
                            throw exc;
                        }
                        if (bitmapDecodeStream != null) {
                            k530.f("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                            return null;
                        }
                        bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                        if (z || i6 > 0) {
                            matrix = new Matrix();
                            width = bitmapDecodeStream.getWidth() / 2.0f;
                            height = bitmapDecodeStream.getHeight() / 2.0f;
                            if (z) {
                                matrix.postScale(-1.0f, 1.0f, width, height);
                            }
                            if (i6 > 0) {
                                matrix.postRotate(i6, width, height);
                            }
                            rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                            matrix.mapRect(rectF);
                            f = rectF.left;
                            if (f == 0.0f || rectF.top != 0.0f) {
                                matrix.postTranslate(-f, -rectF.top);
                            }
                            if (i6 != 90 || i6 == 270) {
                                int height2 = bitmapDecodeStream.getHeight();
                                int width2 = bitmapDecodeStream.getWidth();
                                config = bitmapDecodeStream.getConfig();
                                if (config == null) {
                                    config = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config);
                            } else {
                                int width3 = bitmapDecodeStream.getWidth();
                                int height3 = bitmapDecodeStream.getHeight();
                                Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                                if (config5 == null) {
                                    config5 = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                            }
                            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, r1b.a);
                            bitmapDecodeStream.recycle();
                            bitmapDecodeStream = bitmapCreateBitmap;
                        }
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                        if (options.inSampleSize <= 1 || options.inScaled) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        return new th8(bitmapDrawable, z3);
                    }
                    options.inSampleSize = 1;
                    options.inScaled = true;
                    options.inDensity = ((zat) al6VarC).w;
                    options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                    z = z8;
                    bitmapDecodeStream = BitmapFactory.decodeStream(new cm3(j1sVar, b), null, options);
                    j1sVar.close();
                    exc = (Exception) lc3Var.c;
                    if (exc == null) {
                        throw exc;
                    }
                    if (bitmapDecodeStream != null) {
                        k530.f("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                        return null;
                    }
                    bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                    if (z) {
                        matrix = new Matrix();
                        width = bitmapDecodeStream.getWidth() / 2.0f;
                        height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i6 > 0) {
                            matrix.postRotate(i6, width, height);
                        }
                        rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        f = rectF.left;
                        if (f == 0.0f) {
                            matrix.postTranslate(-f, -rectF.top);
                        } else {
                            matrix.postTranslate(-f, -rectF.top);
                        }
                        if (i6 != 90) {
                            int height4 = bitmapDecodeStream.getHeight();
                            int width4 = bitmapDecodeStream.getWidth();
                            config = bitmapDecodeStream.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height4, width4, config);
                        } else {
                            int height5 = bitmapDecodeStream.getHeight();
                            int width5 = bitmapDecodeStream.getWidth();
                            config = bitmapDecodeStream.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height5, width5, config);
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, r1b.a);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    } else {
                        matrix = new Matrix();
                        width = bitmapDecodeStream.getWidth() / 2.0f;
                        height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i6 > 0) {
                            matrix.postRotate(i6, width, height);
                        }
                        rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        f = rectF.left;
                        if (f == 0.0f) {
                            matrix.postTranslate(-f, -rectF.top);
                        } else {
                            matrix.postTranslate(-f, -rectF.top);
                        }
                        if (i6 != 90) {
                            int height6 = bitmapDecodeStream.getHeight();
                            int width6 = bitmapDecodeStream.getWidth();
                            config = bitmapDecodeStream.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height6, width6, config);
                        } else {
                            int height7 = bitmapDecodeStream.getHeight();
                            int width7 = bitmapDecodeStream.getWidth();
                            config = bitmapDecodeStream.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height7, width7, config);
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, r1b.a);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    }
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                    if (options.inSampleSize <= 1) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    return new th8(bitmapDrawable2, z3);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(j1sVar, th);
                        throw th2;
                    }
                }
                z2 = false;
                b = 1;
                break;
            case 4:
                return (zis) this.c;
            case 5:
                return ((Iterable) this.c).iterator();
            case 6:
                return DefaultUncaughtExceptionHandler._init_$lambda$0((Logger) this.c);
            case 7:
                j39 j39VarA = ((ft9) this.c).a();
                j210 j210Var = ss9.a;
                return Float.valueOf(j39VarA.x0(400.0f));
            case 8:
                w0e w0eVar = (w0e) this.c;
                String str2 = w0eVar.c;
                v0e v0eVar = (str2 == null || !w0eVar.e) ? new v0e(w0eVar.b, w0eVar.c, new rz1(), w0eVar.d, w0eVar.f) : new v0e(w0eVar.b, new File(w0eVar.b.getNoBackupFilesDir(), str2).getAbsolutePath(), new rz1(), w0eVar.d, w0eVar.f);
                v0eVar.setWriteAheadLoggingEnabled(w0eVar.h);
                return v0eVar;
            case 9:
                Context context2 = ((x1f) this.c).a;
                y1f y1fVar = new y1f(GoogleSignInOptions.l);
                y1fVar.c(context2.getString(R.string.google_sign_in_server_client_id));
                y1fVar.b();
                return zi3.C(context2, y1fVar.a());
            case 10:
                bvt bvtVar = ((xzg) this.c).a;
                return Boolean.valueOf(!bvtVar.r() || bvtVar.v());
            case 11:
                return Integer.valueOf(((e1i) this.c).h().n);
            case 12:
                return new m0i((Function1) ((uhl) this.c).getValue());
            case 13:
                return Float.valueOf(((Number) ((rkj) this.c).getValue()).floatValue());
            case 14:
                return Boolean.valueOf(((s0o) this.c).isConnected());
            case 15:
                return new f4o((h4o) this.c);
            case 16:
                File file = (File) ((Function0) this.c).invoke();
                if (!byc.i(file).equals("preferences_pb")) {
                    wg3.n("File extension for file: ", file, " does not match required extension for Preferences file: preferences_pb");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case 17:
                return ((Callable) this.c).call();
            case 18:
                cj9 cj9Var = (cj9) ((AtomicReference) this.c).getAndSet(v9a.INSTANCE);
                if (cj9Var != null) {
                    cj9Var.dispose();
                }
                return Unit.a;
            case 19:
                dju djuVar = (dju) this.c;
                ctu ctuVar = djuVar.b;
                Object obj = djuVar.e;
                if (obj != null) {
                    return ctuVar.b(djuVar, obj);
                }
                k530.l("Value should be initialized");
                return null;
            case 20:
                return uq50.K((ol20) this.c);
            case 21:
                iqu iquVar = (iqu) this.c;
                iquVar.getLifecycle().a(new yis(iquVar, (byte) 0));
                return Unit.a;
            case 22:
                return Float.valueOf((float) Math.pow(1.0f - ((Number) ((hb1) this.c).e()).floatValue(), 2.0d));
            case 23:
                return this.c;
            case 24:
                gmv gmvVar = (gmv) this.c;
                return Integer.valueOf(bb20.W(gmvVar, gmvVar.k));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((fgh) ((ArrayList) this.c).get(0)).o();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                b1 b1Var = (b1) this.c;
                String strI = b1Var.i();
                bvt bvtVar2 = (bvt) b1Var.c;
                bvtVar2.getClass();
                bvtVar2.a();
                bvtVar2.b();
                return bvtVar2.l().L0().c(strI);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vqw vqwVar = (vqw) this.c;
                while (true) {
                    synchronized (vqwVar.g) {
                        try {
                            if (!vqwVar.c) {
                                vqwVar.c = z6;
                                try {
                                    cil cilVar = vqwVar.f;
                                    Object[] objArr = cilVar.b;
                                    int i11 = cilVar.d;
                                    int i12 = i4;
                                    while (i12 < i11) {
                                        try {
                                            uqw uqwVar = (uqw) objArr[i12];
                                            ohl ohlVar = uqwVar.g;
                                            Function1 function1 = uqwVar.a;
                                            Object[] objArr2 = ohlVar.b;
                                            long[] jArr = ohlVar.a;
                                            int length = jArr.length - i3;
                                            if (length >= 0) {
                                                int i13 = i4;
                                                while (true) {
                                                    long j = jArr[i13];
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i14 = 8;
                                                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                                                        int i16 = 0;
                                                        while (i16 < i15) {
                                                            if ((j & 255) < 128) {
                                                                function1.invoke(objArr2[(i13 << 3) + i16]);
                                                            }
                                                            j >>= i14;
                                                            i16++;
                                                            i14 = i14;
                                                        }
                                                        if (i15 == i14) {
                                                            if (i13 != length) {
                                                                i13++;
                                                            }
                                                        }
                                                    } else if (i13 != length) {
                                                        i13++;
                                                    }
                                                }
                                            }
                                            ohlVar.b();
                                            i12++;
                                            i3 = 2;
                                            i4 = 0;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z5 = 0;
                                            vqwVar.c = z5;
                                            throw th;
                                        }
                                    }
                                    vqwVar.c = i4;
                                } catch (Throwable th4) {
                                    th = th4;
                                    z5 = i4;
                                }
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    if (!vqwVar.c()) {
                        return Unit.a;
                    }
                    i3 = 2;
                    z6 = true;
                    i4 = 0;
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((h810) this.c).invoke();
                return Unit.a;
            default:
                ((ue1) this.c).g = false;
                return Unit.a;
        }
    }
}
