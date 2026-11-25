package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbkm;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pb50 {
    public final long d;
    public final Context f;
    public final WeakReference g;
    public final o950 h;
    public final pp40 i;
    public final Executor j;
    public final ScheduledExecutorService k;
    public final ta50 l;
    public final VersionInfoParcel m;
    public final a450 o;
    public final is50 p;
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;
    public final sp40 e = new sp40();
    public final ConcurrentHashMap n = new ConcurrentHashMap();
    public boolean q = true;

    public pb50(Executor executor, Context context, WeakReference weakReference, pp40 pp40Var, o950 o950Var, ScheduledExecutorService scheduledExecutorService, ta50 ta50Var, VersionInfoParcel versionInfoParcel, a450 a450Var, is50 is50Var) {
        this.h = o950Var;
        this.f = context;
        this.g = weakReference;
        this.i = pp40Var;
        this.k = scheduledExecutorService;
        this.j = executor;
        this.l = ta50Var;
        this.m = versionInfoParcel;
        this.o = a450Var;
        this.p = is50Var;
        g470.A.getClass();
        this.d = SystemClock.elapsedRealtime();
        d(0, false, "com.google.android.gms.ads.MobileAds", "");
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.n;
        for (String str : concurrentHashMap.keySet()) {
            zzbkm zzbkmVar = (zzbkm) concurrentHashMap.get(str);
            arrayList.add(new zzbkm(zzbkmVar.d, zzbkmVar.c, str, zzbkmVar.e));
        }
        return arrayList;
    }

    public final void b() {
        final byte b = 0;
        final byte b2 = 1;
        if (!((Boolean) ic40.a.e()).booleanValue()) {
            int i = this.m.d;
            qa40 qa40Var = xa40.M1;
            qb40 qb40Var = qb40.d;
            if (i >= ((Integer) qb40Var.c.a(qa40Var)).intValue() && this.q) {
                if (this.a) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.a) {
                            return;
                        }
                        this.l.d();
                        this.o.d();
                        sp40 sp40Var = this.e;
                        sp40Var.b.k(new Runnable(this) { // from class: ib50
                            public final /* synthetic */ pb50 c;

                            {
                                this.c = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                pb50 pb50Var = this.c;
                                switch (b3) {
                                    case 0:
                                        synchronized (pb50Var) {
                                            try {
                                                if (pb50Var.c) {
                                                    return;
                                                }
                                                g470.A.getClass();
                                                pb50Var.d((int) (SystemClock.elapsedRealtime() - pb50Var.d), false, "com.google.android.gms.ads.MobileAds", "Timeout.");
                                                pb50Var.l.a("com.google.android.gms.ads.MobileAds", RtspHeaders.Values.TIMEOUT);
                                                pb50Var.o.a("com.google.android.gms.ads.MobileAds", RtspHeaders.Values.TIMEOUT);
                                                pb50Var.e.b(new Exception());
                                                return;
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    default:
                                        ta50 ta50Var = pb50Var.l;
                                        synchronized (ta50Var) {
                                            try {
                                                if (((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue() && !ta50Var.d) {
                                                    HashMap mapE = ta50Var.e();
                                                    mapE.put("action", "init_finished");
                                                    ta50Var.b.add(mapE);
                                                    Iterator it = ta50Var.b.iterator();
                                                    while (it.hasNext()) {
                                                        ta50Var.f.b((Map) it.next(), false);
                                                    }
                                                    ta50Var.d = true;
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        pb50Var.o.c();
                                        pb50Var.b = true;
                                        return;
                                }
                            }
                        }, this.i);
                        this.a = true;
                        lpi lpiVarC = c();
                        this.k.schedule(new Runnable(this) { // from class: ib50
                            public final /* synthetic */ pb50 c;

                            {
                                this.c = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                pb50 pb50Var = this.c;
                                switch (b3) {
                                    case 0:
                                        synchronized (pb50Var) {
                                            try {
                                                if (pb50Var.c) {
                                                    return;
                                                }
                                                g470.A.getClass();
                                                pb50Var.d((int) (SystemClock.elapsedRealtime() - pb50Var.d), false, "com.google.android.gms.ads.MobileAds", "Timeout.");
                                                pb50Var.l.a("com.google.android.gms.ads.MobileAds", RtspHeaders.Values.TIMEOUT);
                                                pb50Var.o.a("com.google.android.gms.ads.MobileAds", RtspHeaders.Values.TIMEOUT);
                                                pb50Var.e.b(new Exception());
                                                return;
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    default:
                                        ta50 ta50Var = pb50Var.l;
                                        synchronized (ta50Var) {
                                            try {
                                                if (((Boolean) qb40.d.c.a(xa40.Y1)).booleanValue() && !ta50Var.d) {
                                                    HashMap mapE = ta50Var.e();
                                                    mapE.put("action", "init_finished");
                                                    ta50Var.b.add(mapE);
                                                    Iterator it = ta50Var.b.iterator();
                                                    while (it.hasNext()) {
                                                        ta50Var.f.b((Map) it.next(), false);
                                                    }
                                                    ta50Var.d = true;
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        pb50Var.o.c();
                                        pb50Var.b = true;
                                        return;
                                }
                            }
                        }, ((Long) qb40Var.c.a(xa40.O1)).longValue(), TimeUnit.SECONDS);
                        vo30 vo30Var = new vo30((Object) this, (byte) 14);
                        lpiVarC.k(new d660(lpiVarC, vo30Var, b), this.i);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (this.a) {
            return;
        }
        d(0, true, "com.google.android.gms.ads.MobileAds", "");
        this.e.a(Boolean.FALSE);
        this.a = true;
        this.b = true;
    }

    public final synchronized lpi c() {
        g470 g470Var = g470.A;
        String str = g470Var.g.d().n().e;
        if (!TextUtils.isEmpty(str)) {
            return ha50.e(str);
        }
        sp40 sp40Var = new sp40();
        mp60 mp60VarD = g470Var.g.d();
        mp60VarD.c.add(new z250(this, sp40Var, (byte) 3));
        return sp40Var;
    }

    public final void d(int i, boolean z, String str, String str2) {
        this.n.put(str, new zzbkm(i, z, str, str2));
    }
}
