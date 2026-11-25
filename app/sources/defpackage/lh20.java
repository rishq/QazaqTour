package defpackage;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lh20 implements wh8 {
    public final ndg a;
    public final dbo b;

    public lh20(ndg ndgVar, dbo dboVar) {
        this.a = ndgVar;
        this.b = dboVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007e A[PHI: r8
  0x007e: PHI (r8v10 int) = (r8v7 int), (r8v7 int), (r8v26 int), (r8v26 int) binds: [B:43:0x0098, B:45:0x009e, B:30:0x0071, B:32:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.wh8
    public final Object a(Continuation continuation) throws Exception {
        boolean zIsTerminated;
        int iIntValue;
        Integer intOrNull;
        int iIntValue2;
        Integer intOrNull2;
        double d;
        dhw dhwVar;
        xtu xtuVar;
        long j;
        Bitmap bitmapK;
        boolean zIsTerminated2;
        int iW;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        TimeUnit timeUnit = TimeUnit.DAYS;
        dbo dboVar = this.b;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            d(mediaMetadataRetriever, this.a);
            l3p l3pVar = dboVar.l;
            dhw dhwVar2 = dboVar.d;
            xtu xtuVar2 = dboVar.e;
            k3p k3pVar = (k3p) l3pVar.b.get("coil#video_frame_option");
            Integer num = (Integer) (k3pVar != null ? k3pVar.a() : null);
            int iIntValue3 = num != null ? num.intValue() : 2;
            long jB = b(mediaMetadataRetriever);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
            int iIntValue4 = (strExtractMetadata == null || (intOrNull5 = StringsKt.toIntOrNull(strExtractMetadata)) == null) ? 0 : intOrNull5.intValue();
            if (iIntValue4 == 90 || iIntValue4 == 270) {
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                iIntValue = (strExtractMetadata2 == null || (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata2)) == null) ? 0 : intOrNull2.intValue();
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(18);
                if (strExtractMetadata3 == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata3)) == null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = intOrNull.intValue();
                }
            } else {
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(18);
                iIntValue = (strExtractMetadata4 == null || (intOrNull4 = StringsKt.toIntOrNull(strExtractMetadata4)) == null) ? 0 : intOrNull4.intValue();
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata5 == null || (intOrNull3 = StringsKt.toIntOrNull(strExtractMetadata5)) == null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = intOrNull3.intValue();
                }
            }
            int height = iIntValue2;
            int width = iIntValue;
            if (width <= 0 || height <= 0) {
                d = 1.0d;
                dhwVar = dhw.c;
            } else {
                dhw dhwVar3 = dhw.c;
                if (Intrinsics.f(dhwVar2, dhwVar3)) {
                    iW = width;
                    d = 1.0d;
                } else {
                    d = 1.0d;
                    iW = k.w(dhwVar2.a, xtuVar2);
                }
                double dV = p45.v(width, height, iW, Intrinsics.f(dhwVar2, dhwVar3) ? height : k.w(dhwVar2.b, xtuVar2), xtuVar2);
                if (dboVar.f && dV > d) {
                    dV = d;
                }
                double d2 = dV;
                dhwVar = new dhw(new cg9(gmk.a(((double) width) * d2)), new cg9(gmk.a(d2 * ((double) height))));
            }
            ut3 ut3Var = dhwVar.a;
            ut3 ut3Var2 = dhwVar.b;
            if ((ut3Var instanceof cg9) && (ut3Var2 instanceof cg9)) {
                int i = iIntValue3;
                j = jB;
                xtuVar = xtuVar2;
                bitmapK = k.k(mediaMetadataRetriever, j, i, ((cg9) ut3Var).c, ((cg9) ut3Var2).c, dboVar.b);
            } else {
                xtuVar = xtuVar2;
                int i2 = iIntValue3;
                j = jB;
                Bitmap bitmapG = k.g(mediaMetadataRetriever, j, i2, dboVar.b);
                if (bitmapG != null) {
                    width = bitmapG.getWidth();
                    height = bitmapG.getHeight();
                    bitmapK = bitmapG;
                } else {
                    bitmapK = null;
                }
            }
            if (bitmapK == null) {
                throw new IllegalStateException(("Failed to decode frame at " + j + " microseconds.").toString());
            }
            Bitmap bitmapC = c(bitmapK, dhwVar);
            th8 th8Var = new th8(new BitmapDrawable(dboVar.a.getResources(), bitmapC), width <= 0 || height <= 0 || p45.v(width, height, bitmapC.getWidth(), bitmapC.getHeight(), xtuVar) < d);
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
                return th8Var;
            }
            if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
                return th8Var;
            }
            if (!(mediaMetadataRetriever instanceof ExecutorService)) {
                mediaMetadataRetriever.release();
                return th8Var;
            }
            ExecutorService executorService = (ExecutorService) mediaMetadataRetriever;
            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                executorService.shutdown();
                boolean z = false;
                while (!zIsTerminated2) {
                    try {
                        zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                    } catch (InterruptedException unused) {
                        if (!z) {
                            executorService.shutdownNow();
                            z = true;
                        }
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
            return th8Var;
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
            } else if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
            } else if (mediaMetadataRetriever instanceof ExecutorService) {
                ExecutorService executorService2 = (ExecutorService) mediaMetadataRetriever;
                if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated = executorService2.isTerminated())) {
                    executorService2.shutdown();
                    boolean z2 = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService2.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused2) {
                            if (!z2) {
                                executorService2.shutdownNow();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                mediaMetadataRetriever.release();
            }
            throw th;
        }
    }

    public final long b(MediaMetadataRetriever mediaMetadataRetriever) {
        Long lP0;
        dbo dboVar = this.b;
        k3p k3pVar = (k3p) dboVar.l.b.get("coil#video_frame_micros");
        Long l = (Long) (k3pVar != null ? k3pVar.a() : null);
        if (l != null) {
            return l.longValue();
        }
        k3p k3pVar2 = (k3p) dboVar.l.b.get("coil#video_frame_percent");
        Double d = (Double) (k3pVar2 != null ? k3pVar2.a() : null);
        long jLongValue = 0;
        if (d == null) {
            return 0L;
        }
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
        if (strExtractMetadata != null && (lP0 = StringsKt.p0(10, strExtractMetadata)) != null) {
            jLongValue = lP0.longValue();
        }
        return gmk.c(d.doubleValue() * jLongValue) * 1000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (defpackage.p45.v(r8.getWidth(), r8.getHeight(), r9 instanceof defpackage.cg9 ? ((defpackage.cg9) r9).c : r8.getWidth(), r0 instanceof defpackage.cg9 ? ((defpackage.cg9) r0).c : r8.getHeight(), r7.e) == 1.0d) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap c(android.graphics.Bitmap r8, defpackage.dhw r9) {
        /*
            r7 = this;
            ut3 r0 = r9.b
            ut3 r9 = r9.a
            android.graphics.Bitmap$Config r1 = r8.getConfig()
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            dbo r7 = r7.b
            if (r1 != r2) goto L12
            android.graphics.Bitmap$Config r1 = r7.b
            if (r1 != r2) goto L48
        L12:
            boolean r1 = r7.f
            if (r1 == 0) goto L17
            goto L47
        L17:
            int r1 = r8.getWidth()
            int r3 = r8.getHeight()
            boolean r4 = r9 instanceof defpackage.cg9
            if (r4 == 0) goto L29
            r4 = r9
            cg9 r4 = (defpackage.cg9) r4
            int r4 = r4.c
            goto L2d
        L29:
            int r4 = r8.getWidth()
        L2d:
            boolean r5 = r0 instanceof defpackage.cg9
            if (r5 == 0) goto L37
            r5 = r0
            cg9 r5 = (defpackage.cg9) r5
            int r5 = r5.c
            goto L3b
        L37:
            int r5 = r8.getHeight()
        L3b:
            xtu r6 = r7.e
            double r3 = defpackage.p45.v(r1, r3, r4, r5, r6)
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L48
        L47:
            return r8
        L48:
            int r1 = r8.getWidth()
            int r3 = r8.getHeight()
            boolean r4 = r9 instanceof defpackage.cg9
            if (r4 == 0) goto L59
            cg9 r9 = (defpackage.cg9) r9
            int r9 = r9.c
            goto L5d
        L59:
            int r9 = r8.getWidth()
        L5d:
            boolean r4 = r0 instanceof defpackage.cg9
            if (r4 == 0) goto L66
            cg9 r0 = (defpackage.cg9) r0
            int r0 = r0.c
            goto L6a
        L66:
            int r0 = r8.getHeight()
        L6a:
            xtu r4 = r7.e
            double r0 = defpackage.p45.v(r1, r3, r9, r0, r4)
            float r9 = (float) r0
            int r0 = r8.getWidth()
            float r0 = (float) r0
            float r0 = r0 * r9
            int r0 = defpackage.gmk.b(r0)
            int r1 = r8.getHeight()
            float r1 = (float) r1
            float r1 = r1 * r9
            int r1 = defpackage.gmk.b(r1)
            android.graphics.Bitmap$Config r7 = r7.b
            if (r7 != r2) goto L8b
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
        L8b:
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 3
            r2.<init>(r3)
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r0, r1, r7)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r7)
            r0.scale(r9, r9)
            r9 = 0
            r0.drawBitmap(r8, r9, r9, r2)
            r8.recycle()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh20.c(android.graphics.Bitmap, dhw):android.graphics.Bitmap");
    }

    public final void d(MediaMetadataRetriever mediaMetadataRetriever, ndg ndgVar) throws IOException {
        al6 al6VarC = ndgVar.c();
        boolean z = al6VarC instanceof s62;
        dbo dboVar = this.b;
        if (z) {
            AssetFileDescriptor assetFileDescriptorOpenFd = dboVar.a.getAssets().openFd(((s62) al6VarC).u);
            try {
                mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                Unit unit = Unit.a;
                assetFileDescriptorOpenFd.close();
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(assetFileDescriptorOpenFd, th);
                    throw th2;
                }
            }
        }
        if (al6VarC instanceof vg6) {
            mediaMetadataRetriever.setDataSource(dboVar.a, ((vg6) al6VarC).u);
            return;
        }
        if (!(al6VarC instanceof zat)) {
            mediaMetadataRetriever.setDataSource(ndgVar.a().toFile().getPath());
            return;
        }
        StringBuilder sb = new StringBuilder("android.resource://");
        zat zatVar = (zat) al6VarC;
        sb.append(zatVar.u);
        sb.append('/');
        sb.append(zatVar.v);
        mediaMetadataRetriever.setDataSource(sb.toString());
    }
}
