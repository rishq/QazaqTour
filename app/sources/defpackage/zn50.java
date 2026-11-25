package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zn50 extends wn40 implements y070 {
    public final av40 b;
    public final Context c;
    public final String e;
    public final tn50 f;
    public final sn50 g;
    public final VersionInfoParcel h;
    public final pa50 i;
    public vx40 k;
    public wx40 l;
    public AtomicBoolean d = new AtomicBoolean();
    public long j = -1;

    public zn50(av40 av40Var, Context context, String str, tn50 tn50Var, sn50 sn50Var, VersionInfoParcel versionInfoParcel, pa50 pa50Var) {
        this.b = av40Var;
        this.c = context;
        this.e = str;
        this.f = tn50Var;
        this.g = sn50Var;
        this.h = versionInfoParcel;
        this.i = pa50Var;
        sn50Var.g.set(this);
    }

    @Override // defpackage.mo40
    public final synchronized String A() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void B2(vy40 vy40Var) {
    }

    @Override // defpackage.mo40
    public final synchronized void C1(eb40 eb40Var) {
    }

    @Override // defpackage.mo40
    public final synchronized String E() {
        return this.e;
    }

    @Override // defpackage.y070
    public final void E1(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            b4(2);
            return;
        }
        if (i2 == 1) {
            b4(4);
        } else if (i2 != 2) {
            b4(6);
        } else {
            b4(3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    @Override // defpackage.mo40
    public final synchronized boolean G1(zzm zzmVar) {
        boolean z;
        try {
            if (!zzmVar.d.getBoolean("is_sdk_preload", false)) {
                if (((Boolean) ac40.b.e()).booleanValue()) {
                    if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (this.h.d < ((Integer) qb40.d.c.a(xa40.Pa)).intValue() || !z) {
                    cn1.t("loadAd must be called on the main UI thread.");
                }
            }
            m170 m170Var = g470.A.c;
            if (m170.g(this.c) && zzmVar.t == null) {
                zvz.T("Failed to load the ad because app ID is missing.");
                this.g.b1(qq50.e(4, null, null));
                return false;
            }
            if (a2()) {
                return false;
            }
            this.d = new AtomicBoolean();
            return this.f.a(zzmVar, this.e, new vn50(), new vwh((Object) this, (byte) 28));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mo40
    public final void G2(zzx zzxVar) {
        this.f.i.i = zzxVar;
    }

    @Override // defpackage.mo40
    public final synchronized void H() {
        cn1.t("resume must be called on the main UI thread.");
    }

    @Override // defpackage.mo40
    public final synchronized String J() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void M() {
        cn1.t("pause must be called on the main UI thread.");
    }

    @Override // defpackage.mo40
    public final synchronized void N0() {
    }

    @Override // defpackage.mo40
    public final void Q0(u640 u640Var) {
        this.g.c.set(u640Var);
    }

    @Override // defpackage.mo40
    public final synchronized boolean U1() {
        return false;
    }

    @Override // defpackage.mo40
    public final synchronized void W3(boolean z) {
    }

    @Override // defpackage.mo40
    public final synchronized vd50 a() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void a1(zzr zzrVar) {
        cn1.t("setAdSize must be called on the main UI thread.");
    }

    @Override // defpackage.mo40
    public final synchronized boolean a2() {
        lpi lpiVar;
        lpiVar = this.f.j;
        return (lpiVar == null || lpiVar.isDone()) ? false : true;
    }

    public final synchronized void b4(int i) {
        try {
            if (this.d.compareAndSet(false, true)) {
                this.g.c();
                vx40 vx40Var = this.k;
                if (vx40Var != null) {
                    wgw wgwVar = g470.A.f;
                    synchronized (wgwVar.d) {
                        try {
                            a640 a640Var = (a640) wgwVar.e;
                            if (a640Var != null) {
                                synchronized (a640Var.d) {
                                    a640Var.g.remove(vx40Var);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (this.l != null) {
                    long jElapsedRealtime = -1;
                    if (this.j != -1) {
                        g470.A.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime() - this.j;
                    }
                    this.l.d(i, jElapsedRealtime);
                }
                x();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // defpackage.mo40
    public final eg40 e() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized zzr f() {
        return null;
    }

    @Override // defpackage.y070
    public final synchronized void g0() {
        wx40 wx40Var = this.l;
        if (wx40Var != null) {
            g470.A.getClass();
            wx40Var.d(1, SystemClock.elapsedRealtime() - this.j);
        }
    }

    @Override // defpackage.y070
    public final synchronized void i1() {
        if (this.l != null) {
            g470.A.getClass();
            this.j = SystemClock.elapsedRealtime();
            int i = this.l.k;
            if (i > 0) {
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.b.d.g();
                vx40 vx40Var = new vx40(scheduledExecutorService);
                this.k = vx40Var;
                un50 un50Var = new un50(this, (byte) 1);
                synchronized (vx40Var) {
                    vx40Var.e = un50Var;
                    long j = i;
                    vx40Var.c = SystemClock.elapsedRealtime() + j;
                    vx40Var.b = scheduledExecutorService.schedule(un50Var, j, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    @Override // defpackage.mo40
    public final uw40 j() {
        return null;
    }

    @Override // defpackage.mo40
    public final Bundle k() {
        return new Bundle();
    }

    @Override // defpackage.mo40
    public final boolean k0() {
        return false;
    }

    @Override // defpackage.mo40
    public final synchronized zf50 m() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void o0() {
    }

    @Override // defpackage.mo40
    public final synchronized void p2(zzfx zzfxVar) {
    }

    @Override // defpackage.mo40
    public final h7g r() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void x() {
        cn1.t("destroy must be called on the main UI thread.");
        wx40 wx40Var = this.l;
        if (wx40Var != null) {
            wx40Var.b();
        }
    }

    @Override // defpackage.y070
    public final void C2() {
    }

    @Override // defpackage.mo40
    public final void F() {
    }

    @Override // defpackage.mo40
    public final void P() {
    }

    @Override // defpackage.mo40
    public final void R() {
    }

    @Override // defpackage.y070
    public final void U2() {
    }

    @Override // defpackage.mo40
    public final void h0() {
    }

    @Override // defpackage.y070
    public final void l0() {
    }

    @Override // defpackage.mo40
    public final void m0() {
    }

    @Override // defpackage.mo40
    public final void n0() {
    }

    @Override // defpackage.mo40
    public final void E2(eg40 eg40Var) {
    }

    @Override // defpackage.mo40
    public final void T0(uw40 uw40Var) {
    }

    @Override // defpackage.mo40
    public final void f3(h7g h7gVar) {
    }

    @Override // defpackage.mo40
    public final void g2(tm40 tm40Var) {
    }

    @Override // defpackage.mo40
    public final void g3(na50 na50Var) {
    }

    @Override // defpackage.mo40
    public final void q1(zz40 zz40Var) {
    }

    @Override // defpackage.mo40
    public final void s3(ue40 ue40Var) {
    }

    @Override // defpackage.mo40
    public final void z3(boolean z) {
    }

    @Override // defpackage.mo40
    public final void e2(zzm zzmVar, di40 di40Var) {
    }
}
