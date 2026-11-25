package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.os.Binder;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import ch.qos.logback.classic.Level;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzebk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class wgw implements lcg, fpk, wmh, c660 {
    public static volatile wgw f;
    public static final wgw g;
    public final /* synthetic */ byte b;
    public boolean c;
    public Object d;
    public Object e;

    static {
        Object obj = null;
        g = new wgw(true, obj, obj, (byte) 1);
    }

    public wgw(byte b) {
        this.b = b;
        switch (b) {
            case 10:
                this.d = Collections.newSetFromMap(new WeakHashMap());
                this.e = new HashSet();
                break;
            case 13:
                this.d = new Object();
                this.e = null;
                this.c = false;
                break;
            case 15:
                this.e = z740.b;
                break;
            case 18:
                this.d = new ArrayList();
                this.e = wa60.b;
                this.c = false;
                break;
        }
    }

    public static wgw A(String str, Exception exc) {
        return new wgw(false, str, exc, (byte) 1);
    }

    public static /* bridge */ /* synthetic */ void D(wgw wgwVar) {
        synchronized (wgwVar.e) {
            try {
                z640 z640Var = (z640) wgwVar.d;
                if (z640Var == null) {
                    return;
                }
                z640Var.disconnect();
                wgwVar.d = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean b(cx9 cx9Var, cx9 cx9Var2) {
        boolean zB = cx9Var2.b();
        int i = cx9Var2.a;
        oo3.D("Fully specified range is not actually fully specified.", zB);
        int i2 = cx9Var.a;
        if (i2 == 2 && i == 1) {
            return false;
        }
        if (i2 != 2 && i2 != 0 && i2 != i) {
            return false;
        }
        int i3 = cx9Var.b;
        return i3 == 0 || i3 == cx9Var2.b;
    }

    public static boolean i(cx9 cx9Var, cx9 cx9Var2, HashSet hashSet) {
        if (hashSet.contains(cx9Var2)) {
            return b(cx9Var, cx9Var2);
        }
        chj.D("DynamicRangeResolver", "Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + cx9Var + "\nCandidate dynamic range:\n  " + cx9Var2);
        return false;
    }

    public static cx9 n(cx9 cx9Var, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (cx9Var.a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            cx9 cx9Var2 = (cx9) it.next();
            oo3.C(cx9Var2, "Fully specified DynamicRange cannot be null.");
            int i = cx9Var2.a;
            oo3.D("Fully specified DynamicRange must have fully defined encoding.", cx9Var2.b());
            if (i != 1 && i(cx9Var, cx9Var2, hashSet)) {
                return cx9Var2;
            }
        }
        return null;
    }

    public static wgw p(Context context) {
        if (f == null) {
            synchronized (wgw.class) {
                try {
                    if (f == null) {
                        f = new wgw(context.getApplicationContext(), (byte) 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public static void v(HashSet hashSet, cx9 cx9Var, hx9 hx9Var) {
        oo3.D("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set setC = ((gx9) hx9Var.a).c(cx9Var);
        if (setC.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(setC);
        if (hashSet.isEmpty()) {
            throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + cx9Var + "\nConstraints:\n  " + TextUtils.join("\n  ", setC) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
        }
    }

    public static wgw y(String str) {
        return new wgw(false, str, null, (byte) 1);
    }

    public void B(Context context) {
        synchronized (this.d) {
            try {
                if (!this.c) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                    if (application == null) {
                        zvz.W("Can not cast Context to Application");
                        return;
                    }
                    a640 a640Var = (a640) this.e;
                    if (a640Var == null) {
                        a640Var = new a640();
                        this.e = a640Var;
                    }
                    if (!a640Var.j) {
                        application.registerActivityLifecycleCallbacks(a640Var);
                        if (context instanceof Activity) {
                            a640Var.a((Activity) context);
                        }
                        a640Var.c = application;
                        a640Var.k = ((Long) qb40.d.c.a(xa40.T0)).longValue();
                        a640Var.j = true;
                    }
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void C() {
        if (this.c || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th = (Throwable) this.e;
        if (th != null) {
            Log.d("GoogleCertificatesRslt", w(), th);
        } else {
            Log.d("GoogleCertificatesRslt", w());
        }
    }

    public synchronized void E(zze zzeVar) {
        int i = 1;
        if (true == ((Boolean) qb40.d.c.a(xa40.j5)).booleanValue()) {
            i = 3;
        }
        ((sp40) this.e).b(new zzebk(i, zzeVar));
    }

    @Override // defpackage.wmh
    public boolean a(y210 y210Var, y210 y210Var2) {
        boolean z = this.c;
        cw3 cw3Var = (cw3) this.d;
        cw3 cw3Var2 = (cw3) this.e;
        if (y210Var.equals(y210Var2)) {
            return true;
        }
        do4 do4VarC = y210Var.C();
        do4 do4VarC2 = y210Var2.C();
        byte b = 0;
        if ((do4VarC instanceof t310) && (do4VarC2 instanceof t310)) {
            return gjk.f.K0((t310) do4VarC, (t310) do4VarC2, z, new p49(cw3Var, cw3Var2, b));
        }
        return false;
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        ds50 ds50Var = (ds50) this.e;
        ds50Var.d(true);
        hs50 hs50Var = (hs50) this.d;
        hs50Var.a(ds50Var);
        if (this.c) {
            hs50Var.h();
        }
    }

    @Override // defpackage.lcg
    public void close() {
        synchronized (this.e) {
            ((ImageReader) this.d).close();
        }
    }

    @Override // defpackage.lcg
    public int d() {
        int height;
        synchronized (this.e) {
            height = ((ImageReader) this.d).getHeight();
        }
        return height;
    }

    @Override // defpackage.lcg
    public icg e() {
        Image imageAcquireLatestImage;
        synchronized (this.e) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.d).acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new m61(imageAcquireLatestImage);
        }
    }

    @Override // defpackage.lcg
    public int g() {
        int imageFormat;
        synchronized (this.e) {
            imageFormat = ((ImageReader) this.d).getImageFormat();
        }
        return imageFormat;
    }

    @Override // defpackage.lcg
    public Surface getSurface() {
        Surface surface;
        synchronized (this.e) {
            surface = ((ImageReader) this.d).getSurface();
        }
        return surface;
    }

    @Override // defpackage.lcg
    public int getWidth() {
        int width;
        synchronized (this.e) {
            width = ((ImageReader) this.d).getWidth();
        }
        return width;
    }

    @Override // defpackage.lcg
    public void h() {
        synchronized (this.e) {
            this.c = true;
            ((ImageReader) this.d).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.lcg
    public int j() {
        int maxImages;
        synchronized (this.e) {
            maxImages = ((ImageReader) this.d).getMaxImages();
        }
        return maxImages;
    }

    public Object k(yk6 yk6Var) {
        va7 va7Var = ((ya7) this.d).a;
        Object objK0 = ln1.K0(va7Var.c, new or(va7Var, null, (byte) 20), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        return objK0 == vo6Var ? objK0 : Unit.a;
    }

    public boolean l(o6t o6tVar) {
        boolean z = true;
        if (o6tVar == null) {
            return true;
        }
        boolean zRemove = ((Set) this.d).remove(o6tVar);
        if (!((HashSet) this.e).remove(o6tVar) && !zRemove) {
            z = false;
        }
        if (z) {
            o6tVar.clear();
        }
        return z;
    }

    @Override // defpackage.fpk
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public k82 f(sb60 sb60Var) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        jpk m82Var;
        int i;
        String str = ((kpk) sb60Var.c).a;
        k82 k82Var = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (!this.c || Build.VERSION.SDK_INT < 36) {
                    m82Var = new m82(mediaCodecCreateByCodecName, (HandlerThread) ((j82) this.e).get());
                    i = 0;
                } else {
                    m82Var = new hpk(mediaCodecCreateByCodecName, (byte) 17);
                    i = 4;
                }
                k82 k82Var2 = new k82(mediaCodecCreateByCodecName, (HandlerThread) ((j82) this.d).get(), m82Var, (nmj) sb60Var.h);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) sb60Var.f;
                    if (surface == null && ((kpk) sb60Var.c).h && Build.VERSION.SDK_INT >= 35) {
                        i |= 8;
                    }
                    k82Var2.J((MediaFormat) sb60Var.d, surface, (MediaCrypto) sb60Var.g, i);
                    return k82Var2;
                } catch (Exception e) {
                    e = e;
                    k82Var = k82Var2;
                    if (k82Var != null) {
                        k82Var.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    @Override // defpackage.lcg
    public void o(final kcg kcgVar, final Executor executor) {
        synchronized (this.e) {
            this.c = false;
            ((ImageReader) this.d).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: n61
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    wgw wgwVar = this.a;
                    Executor executor2 = executor;
                    kcg kcgVar2 = kcgVar;
                    synchronized (wgwVar.e) {
                        try {
                            if (!wgwVar.c) {
                                executor2.execute(new s41(wgwVar, kcgVar2, (byte) 1));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, coj.D());
        }
    }

    @Override // defpackage.lcg
    public icg q() {
        Image imageAcquireNextImage;
        synchronized (this.e) {
            try {
                imageAcquireNextImage = ((ImageReader) this.d).acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new m61(imageAcquireNextImage);
        }
    }

    public void r() {
        if (this.c || ((HashSet) this.e).isEmpty()) {
            return;
        }
        rc2 rc2Var = (rc2) this.d;
        yna ynaVar = (yna) rc2Var.d;
        boolean z = false;
        rc2Var.b = ((ConnectivityManager) ynaVar.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) ynaVar.get()).registerDefaultNetworkCallback((vgw) rc2Var.e);
            z = true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
        }
        this.c = z;
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        hs50 hs50Var = (hs50) this.d;
        ds50 ds50Var = (ds50) this.e;
        if (ds50Var.a()) {
            ds50Var.g(th);
            ds50Var.d(false);
            hs50Var.a(ds50Var);
            if (this.c) {
                hs50Var.h();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
    
        if (r10 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object t(java.lang.String r11, kotlin.jvm.functions.Function1 r12, defpackage.yk6 r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.kp9
            if (r0 == 0) goto L13
            r0 = r13
            kp9 r0 = (defpackage.kp9) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            kp9 r0 = new kp9
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r13)
            goto L9c
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L32:
            java.lang.String r11 = r0.h
            defpackage.hzg.W(r13)
        L37:
            r6 = r11
            goto L47
        L39:
            defpackage.hzg.W(r13)
            r0.h = r11
            r0.k = r4
            java.lang.Object r13 = r12.invoke(r0)
            if (r13 != r1) goto L37
            goto L9b
        L47:
            r7 = r13
            ua7 r7 = (defpackage.ua7) r7
            java.lang.String r11 = r7.c
            boolean r11 = kotlin.text.StringsKt.T(r11)
            if (r11 == 0) goto L77
            java.lang.String r11 = r7.d
            if (r11 == 0) goto L5c
            boolean r11 = kotlin.text.StringsKt.T(r11)
            if (r11 == 0) goto L77
        L5c:
            java.util.List r11 = r7.f
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L77
            java.util.List r11 = r7.h
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L77
            java.util.List r11 = r7.g
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L77
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L77:
            java.lang.Object r10 = r10.d
            ya7 r10 = (defpackage.ya7) r10
            r8 = 0
            r0.h = r8
            r0.k = r3
            va7 r5 = r10.a
            io6 r10 = r5.c
            qs r4 = new qs
            r9 = 14
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r10 = defpackage.ln1.K0(r10, r4, r0)
            if (r10 != r1) goto L92
            goto L94
        L92:
            kotlin.Unit r10 = kotlin.Unit.a
        L94:
            if (r10 != r1) goto L97
            goto L99
        L97:
            kotlin.Unit r10 = kotlin.Unit.a
        L99:
            if (r10 != r1) goto L9c
        L9b:
            return r1
        L9c:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wgw.t(java.lang.String, kotlin.jvm.functions.Function1, yk6):java.lang.Object");
    }

    public String toString() {
        switch (this.b) {
            case 10:
                StringBuilder sb = new StringBuilder();
                sb.append(super.toString());
                sb.append("{numRequests=");
                sb.append(((Set) this.d).size());
                sb.append(", isPaused=");
                return u.m("}", sb, this.c);
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(Function1 function1, yk6 yk6Var) throws Throwable {
        lp9 lp9Var;
        Throwable th;
        boolean z;
        if (yk6Var instanceof lp9) {
            lp9Var = (lp9) yk6Var;
            int i = lp9Var.k;
            if ((i & Level.ALL_INT) != 0) {
                lp9Var.k = i - Level.ALL_INT;
            } else {
                lp9Var = new lp9(this, yk6Var);
            }
        } else {
            lp9Var = new lp9(this, yk6Var);
        }
        Object obj = lp9Var.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = lp9Var.k;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = lp9Var.h;
            try {
                hzg.W(obj);
                this.c = z;
                return obj;
            } catch (Throwable th2) {
                th = th2;
                this.c = z;
                throw th;
            }
        }
        hzg.W(obj);
        boolean z2 = this.c;
        this.c = true;
        y1x y1xVar = (y1x) this.e;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        try {
            lp9Var.h = z2;
            lp9Var.k = 1;
            Object objInvoke = function1.invoke(lp9Var);
            if (objInvoke == obj2) {
                return obj2;
            }
            obj = objInvoke;
            z = z2;
            this.c = z;
            return obj;
        } catch (Throwable th3) {
            th = th3;
            z = z2;
            this.c = z;
            throw th;
        }
    }

    public String w() {
        return (String) this.d;
    }

    public synchronized void x(int i) {
        if (this.c) {
            return;
        }
        this.c = true;
        E(new zze(i, "Error from: " + ((qg50) this.d).a + ", code: " + i, "undefined", null, null));
    }

    public void z(b640 b640Var) {
        synchronized (this.d) {
            try {
                a640 a640Var = (a640) this.e;
                if (a640Var == null) {
                    a640Var = new a640();
                    this.e = a640Var;
                }
                synchronized (a640Var.d) {
                    a640Var.g.add(b640Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wgw(hs50 hs50Var, ds50 ds50Var, boolean z) {
        this.b = (byte) 17;
        this.d = hs50Var;
        this.e = ds50Var;
        this.c = z;
    }

    public /* synthetic */ wgw(boolean z, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
    }

    public wgw(qg50 qg50Var, sp40 sp40Var) {
        this.b = (byte) 16;
        this.d = qg50Var;
        this.e = sp40Var;
        this.c = false;
    }

    public wgw(m140 m140Var) {
        this.b = (byte) 12;
        this.d = m140Var.C();
        this.c = m140Var.F();
        this.e = m140Var.A();
        m140Var.B();
    }

    public wgw(String str) {
        this.b = (byte) 12;
        this.d = str;
        this.c = false;
        this.e = x140.A();
        int i = y140.zza;
    }

    public wgw(xsv xsvVar, wsv wsvVar, xxg xxgVar, boolean z, String str) {
        this.b = (byte) 8;
        wsvVar.getClass();
        xxgVar.getClass();
        this.d = wsvVar;
        this.e = (str == null || str.length() == 0) ? null : str;
        this.c = z;
    }

    public wgw(ya7 ya7Var) {
        this.b = (byte) 6;
        ya7Var.getClass();
        this.d = ya7Var;
    }

    public wgw(fgl fglVar) {
        this.b = (byte) 11;
        this.c = true;
        this.d = fglVar;
    }

    public wgw(ImageReader imageReader) {
        this.b = (byte) 2;
        this.e = new Object();
        this.c = true;
        this.d = imageReader;
    }

    public wgw(Context context, byte b) {
        this.b = b;
        switch (b) {
            case 14:
                this.e = new Object();
                break;
            case 15:
                ExecutorService executorService = z740.b;
                this.e = executorService;
                executorService.execute(new d660(this, context, (byte) 20));
                break;
            default:
                this.e = new HashSet();
                this.d = new rc2(new yna(new rp1(context), (byte) 1), new ugw(this));
                break;
        }
    }

    public wgw(g24 g24Var) {
        this.b = (byte) 7;
        this.d = g24Var;
        this.e = hx9.d(g24Var);
        int[] iArr = (int[]) g24Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z = false;
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 18) {
                    z = true;
                    break;
                }
            }
        }
        this.c = z;
    }

    public wgw(d53 d53Var) {
        this.b = (byte) 4;
        d53Var.getClass();
        this.d = d53Var;
        this.e = new s5d((byte) 1);
    }

    public wgw(j82 j82Var, j82 j82Var2) {
        this.b = (byte) 3;
        this.d = j82Var;
        this.e = j82Var2;
        this.c = true;
    }
}
