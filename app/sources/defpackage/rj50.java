package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rj50 extends wn40 {
    public final zzr b;
    public final Context c;
    public final qo50 d;
    public final String e;
    public final VersionInfoParcel f;
    public final mj50 g;
    public final vo50 h;
    public final x340 i;
    public final pa50 j;
    public w450 k;
    public boolean l = ((Boolean) qb40.d.c.a(xa40.F0)).booleanValue();

    public rj50(Context context, zzr zzrVar, String str, qo50 qo50Var, mj50 mj50Var, vo50 vo50Var, VersionInfoParcel versionInfoParcel, x340 x340Var, pa50 pa50Var) {
        this.b = zzrVar;
        this.e = str;
        this.c = context;
        this.d = qo50Var;
        this.g = mj50Var;
        this.h = vo50Var;
        this.f = versionInfoParcel;
        this.i = x340Var;
        this.j = pa50Var;
    }

    @Override // defpackage.mo40
    public final synchronized String A() {
        w450 w450Var = this.k;
        if (w450Var == null) {
            return null;
        }
        return w450Var.f.b;
    }

    @Override // defpackage.mo40
    public final synchronized void C1(eb40 eb40Var) {
        cn1.t("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.d.f = eb40Var;
    }

    @Override // defpackage.mo40
    public final synchronized String E() {
        return this.e;
    }

    @Override // defpackage.mo40
    public final void E2(eg40 eg40Var) {
        cn1.t("setAdListener must be called on the main UI thread.");
        this.g.b.set(eg40Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    @Override // defpackage.mo40
    public final synchronized boolean G1(zzm zzmVar) {
        boolean z;
        try {
            if (!zzmVar.d.getBoolean("is_sdk_preload", false)) {
                if (((Boolean) ac40.g.e()).booleanValue()) {
                    if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (this.f.d < ((Integer) qb40.d.c.a(xa40.Pa)).intValue() || !z) {
                    cn1.t("loadAd must be called on the main UI thread.");
                }
            }
            m170 m170Var = g470.A.c;
            if (m170.g(this.c) && zzmVar.t == null) {
                zvz.T("Failed to load the ad because app ID is missing.");
                mj50 mj50Var = this.g;
                if (mj50Var != null) {
                    mj50Var.b1(qq50.e(4, null, null));
                }
            } else if (!b4()) {
                nq50.b(this.c, zzmVar.g);
                this.k = null;
                return this.d.b(zzmVar, this.e, new oo50(this.b), new gfz(this, (byte) 23));
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mo40
    public final synchronized void H() {
        cn1.t("resume must be called on the main UI thread.");
        w450 w450Var = this.k;
        if (w450Var != null) {
            m150 m150Var = w450Var.c;
            m150Var.getClass();
            m150Var.R1(new sr1((Context) null));
        }
    }

    @Override // defpackage.mo40
    public final synchronized String J() {
        w450 w450Var = this.k;
        if (w450Var == null) {
            return null;
        }
        return w450Var.f.b;
    }

    @Override // defpackage.mo40
    public final synchronized void M() {
        cn1.t("pause must be called on the main UI thread.");
        w450 w450Var = this.k;
        if (w450Var != null) {
            m150 m150Var = w450Var.c;
            m150Var.getClass();
            m150Var.R1(new i51((Context) null, (char) 0));
        }
    }

    @Override // defpackage.mo40
    public final synchronized void N0() {
        cn1.t("showInterstitial must be called on the main UI thread.");
        if (this.k == null) {
            zvz.W("Interstitial can not be shown before loaded.");
            this.g.l(qq50.e(9, null, null));
        } else {
            if (((Boolean) qb40.d.c.a(xa40.L2)).booleanValue()) {
                this.i.b.f(new Throwable().getStackTrace());
            }
            this.k.b(null, this.l);
        }
    }

    @Override // defpackage.mo40
    public final void P() {
        cn1.t("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // defpackage.mo40
    public final void T0(uw40 uw40Var) {
        cn1.t("setAppEventListener must be called on the main UI thread.");
        this.g.g(uw40Var);
    }

    @Override // defpackage.mo40
    public final synchronized boolean U1() {
        return false;
    }

    @Override // defpackage.mo40
    public final synchronized vd50 a() {
        w450 w450Var;
        if (((Boolean) qb40.d.c.a(xa40.r6)).booleanValue() && (w450Var = this.k) != null) {
            return w450Var.f;
        }
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized boolean a2() {
        return this.d.a();
    }

    public final synchronized boolean b4() {
        w450 w450Var = this.k;
        return (w450Var == null || w450Var.n.c.get()) ? false : true;
    }

    @Override // defpackage.mo40
    public final eg40 e() {
        return this.g.a();
    }

    @Override // defpackage.mo40
    public final void e2(zzm zzmVar, di40 di40Var) {
        this.g.e.set(di40Var);
        G1(zzmVar);
    }

    @Override // defpackage.mo40
    public final zzr f() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void f3(h7g h7gVar) {
        if (this.k == null) {
            zvz.W("Interstitial can not be shown before loaded.");
            this.g.l(qq50.e(9, null, null));
            return;
        }
        if (((Boolean) qb40.d.c.a(xa40.L2)).booleanValue()) {
            this.i.b.f(new Throwable().getStackTrace());
        }
        this.k.b((Activity) ngn.E3(h7gVar), this.l);
    }

    @Override // defpackage.mo40
    public final void g2(tm40 tm40Var) {
        this.h.f.set(tm40Var);
    }

    @Override // defpackage.mo40
    public final void g3(na50 na50Var) {
        cn1.t("setPaidEventListener must be called on the main UI thread.");
        try {
            if (!na50Var.d()) {
                this.j.b();
            }
        } catch (RemoteException e) {
            zvz.S("Error in making CSI ping for reporting paid event callback", e);
        }
        this.g.d.set(na50Var);
    }

    @Override // defpackage.mo40
    public final uw40 j() {
        uw40 uw40Var;
        mj50 mj50Var = this.g;
        synchronized (mj50Var) {
            uw40Var = (uw40) mj50Var.c.get();
        }
        return uw40Var;
    }

    @Override // defpackage.mo40
    public final Bundle k() {
        cn1.t("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // defpackage.mo40
    public final synchronized boolean k0() {
        cn1.t("isLoaded must be called on the main UI thread.");
        return b4();
    }

    @Override // defpackage.mo40
    public final zf50 m() {
        return null;
    }

    @Override // defpackage.mo40
    public final void q1(zz40 zz40Var) {
        this.g.f.set(zz40Var);
    }

    @Override // defpackage.mo40
    public final h7g r() {
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void x() {
        cn1.t("destroy must be called on the main UI thread.");
        w450 w450Var = this.k;
        if (w450Var != null) {
            m150 m150Var = w450Var.c;
            m150Var.getClass();
            m150Var.R1(new ho3(null, (byte) 3));
        }
    }

    @Override // defpackage.mo40
    public final synchronized void z3(boolean z) {
        cn1.t("setImmersiveMode must be called on the main UI thread.");
        this.l = z;
    }

    @Override // defpackage.mo40
    public final void F() {
    }

    @Override // defpackage.mo40
    public final void R() {
    }

    @Override // defpackage.mo40
    public final void h0() {
    }

    @Override // defpackage.mo40
    public final void m0() {
    }

    @Override // defpackage.mo40
    public final void n0() {
    }

    @Override // defpackage.mo40
    public final void o0() {
    }

    @Override // defpackage.mo40
    public final void B2(vy40 vy40Var) {
    }

    @Override // defpackage.mo40
    public final void G2(zzx zzxVar) {
    }

    @Override // defpackage.mo40
    public final void Q0(u640 u640Var) {
    }

    @Override // defpackage.mo40
    public final void W3(boolean z) {
    }

    @Override // defpackage.mo40
    public final void a1(zzr zzrVar) {
    }

    @Override // defpackage.mo40
    public final void p2(zzfx zzfxVar) {
    }

    @Override // defpackage.mo40
    public final void s3(ue40 ue40Var) {
    }
}
