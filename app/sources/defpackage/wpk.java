package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.common.a;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.video.MediaCodecVideoDecoderException;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wpk extends npk {
    public static final int[] a3 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean b3;
    public static boolean c3;
    public Surface A2;
    public PlaceholderSurface B2;
    public chw C2;
    public boolean D2;
    public int E2;
    public int F2;
    public long G2;
    public int H2;
    public int I2;
    public int J2;
    public r0v K2;
    public long L2;
    public boolean M2;
    public long N2;
    public int O2;
    public long P2;
    public pi20 Q2;
    public pi20 R2;
    public int S2;
    public boolean T2;
    public int U2;
    public vpk V2;
    public mh20 W2;
    public long X2;
    public boolean Y2;
    public int Z2;
    public final Context f2;
    public final boolean g2;
    public final vd2 h2;
    public final byte i2;
    public final boolean j2;
    public final oh20 k2;
    public final vj3 l2;
    public final i5d m2;
    public final tb60 n2;
    public final long o2;
    public final ph20 p2;
    public final PriorityQueue q2;
    public t6 r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public oi20 w2;
    public boolean x2;
    public int y2;
    public List z2;

    /* JADX WARN: Illegal instructions before constructor call */
    public wpk(upk upkVar) {
        Context context = upkVar.a;
        byte b = 2;
        super(context.getApplicationContext(), 2, upkVar.c);
        Context applicationContext = context.getApplicationContext();
        this.f2 = applicationContext;
        this.i2 = upkVar.g;
        this.w2 = null;
        this.h2 = new vd2(upkVar.e, upkVar.f, (byte) 1);
        this.g2 = this.w2 == null;
        this.k2 = new oh20(applicationContext, this, upkVar.d);
        this.l2 = new vj3((byte) 3);
        this.m2 = new i5d(new lgk(this, b));
        HashSet hashSet = iqk.a;
        this.j2 = "NVIDIA".equals(Build.MANUFACTURER);
        this.C2 = chw.c;
        this.E2 = 1;
        this.F2 = 0;
        this.Q2 = pi20.d;
        this.U2 = 0;
        this.R2 = null;
        this.S2 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        this.X2 = -9223372036854775807L;
        this.n2 = new tb60((byte) 8);
        this.q2 = new PriorityQueue();
        this.o2 = -15000L;
        this.p2 = new ph20();
        this.K2 = null;
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x008b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[Catch: all -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0107, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x0021, B:90:0x0102, B:50:0x008e, B:93:0x0109), top: B:98:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static boolean G0(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpk.G0(java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    public static int H0(kpk kpkVar, a aVar) {
        int i = aVar.w;
        int i2 = aVar.x;
        if (i != -1 && i2 != -1) {
            String str = aVar.p;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair pairB = gs4.b(aVar);
                if (pairB == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairB.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    } else {
                        str = "video/hevc";
                    }
                }
            }
            switch (str) {
                case "video/3gpp":
                case "video/av01":
                case "video/mp4v-es":
                case "video/x-vnd.on2.vp8":
                    return ((i * i2) * 3) / 4;
                case "video/hevc":
                    return Math.max(2097152, ((i * i2) * 3) / 4);
                case "video/avc":
                    HashSet hashSet = iqk.a;
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !kpkVar.f)))) {
                        return ((va20.g(i2, 16) * va20.g(i, 16)) * 768) / 4;
                    }
                    break;
                case "video/x-vnd.on2.vp9":
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static List I0(Context context, a aVar, boolean z, boolean z2) {
        List listE;
        String str = aVar.p;
        if (str == null) {
            ofg ofgVar = sfg.c;
            return cqs.f;
        }
        if ("video/dolby-vision".equals(str) && !d8j.F(context)) {
            String strC = rpk.c(aVar);
            if (strC == null) {
                ofg ofgVar2 = sfg.c;
                listE = cqs.f;
            } else {
                listE = rpk.e(strC, z, z2);
            }
            if (!listE.isEmpty()) {
                return listE;
            }
        }
        return rpk.g(aVar, z, z2);
    }

    public static int J0(kpk kpkVar, a aVar) {
        int i = aVar.q;
        List list = aVar.s;
        if (i == -1) {
            return H0(kpkVar, aVar);
        }
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return aVar.q + length;
    }

    @Override // defpackage.npk
    public final boolean A0() {
        kpk kpkVar = this.T;
        if (this.w2 != null && kpkVar != null) {
            String str = kpkVar.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.A0();
    }

    @Override // defpackage.npk, defpackage.f63
    public final void C(float f, float f2) {
        super.C(f, f2);
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            oi20Var.q(f);
        } else {
            this.k2.g(f);
        }
        ph20 ph20Var = this.p2;
        if (ph20Var != null) {
            ph20Var.c(f);
        }
    }

    @Override // defpackage.npk
    public final int C0(a aVar) {
        boolean z;
        int i = 0;
        if (!b4l.m(aVar.p)) {
            return f63.b(0, 0, 0, 0);
        }
        byte b = 1;
        boolean z2 = aVar.t != null;
        Context context = this.f2;
        List listI0 = I0(context, aVar, z2, false);
        if (z2 && listI0.isEmpty()) {
            listI0 = I0(context, aVar, false, false);
        }
        if (listI0.isEmpty()) {
            return f63.b(1, 0, 0, 0);
        }
        int i2 = aVar.T;
        if (i2 != 0 && i2 != 2) {
            return f63.b(2, 0, 0, 0);
        }
        kpk kpkVar = (kpk) listI0.get(0);
        boolean zE = kpkVar.e(context, aVar);
        if (!zE) {
            int i3 = 1;
            while (true) {
                if (i3 >= listI0.size()) {
                    z = true;
                    break;
                }
                kpk kpkVar2 = (kpk) listI0.get(i3);
                if (kpkVar2.e(context, aVar)) {
                    z = false;
                    zE = true;
                    kpkVar = kpkVar2;
                    break;
                }
                i3++;
            }
        } else {
            z = true;
            break;
        }
        int i4 = zE ? 4 : 3;
        int i5 = kpkVar.f(aVar) ? 16 : 8;
        int i6 = kpkVar.g ? 64 : 0;
        int i7 = z ? 128 : 0;
        if ("video/dolby-vision".equals(aVar.p) && !d8j.F(context)) {
            i7 = 256;
        }
        if (zE) {
            List listI1 = I0(context, aVar, z2, true);
            if (!listI1.isEmpty()) {
                HashMap map = rpk.a;
                ArrayList arrayList = new ArrayList(listI1);
                Collections.sort(arrayList, new tz4(new qoi(context, aVar, (byte) 10), b));
                kpk kpkVar3 = (kpk) arrayList.get(0);
                if (kpkVar3.e(context, aVar) && kpkVar3.f(aVar)) {
                    i = 32;
                }
            }
        }
        return i4 | i5 | i | i6 | i7;
    }

    @Override // defpackage.f63
    public final boolean F(long j) {
        if (this.M1 == -9223372036854775807L || j < this.L2) {
            return false;
        }
        long j2 = this.V1;
        return j2 == -9223372036854775807L || j > j2;
    }

    @Override // defpackage.npk
    public final ci8 J(kpk kpkVar, a aVar, a aVar2, boolean z) {
        int i;
        ci8 ci8VarB = kpkVar.b(aVar, aVar2);
        float f = aVar.B;
        float f2 = aVar2.B;
        int i2 = ci8VarB.e;
        t6 t6Var = this.r2;
        t6Var.getClass();
        if (aVar2.w > t6Var.a || aVar2.x > t6Var.b) {
            i2 |= 256;
        }
        if (J0(kpkVar, aVar2) > t6Var.c) {
            i2 |= 64;
        }
        if (this.F2 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!kpkVar.f || !z))) {
            float fMax = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(fMax - Math.round(fMax)) > 0.01f) {
                i2 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
        }
        int i3 = i2;
        return new ci8(kpkVar.a, aVar, aVar2, i3 != 0 ? 0 : ci8VarB.d, i3);
    }

    @Override // defpackage.npk
    public final MediaCodecDecoderException K(IllegalStateException illegalStateException, kpk kpkVar) {
        Surface surface = this.A2;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(illegalStateException, kpkVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Surface K0(kpk kpkVar) {
        boolean z;
        tdq tdqVar;
        int i;
        RuntimeException runtimeException;
        Error error;
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            return oi20Var.m();
        }
        Surface surface = this.A2;
        if (surface != null) {
            return surface;
        }
        PlaceholderSurface placeholderSurface = null;
        if (Build.VERSION.SDK_INT >= 35 && kpkVar.h) {
            return null;
        }
        ln1.F(S0(kpkVar));
        PlaceholderSurface placeholderSurface2 = this.B2;
        if (placeholderSurface2 != null && placeholderSurface2.b != kpkVar.f) {
            if (placeholderSurface2 != null) {
                placeholderSurface2.release();
                this.B2 = null;
            } else {
                placeholderSurface = placeholderSurface2;
            }
            placeholderSurface2 = placeholderSurface;
        }
        if (placeholderSurface2 != null) {
            return placeholderSurface2;
        }
        boolean z2 = kpkVar.f;
        byte b = 0;
        if (z2) {
            if (!PlaceholderSurface.a()) {
                z = false;
            }
            ln1.F(z);
            tdqVar = new tdq("ExoPlayer:PlaceholderSurface", b);
            if (z2) {
                i = PlaceholderSurface.e;
            } else {
                i = 0;
            }
            tdqVar.start();
            Handler handler = new Handler(tdqVar.getLooper(), tdqVar);
            tdqVar.c = handler;
            tdqVar.f = new qx9(handler, (byte) 0);
            synchronized (tdqVar) {
                tdqVar.c.obtainMessage(1, i, 0).sendToTarget();
                while (((PlaceholderSurface) tdqVar.g) == null && tdqVar.e == null && tdqVar.d == null) {
                    try {
                        tdqVar.wait();
                    } catch (InterruptedException unused) {
                        b = 1;
                    }
                }
            }
            if (b != 0) {
                Thread.currentThread().interrupt();
            }
            runtimeException = tdqVar.e;
            if (runtimeException == null) {
                throw runtimeException;
            }
            error = tdqVar.d;
            if (error == null) {
                throw error;
            }
            PlaceholderSurface placeholderSurface3 = (PlaceholderSurface) tdqVar.g;
            placeholderSurface3.getClass();
            this.B2 = placeholderSurface3;
            return placeholderSurface3;
        }
        int i2 = PlaceholderSurface.e;
        z = true;
        ln1.F(z);
        tdqVar = new tdq("ExoPlayer:PlaceholderSurface", b);
        if (z2) {
            i = PlaceholderSurface.e;
        } else {
            i = 0;
        }
        tdqVar.start();
        Handler handler2 = new Handler(tdqVar.getLooper(), tdqVar);
        tdqVar.c = handler2;
        tdqVar.f = new qx9(handler2, (byte) 0);
        synchronized (tdqVar) {
            tdqVar.c.obtainMessage(1, i, 0).sendToTarget();
            while (((PlaceholderSurface) tdqVar.g) == null) {
                tdqVar.wait();
            }
            if (b != 0) {
                Thread.currentThread().interrupt();
            }
            runtimeException = tdqVar.e;
            if (runtimeException == null) {
                throw runtimeException;
            }
            error = tdqVar.d;
            if (error == null) {
                throw error;
            }
            PlaceholderSurface placeholderSurface4 = (PlaceholderSurface) tdqVar.g;
            placeholderSurface4.getClass();
            this.B2 = placeholderSurface4;
            return placeholderSurface4;
        }
    }

    public final boolean L0(kpk kpkVar) {
        if (this.w2 != null) {
            return true;
        }
        Surface surface = this.A2;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && kpkVar.h) || S0(kpkVar);
        }
        return true;
    }

    public final boolean M0(ai8 ai8Var) {
        if (l() || ai8Var.e(536870912)) {
            return true;
        }
        long j = this.s;
        return j == -9223372036854775807L || j - (ai8Var.h - this.U1.c) <= 100000;
    }

    public final void N0() {
        if (this.H2 > 0) {
            this.h.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final long j = jElapsedRealtime - this.G2;
            final int i = this.H2;
            final vd2 vd2Var = this.h2;
            Handler handler = vd2Var.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: fi20
                    @Override // java.lang.Runnable
                    public final void run() {
                        g2b g2bVar = vd2Var.b;
                        String str = va20.a;
                        cl8 cl8Var = g2bVar.b.s;
                        fz0 fz0VarR = cl8Var.r((ark) cl8Var.e.g);
                        cl8Var.O(fz0VarR, 1018, new pk8(fz0VarR, i, j));
                    }
                });
            }
            this.H2 = 0;
            this.G2 = jElapsedRealtime;
        }
    }

    public final void O0() {
        gpk gpkVar;
        if (this.T2 && (gpkVar = this.M) != null) {
            this.V2 = new vpk(this, gpkVar);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                gpkVar.f(bundle);
            }
        }
    }

    public final void P0(gpk gpkVar, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        gpkVar.t(i, j);
        Trace.endSection();
        this.T1.f++;
        this.I2 = 0;
        if (this.w2 == null) {
            pi20 pi20Var = this.Q2;
            boolean zEquals = pi20Var.equals(pi20.d);
            vd2 vd2Var = this.h2;
            if (!zEquals && !pi20Var.equals(this.R2)) {
                this.R2 = pi20Var;
                vd2Var.b(pi20Var);
            }
            oh20 oh20Var = this.k2;
            boolean z = oh20Var.e != 3;
            oh20Var.e = 3;
            oh20Var.k.getClass();
            oh20Var.g = va20.Q(SystemClock.elapsedRealtime());
            if (!z || (surface = this.A2) == null) {
                return;
            }
            Handler handler = vd2Var.a;
            if (handler != null) {
                handler.post(new li((Object) vd2Var, (Object) surface, SystemClock.elapsedRealtime(), (byte) 5));
            }
            this.D2 = true;
        }
    }

    public final void Q0(Object obj) throws ExoPlaybackException {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.A2;
        vd2 vd2Var = this.h2;
        if (surface2 == surface) {
            if (surface != null) {
                pi20 pi20Var = this.R2;
                if (pi20Var != null) {
                    vd2Var.b(pi20Var);
                }
                Surface surface3 = this.A2;
                if (surface3 == null || !this.D2 || (handler = vd2Var.a) == null) {
                    return;
                }
                handler.post(new li((Object) vd2Var, (Object) surface3, SystemClock.elapsedRealtime(), (byte) 5));
                return;
            }
            return;
        }
        this.A2 = surface;
        oi20 oi20Var = this.w2;
        oh20 oh20Var = this.k2;
        if (oi20Var == null) {
            oh20Var.f(surface);
        }
        boolean z = false;
        this.D2 = false;
        byte b = this.i;
        gpk gpkVar = this.M;
        if (gpkVar != null) {
            if (this.w2 == null) {
                kpk kpkVar = this.T;
                kpkVar.getClass();
                if (!L0(kpkVar) || this.s2) {
                    q0();
                    a0();
                } else {
                    Surface surfaceK0 = K0(kpkVar);
                    if (surfaceK0 != null) {
                        gpkVar.q(surfaceK0);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            ea20.q();
                            return;
                        }
                        gpkVar.k();
                    }
                    z = true;
                }
            } else {
                z = true;
            }
        }
        if (surface != null) {
            pi20 pi20Var2 = this.R2;
            if (pi20Var2 != null) {
                vd2Var.b(pi20Var2);
            }
        } else {
            this.R2 = null;
            oi20 oi20Var2 = this.w2;
            if (oi20Var2 != null) {
                oi20Var2.r();
            }
        }
        if (b == 2) {
            oi20 oi20Var3 = this.w2;
            if (oi20Var3 != null) {
                oi20Var3.v(z);
            } else {
                oh20Var.c(z);
            }
        }
        O0();
    }

    @Override // defpackage.npk
    public final int R(ai8 ai8Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.K2 == null && !this.T2) || ai8Var.h >= this.m || M0(ai8Var)) ? 0 : 32;
        }
        return 0;
    }

    public final boolean R0(long j, long j2, boolean z, boolean z2) throws ExoPlaybackException {
        if (this.w2 != null && this.g2) {
            j2 -= -this.X2;
        }
        if (j < -500000 && !z) {
            rgu rguVar = this.j;
            rguVar.getClass();
            int iE = rguVar.e(j2 - this.l);
            if (iE != 0) {
                this.L2 = j2;
                boolean z3 = this.k2.h != -9223372036854775807L;
                PriorityQueue priorityQueue = this.q2;
                Iterator it = priorityQueue.iterator();
                int i = 0;
                int i2 = 0;
                while (it.hasNext()) {
                    if (((Long) it.next()).longValue() < this.m || z3) {
                        i2++;
                    } else {
                        i++;
                    }
                }
                priorityQueue.clear();
                zh8 zh8Var = this.T1;
                if (z2) {
                    int i3 = zh8Var.e + iE;
                    zh8Var.g += this.J2;
                    zh8Var.e = i3 + i + i2;
                } else {
                    zh8Var.k++;
                    U0(iE + i, this.J2);
                    this.T1.e += i2;
                }
                if (P()) {
                    a0();
                }
                oi20 oi20Var = this.w2;
                if (oi20Var != null) {
                    oi20Var.t(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.npk
    public final float S(float f, a aVar, a[] aVarArr) {
        kpk kpkVar;
        float fA = -1.0f;
        for (a aVar2 : aVarArr) {
            float f2 = aVar2.B;
            if (f2 != -1.0f) {
                fA = Math.max(fA, f2);
            }
        }
        if (fA == -1.0f && this.M != null) {
            i5d i5dVar = this.m2;
            if (i5dVar.a() != -9223372036854775807L) {
                fA = 1.0E9f / i5dVar.a();
            }
        }
        float f3 = fA == -1.0f ? -1.0f : fA * f;
        if (this.K2 == null || (kpkVar = this.T) == null) {
            return f3;
        }
        int i = aVar.w;
        int i2 = aVar.x;
        float f4 = -3.4028235E38f;
        if (kpkVar.i) {
            float f5 = kpkVar.l;
            if (f5 != -3.4028235E38f && kpkVar.j == i && kpkVar.k == i2) {
                f4 = f5;
            } else {
                f4 = 1024.0f;
                if (!kpkVar.g(1024.0d, i, i2)) {
                    float f6 = 0.0f;
                    while (true) {
                        float f7 = f4 - f6;
                        if (Math.abs(f7) <= 5.0f) {
                            break;
                        }
                        float f8 = (f7 / 2.0f) + f6;
                        if (kpkVar.g(f8, i, i2)) {
                            f6 = f8;
                        } else {
                            f4 = f8;
                        }
                    }
                    f4 = f6;
                }
                kpkVar.l = f4;
                kpkVar.j = i;
                kpkVar.k = i2;
            }
        }
        return f3 != -1.0f ? Math.max(f3, f4) : f4;
    }

    public final boolean S0(kpk kpkVar) {
        if (this.T2 || G0(kpkVar.a)) {
            return false;
        }
        return !kpkVar.f || PlaceholderSurface.a();
    }

    @Override // defpackage.npk
    public final ArrayList T(a aVar, boolean z) {
        boolean z2 = this.T2;
        Context context = this.f2;
        List listI0 = I0(context, aVar, z, z2);
        HashMap map = rpk.a;
        ArrayList arrayList = new ArrayList(listI0);
        Collections.sort(arrayList, new tz4(new qoi(context, aVar, (byte) 10), (byte) 1));
        return arrayList;
    }

    public final void T0(gpk gpkVar, int i) {
        Trace.beginSection("skipVideoBuffer");
        gpkVar.s(i);
        Trace.endSection();
        this.T1.g++;
    }

    public final void U0(int i, int i2) {
        zh8 zh8Var = this.T1;
        zh8Var.i += i;
        int i3 = i + i2;
        zh8Var.h += i3;
        this.H2 += i3;
        int i4 = this.I2 + i3;
        this.I2 = i4;
        zh8Var.j = Math.max(i4, zh8Var.j);
        byte b = this.i2;
        if (b <= 0 || this.H2 < b) {
            return;
        }
        N0();
    }

    public final void V0(long j) {
        zh8 zh8Var = this.T1;
        zh8Var.l += j;
        zh8Var.m++;
        this.N2 += j;
        this.O2++;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0138  */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0138, please report this as an issue */
    @Override // defpackage.npk
    public final sb60 W(kpk kpkVar, a aVar, MediaCrypto mediaCrypto, float f) {
        xz4 xz4Var;
        int i;
        t6 t6Var;
        Point point;
        byte b;
        boolean z;
        Pair pairB;
        int iH0;
        String str = kpkVar.c;
        a[] aVarArr = this.k;
        aVarArr.getClass();
        int i2 = aVar.w;
        float f2 = aVar.B;
        xz4 xz4Var2 = aVar.H;
        int i3 = aVar.x;
        int iJ0 = J0(kpkVar, aVar);
        if (aVarArr.length == 1) {
            if (iJ0 != -1 && (iH0 = H0(kpkVar, aVar)) != -1) {
                iJ0 = Math.min((int) (iJ0 * 1.5f), iH0);
            }
            t6Var = new t6(i2, i3, iJ0);
            xz4Var = xz4Var2;
            i = i3;
        } else {
            int length = aVarArr.length;
            int iMax = i2;
            int iMax2 = i3;
            int i4 = 0;
            boolean z2 = false;
            while (i4 < length) {
                a aVar2 = aVarArr[i4];
                a[] aVarArr2 = aVarArr;
                if (xz4Var2 != null && aVar2.H == null) {
                    nud nudVarA = aVar2.a();
                    nudVarA.G = xz4Var2;
                    aVar2 = new a(nudVarA);
                }
                ci8 ci8VarB = kpkVar.b(aVar, aVar2);
                int i5 = length;
                int i6 = aVar2.x;
                if (ci8VarB.d != 0) {
                    int i7 = aVar2.w;
                    b = -1;
                    z2 |= i7 == -1 || i6 == -1;
                    iMax = Math.max(iMax, i7);
                    iMax2 = Math.max(iMax2, i6);
                    iJ0 = Math.max(iJ0, J0(kpkVar, aVar2));
                } else {
                    b = -1;
                }
                length = i5;
                i4++;
                aVarArr = aVarArr2;
            }
            if (z2) {
                sm30.I("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z3 = i3 > i2;
                int i8 = z3 ? i3 : i2;
                boolean z4 = z3;
                int i9 = z3 ? i2 : i3;
                float f3 = i9 / i8;
                int i10 = 0;
                while (true) {
                    xz4Var = xz4Var2;
                    if (i10 < 9) {
                        int i11 = a3[i10];
                        int i12 = i10;
                        int i13 = (int) (i11 * f3);
                        if (i11 > i8 && i13 > i9) {
                            if (!z4) {
                                i13 = i11;
                            }
                            if (!z4) {
                                i11 = i13;
                            }
                            int i14 = i9;
                            MediaCodecInfo.VideoCapabilities videoCapabilities = kpkVar.d.getVideoCapabilities();
                            if (videoCapabilities == null) {
                                point = null;
                            } else {
                                int widthAlignment = videoCapabilities.getWidthAlignment();
                                int heightAlignment = videoCapabilities.getHeightAlignment();
                                point = new Point(va20.g(i13, widthAlignment) * widthAlignment, va20.g(i11, heightAlignment) * heightAlignment);
                            }
                            if (point != null) {
                                i = i3;
                                if (kpkVar.g(f2, point.x, point.y)) {
                                }
                            } else {
                                i = i3;
                            }
                            i10 = i12 + 1;
                            i3 = i;
                            xz4Var2 = xz4Var;
                            i9 = i14;
                            i8 = i8;
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            nud nudVarA2 = aVar.a();
                            nudVarA2.v = iMax;
                            nudVarA2.w = iMax2;
                            iJ0 = Math.max(iJ0, H0(kpkVar, new a(nudVarA2)));
                            sm30.I("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                        }
                    }
                    i = i3;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        nud nudVarA3 = aVar.a();
                        nudVarA3.v = iMax;
                        nudVarA3.w = iMax2;
                        iJ0 = Math.max(iJ0, H0(kpkVar, new a(nudVarA3)));
                        sm30.I("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                    }
                }
            } else {
                xz4Var = xz4Var2;
                i = i3;
            }
            t6Var = new t6(iMax, iMax2, iJ0);
        }
        this.r2 = t6Var;
        int i15 = this.T2 ? this.U2 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i2);
        mediaFormat.setInteger("height", i);
        e9j.M(mediaFormat, aVar.s);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        e9j.K(mediaFormat, "rotation-degrees", aVar.C);
        if (xz4Var != null) {
            xz4 xz4Var3 = xz4Var;
            e9j.K(mediaFormat, "color-transfer", xz4Var3.c);
            e9j.K(mediaFormat, "color-standard", xz4Var3.a);
            e9j.K(mediaFormat, "color-range", xz4Var3.b);
            byte[] bArr = xz4Var3.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(aVar.p) && (pairB = gs4.b(aVar)) != null) {
            e9j.K(mediaFormat, "profile", ((Integer) pairB.first).intValue());
        }
        mediaFormat.setInteger("max-width", t6Var.a);
        mediaFormat.setInteger("max-height", t6Var.b);
        e9j.K(mediaFormat, "max-input-size", t6Var.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.j2) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i15 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i15);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.S2));
        }
        H(mediaFormat);
        Surface surfaceK0 = K0(kpkVar);
        if (this.w2 != null && !va20.N(this.f2)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new sb60(kpkVar, mediaFormat, aVar, surfaceK0, mediaCrypto, null, (byte) 11);
    }

    @Override // defpackage.npk
    public final void X(ai8 ai8Var) {
        ByteBuffer byteBuffer = ai8Var.i;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b4 = byteBuffer.get();
            byteBuffer.position(0);
            if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b4 == 0 || b4 == 1)) {
                if (this.u2) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    gpk gpkVar = this.M;
                    gpkVar.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    gpkVar.f(bundle);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = gs4.a;
                int iRemaining = byteBuffer.remaining();
                byte[] bArr3 = gs4.d;
                if (iRemaining < bArr3.length) {
                    return;
                }
                int iPosition = byteBuffer.position();
                for (int i = 0; i < bArr3.length; i++) {
                    if (byteBuffer.get(iPosition + i) != bArr3[i]) {
                        return;
                    }
                }
                byteBuffer.position(5);
                int iRemaining2 = byteBuffer.remaining();
                byte[] bArr4 = new byte[iRemaining2];
                byteBuffer.get(bArr4);
                byteBuffer.position(0);
                boolean z = iRemaining2 > 0;
                this.v2 = z;
                if (z) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                    gpk gpkVar2 = this.M;
                    gpkVar2.getClass();
                    gpkVar2.f(bundle2);
                }
            }
        }
    }

    @Override // defpackage.npk, defpackage.f63, defpackage.viq
    public final void a(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            Q0(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            mh20 mh20Var = (mh20) obj;
            this.W2 = mh20Var;
            oi20 oi20Var = this.w2;
            if (oi20Var != null) {
                oi20Var.w(mh20Var);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.U2 != iIntValue) {
                this.U2 = iIntValue;
                if (this.T2) {
                    q0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.E2 = iIntValue2;
            gpk gpkVar = this.M;
            if (gpkVar != null) {
                gpkVar.n(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.F2 = iIntValue3;
            oi20 oi20Var2 = this.w2;
            if (oi20Var2 != null) {
                oi20Var2.p(iIntValue3);
                return;
            }
            uh20 uh20Var = this.k2.b;
            if (uh20Var.i == iIntValue3) {
                return;
            }
            uh20Var.i = iIntValue3;
            uh20Var.c(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(nh20.a)) {
                oi20 oi20Var3 = this.w2;
                if (oi20Var3 == null || !oi20Var3.a()) {
                    return;
                }
                this.w2.i();
                return;
            }
            this.z2 = list;
            oi20 oi20Var4 = this.w2;
            if (oi20Var4 != null) {
                oi20Var4.f(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            chw chwVar = (chw) obj;
            if (chwVar.a == 0 || chwVar.b == 0) {
                return;
            }
            this.C2 = chwVar;
            oi20 oi20Var5 = this.w2;
            if (oi20Var5 != null) {
                Surface surface = this.A2;
                surface.getClass();
                oi20Var5.l(surface, chwVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.S2 = ((Integer) obj).intValue();
                gpk gpkVar2 = this.M;
                if (gpkVar2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.S2));
                    gpkVar2.f(bundle);
                }
                break;
            case 17:
                Surface surface2 = this.A2;
                Q0(null);
                obj.getClass();
                ((wpk) obj).a(1, surface2);
                break;
            case 18:
                boolean z = this.K2 != null;
                r0v r0vVar = (r0v) obj;
                this.K2 = r0vVar;
                if (z != (r0vVar != null)) {
                    D0(this.N);
                }
                break;
            default:
                super.a(i, obj);
                break;
        }
    }

    @Override // defpackage.npk
    public final boolean c0(a aVar) throws ExoPlaybackException {
        oi20 oi20Var = this.w2;
        if (oi20Var == null || oi20Var.a()) {
            return true;
        }
        try {
            return this.w2.j(aVar);
        } catch (VideoSink$VideoSinkException e) {
            throw e(e, aVar, false, 7000);
        }
    }

    @Override // defpackage.npk
    public final void d0(Exception exc) {
        sm30.u("MediaCodecVideoRenderer", "Video codec error", exc);
        vd2 vd2Var = this.h2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new gi20(vd2Var, exc));
        }
    }

    @Override // defpackage.npk
    public final void e0(long j, long j2, String str) {
        String str2;
        boolean z;
        vd2 vd2Var = this.h2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            str2 = str;
            handler.post(new td2(vd2Var, str2, j, j2, (byte) 1));
        } else {
            str2 = str;
        }
        this.s2 = G0(str2);
        kpk kpkVar = this.T;
        kpkVar.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(kpkVar.b)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = kpkVar.d.profileLevels;
            if (codecProfileLevelArr == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else {
                    if (codecProfileLevelArr[i].profile == 16384) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
        } else {
            z = false;
            break;
        }
        this.u2 = z;
        if (Build.VERSION.SDK_INT < 37) {
            kpk kpkVar2 = this.T;
            kpkVar2.getClass();
            if (kpkVar2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.t2 = z2;
        O0();
    }

    @Override // defpackage.npk
    public final void f0(es4 es4Var) {
        vd2 vd2Var = this.h2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new w0v(vd2Var, es4Var, (byte) 16));
        }
    }

    @Override // defpackage.f63
    public final void g() {
        oi20 oi20Var = this.w2;
        if (oi20Var == null) {
            oh20 oh20Var = this.k2;
            if (oh20Var.e == 0) {
                oh20Var.e = 1;
                return;
            }
            return;
        }
        int i = this.y2;
        if (i == 0 || i == 1) {
            this.y2 = 0;
        } else {
            oi20Var.k();
        }
    }

    @Override // defpackage.npk
    public final void g0(String str) {
        vd2 vd2Var = this.h2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new w0v(vd2Var, str, (byte) 14));
        }
    }

    @Override // defpackage.npk
    public final ci8 h0(anc ancVar) throws ExoPlaybackException {
        ci8 ci8VarH0 = super.h0(ancVar);
        this.v2 = false;
        a aVar = (a) ancVar.d;
        aVar.getClass();
        vd2 vd2Var = this.h2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new vtx(vd2Var, aVar, ci8VarH0, (byte) 3));
        }
        ph20 ph20Var = this.p2;
        if (ph20Var != null) {
            ph20Var.b();
        }
        return ci8VarH0;
    }

    @Override // defpackage.npk
    public final void i0(a aVar, MediaFormat mediaFormat) {
        int integer;
        int i;
        gpk gpkVar = this.M;
        if (gpkVar != null) {
            gpkVar.n(this.E2);
        }
        if (this.T2) {
            i = aVar.w;
            integer = aVar.x;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f = aVar.E;
        int i2 = aVar.C;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.Q2 = new pi20(i, f, integer);
        oi20 oi20Var = this.w2;
        if (oi20Var == null || !this.Y2) {
            float f2 = aVar.B;
            i5d i5dVar = this.m2;
            i5dVar.f = f2;
            i5dVar.a.c();
            i5dVar.b.c();
            i5dVar.c = false;
            i5dVar.d = -9223372036854775807L;
            i5dVar.e = 0;
            i5dVar.c();
        } else {
            if (i <= 0 || integer <= 0) {
                return;
            }
            nud nudVarA = aVar.a();
            nudVarA.v = i;
            nudVarA.w = integer;
            nudVarA.D = f;
            a aVar2 = new a(nudVarA);
            int i4 = this.y2;
            List list = this.z2;
            if (list == null) {
                ofg ofgVar = sfg.c;
                list = cqs.f;
            }
            oi20Var.e(aVar2, this.U1.b, i4, list);
            this.y2 = 2;
        }
        this.Y2 = false;
    }

    @Override // defpackage.f63
    public final String k() {
        return "MediaCodecVideoRenderer";
    }

    @Override // defpackage.npk
    public final void k0(long j) {
        super.k0(j);
        if (this.T2) {
            return;
        }
        this.J2--;
    }

    @Override // defpackage.npk
    public final void l0() {
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            oi20Var.d();
            long j = this.X2;
            if (j == -9223372036854775807L) {
                j = this.U1.b;
                this.X2 = j;
            }
            this.w2.c(-j);
        } else {
            this.k2.e(2);
        }
        this.Y2 = true;
        O0();
    }

    @Override // defpackage.f63
    public final boolean m() {
        if (!this.P1) {
            return false;
        }
        oi20 oi20Var = this.w2;
        return oi20Var == null || oi20Var.b();
    }

    @Override // defpackage.npk
    public final void m0(ai8 ai8Var) {
        ByteBuffer byteBuffer;
        int iU;
        int i;
        ByteBuffer byteBuffer2;
        xz4 xz4Var;
        kpk kpkVar = this.T;
        kpkVar.getClass();
        String str = kpkVar.b;
        if (str.equals("video/av01") && (byteBuffer2 = ai8Var.f) != null) {
            a aVar = this.N;
            boolean z = (aVar == null || (xz4Var = aVar.H) == null || xz4Var.e <= 8) ? false : true;
            if (this.v2 && !byteBuffer2.isReadOnly()) {
                dl5.L(byteBuffer2, false);
            } else if (z && this.t2 && !byteBuffer2.isReadOnly()) {
                dl5.L(byteBuffer2, true);
            }
            tb60 tb60Var = this.n2;
            if (tb60Var != null && ai8Var.e(1)) {
                int iPosition = byteBuffer2.position();
                int iLimit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(iLimit, iPosition + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) tb60Var.c;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(iPosition);
                byteBuffer2.limit(iLimit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ai8Var.f) != null && this.v2 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ai8Var.f;
            int iPosition2 = byteBuffer4.position();
            int iLimit2 = byteBuffer4.limit();
            if (iLimit2 - iPosition2 >= 4) {
                while (iPosition2 < iLimit2) {
                    int iU2 = iym.u(byteBuffer4, iPosition2, iLimit2);
                    if (iU2 == iLimit2 || (iU = iU2 + 3) >= iLimit2 || ((i = (byteBuffer4.get(iU) & 126) >> 1) >= 0 && i <= 31)) {
                        break;
                    }
                    if (i == 39) {
                        int i2 = iU2 + 5;
                        iU = iym.u(byteBuffer4, i2, iLimit2);
                        int i3 = 0;
                        while (i2 < iU) {
                            int i4 = 0;
                            while (i2 < iU) {
                                int i5 = byteBuffer4.get(i2) & 255;
                                if (i5 != 3 || i3 < 2) {
                                    i3 = i5 == 0 ? i3 + 1 : 0;
                                    int i6 = i2 + 1;
                                    i4 += i5;
                                    if (i5 != 255) {
                                        if (i4 == 4) {
                                            byteBuffer4.put(i2, (byte) -2);
                                        }
                                        i2 = i6;
                                        break;
                                    }
                                    i2 = i6;
                                } else {
                                    i2++;
                                    i3 = 0;
                                }
                            }
                            if (i2 >= iU) {
                                break;
                            }
                            int i7 = 0;
                            while (i2 < iU) {
                                int i8 = byteBuffer4.get(i2) & 255;
                                if (i8 != 3 || i3 < 2) {
                                    i3 = i8 == 0 ? i3 + 1 : 0;
                                    i2++;
                                    i7 += i8;
                                    if (i8 != 255) {
                                        break;
                                    }
                                } else {
                                    i2++;
                                    i3 = 0;
                                }
                            }
                            int i9 = 0;
                            while (i9 < i7 && i2 < iU) {
                                int i10 = i2 + 1;
                                int i11 = byteBuffer4.get(i2) & 255;
                                if (i11 != 3 || i3 < 2) {
                                    if (i11 == 0) {
                                        i3++;
                                    }
                                    i9++;
                                    i2 = i10;
                                } else {
                                    i9--;
                                }
                                i3 = 0;
                                i9++;
                                i2 = i10;
                            }
                        }
                    }
                    iPosition2 = iU;
                }
            }
        }
        this.Z2 = 0;
        int iR = R(ai8Var);
        if ((Build.VERSION.SDK_INT < 34 || (iR & 32) == 0) && !this.T2) {
            this.J2++;
        }
    }

    @Override // defpackage.f63
    public final boolean o() {
        boolean z;
        boolean zD;
        if (this.E == null) {
            z = false;
        } else {
            if (l()) {
                zD = this.o;
            } else {
                rgu rguVar = this.j;
                rguVar.getClass();
                zD = rguVar.d();
            }
            if (!zD && this.z1 < 0) {
                if (this.i1 != -9223372036854775807L) {
                    this.h.getClass();
                    if (SystemClock.elapsedRealtime() < this.i1) {
                    }
                }
                z = false;
            }
            z = true;
        }
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            return oi20Var.h(z);
        }
        if (z && (this.M == null || this.T2)) {
            return true;
        }
        return this.k2.b(z);
    }

    @Override // defpackage.npk
    public final boolean o0(long j, long j2, gpk gpkVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, a aVar) {
        i5d i5dVar;
        gpkVar.getClass();
        long j4 = j3 - this.U1.c;
        boolean z3 = this.k2.h != -9223372036854775807L;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.q2;
            Long l = (Long) priorityQueue.peek();
            i5dVar = this.m2;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            i5dVar.b(1000 * l.longValue());
            if (l.longValue() < this.m || z3) {
                i5++;
            } else {
                i4++;
            }
        }
        U0(i4, 0);
        this.T1.e += i5;
        i5dVar.b(j3 * 1000);
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            if (!z || z2) {
                return oi20Var.s(j3, new tpk(this, gpkVar, i, j4));
            }
            T0(gpkVar, i);
            return true;
        }
        int iA = this.k2.a(j3, j, j2, this.U1.b, z, z2, i5dVar.a(), i5dVar.h, this.l2);
        vj3 vj3Var = this.l2;
        ph20 ph20Var = this.p2;
        if (ph20Var != null && iA != 5 && iA != 4) {
            ph20Var.a(j3, vj3Var.b);
        }
        if (iA == 0) {
            this.h.getClass();
            long jNanoTime = System.nanoTime();
            mh20 mh20Var = this.W2;
            if (mh20Var != null) {
                mh20Var.d(j4, jNanoTime, aVar, this.O);
            }
            P0(gpkVar, i, jNanoTime);
            V0(vj3Var.b);
            return true;
        }
        if (iA == 1) {
            long j5 = vj3Var.c;
            long j6 = vj3Var.b;
            if (j5 == this.P2) {
                T0(gpkVar, i);
            } else {
                mh20 mh20Var2 = this.W2;
                if (mh20Var2 != null) {
                    mh20Var2.d(j4, j5, aVar, this.O);
                }
                P0(gpkVar, i, j5);
            }
            V0(j6);
            this.P2 = j5;
            return true;
        }
        if (iA == 2) {
            Trace.beginSection("dropVideoBuffer");
            gpkVar.s(i);
            Trace.endSection();
            U0(0, 1);
            V0(vj3Var.b);
            return true;
        }
        if (iA == 3) {
            T0(gpkVar, i);
            V0(vj3Var.b);
            return true;
        }
        if (iA == 4 || iA == 5) {
            return false;
        }
        k530.f(String.valueOf(iA));
        return false;
    }

    @Override // defpackage.npk, defpackage.f63
    public final void p() {
        zh8 zh8Var;
        vd2 vd2Var = this.h2;
        this.R2 = null;
        O0();
        this.D2 = false;
        this.V2 = null;
        this.M2 = y0();
        byte b = 1;
        try {
            super.p();
            zh8Var = this.T1;
            vd2Var.getClass();
            synchronized (zh8Var) {
            }
        } finally {
            zh8Var = this.T1;
            vd2Var.getClass();
            synchronized (zh8Var) {
                Handler handler = vd2Var.a;
                if (handler != null) {
                    handler.post(new hi20(vd2Var, zh8Var, b));
                }
                vd2Var.b(pi20.d);
            }
        }
    }

    @Override // defpackage.f63
    public final void q(boolean z, boolean z2) {
        oi20 oi20Var;
        byte b = 0;
        this.T1 = new zh8(b);
        x1t x1tVar = this.e;
        x1tVar.getClass();
        boolean z3 = x1tVar.b;
        ln1.F((z3 && this.U2 == 0) ? false : true);
        if (this.T2 != z3) {
            this.T2 = z3;
            q0();
        }
        zh8 zh8Var = this.T1;
        vd2 vd2Var = this.h2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new hi20(vd2Var, zh8Var, b));
        }
        boolean z4 = this.x2;
        oh20 oh20Var = this.k2;
        if (!z4) {
            if (this.z2 != null && this.w2 == null) {
                ohq ohqVar = new ohq(this.f2, oh20Var);
                ohqVar.d = true;
                long j = this.o2;
                ohqVar.g = j != -9223372036854775807L ? -j : -9223372036854775807L;
                h3y h3yVar = this.h;
                h3yVar.getClass();
                ohqVar.e = h3yVar;
                ln1.F(!ohqVar.f);
                if (ohqVar.c == null) {
                    ohqVar.c = new rhq();
                }
                thq thqVar = new thq(ohqVar);
                ohqVar.f = true;
                if (1 >= thqVar.p) {
                    thqVar.p = 1;
                }
                SparseArray sparseArray = thqVar.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    oi20Var = (oi20) sparseArray.get(0);
                } else {
                    phq phqVar = new phq(thqVar, thqVar.a);
                    thqVar.g.add(phqVar);
                    sparseArray.put(0, phqVar);
                    oi20Var = phqVar;
                }
                this.w2 = oi20Var;
            }
            this.x2 = true;
        }
        oi20 oi20Var2 = this.w2;
        if (oi20Var2 == null) {
            h3y h3yVar2 = this.h;
            h3yVar2.getClass();
            oh20Var.k = h3yVar2;
            oh20Var.e(!z2 ? 1 : 0);
            return;
        }
        oi20Var2.g(new spk(this), ng9.INSTANCE);
        mh20 mh20Var = this.W2;
        if (mh20Var != null) {
            this.w2.w(mh20Var);
        }
        if (this.A2 != null && !this.C2.equals(chw.c)) {
            this.w2.l(this.A2, this.C2);
        }
        this.w2.p(this.F2);
        this.w2.q(this.K);
        List list = this.z2;
        if (list != null) {
            this.w2.f(list);
        }
        this.y2 = !z2 ? 1 : 0;
        this.X1 = true;
    }

    @Override // defpackage.npk, defpackage.f63
    public final void r(long j, boolean z, boolean z2) throws ExoPlaybackException {
        oi20 oi20Var = this.w2;
        if (oi20Var != null && !z) {
            oi20Var.t(true);
        }
        if (z2) {
            this.L2 = j;
        }
        super.r(j, z, z2);
        oi20 oi20Var2 = this.w2;
        oh20 oh20Var = this.k2;
        if (oi20Var2 == null) {
            oh20Var.b.b();
            oh20Var.f = -9223372036854775807L;
            oh20Var.e = Math.min(oh20Var.e, 1);
            oh20Var.h = -9223372036854775807L;
            oh20Var.m = false;
        }
        ph20 ph20Var = this.p2;
        if (ph20Var != null) {
            ph20Var.b();
        }
        if (z) {
            oi20 oi20Var3 = this.w2;
            if (oi20Var3 != null) {
                oi20Var3.v(false);
            } else {
                oh20Var.c(false);
            }
        }
        O0();
        this.I2 = 0;
    }

    @Override // defpackage.npk
    public final void r0() {
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            oi20Var.d();
        } else {
            long j = this.U1.h;
        }
    }

    @Override // defpackage.f63
    public final void s() {
        oi20 oi20Var = this.w2;
        if (oi20Var == null || !this.g2) {
            return;
        }
        oi20Var.release();
    }

    @Override // defpackage.f63
    public final void t() {
        try {
            try {
                this.C1 = false;
                s0();
                q0();
                pxm pxmVar = this.H;
                if (pxmVar != null) {
                    pxmVar.A(null);
                }
                this.H = null;
                this.x2 = false;
                this.X2 = -9223372036854775807L;
                this.v2 = false;
                PlaceholderSurface placeholderSurface = this.B2;
                if (placeholderSurface != null) {
                    placeholderSurface.release();
                    this.B2 = null;
                }
            } catch (Throwable th) {
                pxm pxmVar2 = this.H;
                if (pxmVar2 != null) {
                    pxmVar2.A(null);
                }
                this.H = null;
                throw th;
            }
        } catch (Throwable th2) {
            this.x2 = false;
            this.X2 = -9223372036854775807L;
            this.v2 = false;
            PlaceholderSurface placeholderSurface2 = this.B2;
            if (placeholderSurface2 != null) {
                placeholderSurface2.release();
                this.B2 = null;
            }
            throw th2;
        }
    }

    @Override // defpackage.npk
    public final void t0() {
        super.t0();
        this.q2.clear();
        this.J2 = 0;
        this.Z2 = 0;
        this.M2 = false;
        tb60 tb60Var = this.n2;
        if (tb60Var != null) {
            tb60Var.d = null;
            ByteBuffer byteBuffer = (ByteBuffer) tb60Var.c;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // defpackage.f63
    public final void u() {
        this.H2 = 0;
        this.h.getClass();
        this.G2 = SystemClock.elapsedRealtime();
        this.N2 = 0L;
        this.O2 = 0;
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            oi20Var.o();
        } else {
            this.k2.d();
        }
    }

    @Override // defpackage.f63
    public final void v() {
        N0();
        int i = this.O2;
        if (i != 0) {
            long j = this.N2;
            vd2 vd2Var = this.h2;
            Handler handler = vd2Var.a;
            if (handler != null) {
                handler.post(new gi20(i, j, vd2Var));
            }
            this.N2 = 0L;
            this.O2 = 0;
        }
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            oi20Var.n();
        } else {
            oh20 oh20Var = this.k2;
            oh20Var.d = false;
            oh20Var.h = -9223372036854775807L;
            uh20 uh20Var = oh20Var.b;
            uh20Var.d = false;
            qh20 qh20Var = uh20Var.c;
            if (qh20Var != null) {
                qh20Var.b();
            }
            uh20Var.a();
        }
        ph20 ph20Var = this.p2;
        if (ph20Var != null) {
            ph20Var.b();
        }
    }

    @Override // defpackage.npk, defpackage.f63
    public final void w(a[] aVarArr, long j, long j2, ark arkVar) {
        super.w(aVarArr, j, j2, arkVar);
        ph20 ph20Var = this.p2;
        if (ph20Var != null) {
            ph20Var.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:90:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    @Override // defpackage.npk
    public final boolean x0(ai8 ai8Var) {
        boolean z;
        ByteBuffer byteBuffer;
        int iLimit;
        uzn uznVar;
        eig eigVar;
        boolean z2 = false;
        if (!M0(ai8Var)) {
            long j = ai8Var.h;
            boolean z3 = j < this.m;
            ph20 ph20Var = this.p2;
            if (ph20Var != null) {
                long j2 = ph20Var.a;
                long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : (long) (((j - j2) * ph20Var.c) + ph20Var.b);
                if (j3 == -9223372036854775807L || j3 >= this.o2) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if ((z3 || z) && !ai8Var.e(268435456)) {
                if (!ai8Var.e(67108864)) {
                    tb60 tb60Var = this.n2;
                    if (tb60Var != null) {
                        ByteBuffer byteBuffer2 = (ByteBuffer) tb60Var.c;
                        kpk kpkVar = this.T;
                        kpkVar.getClass();
                        if (kpkVar.b.equals("video/av01") && (byteBuffer = ai8Var.f) != null) {
                            boolean z4 = z3 || this.Z2 <= 0;
                            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                            byteBufferAsReadOnlyBuffer.flip();
                            if (byteBuffer2.hasRemaining()) {
                                tb60Var.N(bti.d0(byteBuffer2));
                                byteBuffer2.position(byteBuffer2.limit());
                            }
                            ArrayList arrayListD0 = bti.d0(byteBufferAsReadOnlyBuffer);
                            tb60Var.N(arrayListD0);
                            int size = arrayListD0.size() - 1;
                            int i = 0;
                            while (size >= 0) {
                                tzn tznVar = (tzn) arrayListD0.get(size);
                                int i2 = tznVar.a;
                                if (i2 != 2 && i2 != 15) {
                                    if ((i2 == 3 && !z4) || ((i2 != 6 && i2 != 3) || (uznVar = (uzn) tb60Var.d) == null)) {
                                        break;
                                    }
                                    try {
                                        eigVar = new eig(uznVar, tznVar);
                                    } catch (szn unused) {
                                        eigVar = null;
                                    }
                                    if (eigVar == null || eigVar.c) {
                                        break;
                                    }
                                }
                                if (((tzn) arrayListD0.get(size)).a == 6 || ((tzn) arrayListD0.get(size)).a == 3) {
                                    i++;
                                }
                                size--;
                            }
                            if (i > 1 || size + 1 >= 8) {
                                iLimit = byteBufferAsReadOnlyBuffer.limit();
                            } else {
                                iLimit = size >= 0 ? ((tzn) arrayListD0.get(size)).b.limit() : byteBufferAsReadOnlyBuffer.position();
                            }
                            if (iLimit == 0) {
                                ai8Var.g();
                            } else if (iLimit != byteBufferAsReadOnlyBuffer.limit()) {
                                t6 t6Var = this.r2;
                                t6Var.getClass();
                                if (t6Var.c + iLimit < byteBufferAsReadOnlyBuffer.capacity() && !ai8Var.e(Pow2.MAX_POW2)) {
                                    ByteBuffer byteBuffer3 = ai8Var.f;
                                    byteBuffer3.getClass();
                                    byteBuffer3.position(iLimit);
                                }
                            }
                        }
                    }
                    if (z2) {
                        if (!z3) {
                            this.Z2++;
                        }
                        this.q2.add(Long.valueOf(ai8Var.h));
                    }
                    return z2;
                }
                ai8Var.g();
                z2 = true;
                if (z2) {
                    if (!z3) {
                        this.Z2++;
                    }
                    this.q2.add(Long.valueOf(ai8Var.h));
                }
                return z2;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // defpackage.npk
    public final boolean y0() {
        boolean z;
        if (this.J1) {
            a aVar = this.N;
            long j = this.s;
            if (j != -9223372036854775807L) {
                if (this.Z1 + 1 + j > Long.MAX_VALUE - (this.U1.c + j)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            if (this.K2 == null || this.M2 || this.T2 || ((aVar != null && aVar.r > 0) || z || this.U1.h != -9223372036854775807L)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.npk, defpackage.f63
    public final void z(long j, long j2) throws ExoPlaybackException {
        oi20 oi20Var = this.w2;
        if (oi20Var != null) {
            try {
                oi20Var.u(j, j2);
            } catch (VideoSink$VideoSinkException e) {
                throw e(e, e.b, false, 7001);
            }
        }
        super.z(j, j2);
    }

    @Override // defpackage.npk
    public final boolean z0(kpk kpkVar) {
        return L0(kpkVar);
    }
}
