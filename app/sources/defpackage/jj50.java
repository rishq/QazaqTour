package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzfaw;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jj50 extends wn40 {
    public final Context b;
    public final ao50 c;
    public final String d;
    public final mj50 e;
    public zzr f;
    public final cq50 g;
    public final VersionInfoParcel h;
    public final pa50 i;
    public cy40 j;

    public jj50(Context context, zzr zzrVar, String str, ao50 ao50Var, mj50 mj50Var, VersionInfoParcel versionInfoParcel, pa50 pa50Var) {
        this.b = context;
        this.c = ao50Var;
        this.f = zzrVar;
        this.d = str;
        this.e = mj50Var;
        this.g = ao50Var.k;
        this.h = versionInfoParcel;
        this.i = pa50Var;
        ao50Var.h.O1(this, ao50Var.b);
    }

    @Override // defpackage.mo40
    public final synchronized String A() {
        cy40 cy40Var = this.j;
        if (cy40Var == null) {
            return null;
        }
        return cy40Var.f.b;
    }

    @Override // defpackage.mo40
    public final synchronized void B2(vy40 vy40Var) {
        cn1.t("setCorrelationIdProvider must be called on the main UI thread");
        this.g.u = vy40Var;
    }

    @Override // defpackage.mo40
    public final synchronized void C1(eb40 eb40Var) {
        cn1.t("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.c.g = eb40Var;
    }

    @Override // defpackage.mo40
    public final synchronized String E() {
        return this.d;
    }

    @Override // defpackage.mo40
    public final void E2(eg40 eg40Var) {
        if (c4()) {
            cn1.t("setAdListener must be called on the main UI thread.");
        }
        this.e.b.set(eg40Var);
    }

    @Override // defpackage.mo40
    public final synchronized boolean G1(zzm zzmVar) {
        zzr zzrVar = this.f;
        synchronized (this) {
            cq50 cq50Var = this.g;
            cq50Var.b = zzrVar;
            cq50Var.q = this.f.o;
        }
        return b4(zzmVar);
        return b4(zzmVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003d, B:15:0x0041, B:12:0x0038), top: B:22:0x0001 }] */
    @Override // defpackage.mo40
    public final synchronized void H() {
        try {
            if (((Boolean) ac40.f.e()).booleanValue()) {
                qa40 qa40Var = xa40.Ka;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    if (this.h.d < ((Integer) qb40Var.c.a(xa40.Qa)).intValue()) {
                        cn1.t("resume must be called on the main UI thread.");
                    }
                } else {
                    cn1.t("resume must be called on the main UI thread.");
                }
            } else {
                cn1.t("resume must be called on the main UI thread.");
            }
            cy40 cy40Var = this.j;
            if (cy40Var != null) {
                m150 m150Var = cy40Var.c;
                m150Var.getClass();
                m150Var.R1(new sr1((Context) null));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mo40
    public final synchronized String J() {
        cy40 cy40Var = this.j;
        if (cy40Var == null) {
            return null;
        }
        return cy40Var.f.b;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003d, B:15:0x0041, B:12:0x0038), top: B:22:0x0001 }] */
    @Override // defpackage.mo40
    public final synchronized void M() {
        try {
            if (((Boolean) ac40.e.e()).booleanValue()) {
                qa40 qa40Var = xa40.Ma;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    if (this.h.d < ((Integer) qb40Var.c.a(xa40.Qa)).intValue()) {
                        cn1.t("pause must be called on the main UI thread.");
                    }
                } else {
                    cn1.t("pause must be called on the main UI thread.");
                }
            } else {
                cn1.t("pause must be called on the main UI thread.");
            }
            cy40 cy40Var = this.j;
            if (cy40Var != null) {
                m150 m150Var = cy40Var.c;
                m150Var.getClass();
                m150Var.R1(new i51((Context) null, (char) 0));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mo40
    public final void P() {
        cn1.t("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // defpackage.mo40
    public final void T0(uw40 uw40Var) {
        if (c4()) {
            cn1.t("setAppEventListener must be called on the main UI thread.");
        }
        this.e.g(uw40Var);
    }

    @Override // defpackage.mo40
    public final synchronized boolean U1() {
        cy40 cy40Var = this.j;
        return cy40Var != null && cy40Var.b.q0;
    }

    @Override // defpackage.mo40
    public final synchronized void W3(boolean z) {
        try {
            if (c4()) {
                cn1.t("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.g.e = z;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mo40
    public final synchronized vd50 a() {
        cy40 cy40Var;
        if (((Boolean) qb40.d.c.a(xa40.r6)).booleanValue() && (cy40Var = this.j) != null) {
            return cy40Var.f;
        }
        return null;
    }

    @Override // defpackage.mo40
    public final synchronized void a1(zzr zzrVar) {
        cn1.t("setAdSize must be called on the main UI thread.");
        this.g.b = zzrVar;
        this.f = zzrVar;
        cy40 cy40Var = this.j;
        if (cy40Var != null) {
            FrameLayout frameLayout = this.c.f;
            gt40 gt40Var = cy40Var.l;
            if (gt40Var != null) {
                gt40Var.u0(cu40.a(zzrVar));
                frameLayout.setMinimumHeight(zzrVar.d);
                frameLayout.setMinimumWidth(zzrVar.g);
                cy40Var.s = zzrVar;
            }
        }
    }

    @Override // defpackage.mo40
    public final synchronized boolean a2() {
        return this.c.a();
    }

    public final synchronized boolean b4(zzm zzmVar) {
        try {
            if (c4()) {
                cn1.t("loadAd must be called on the main UI thread.");
            }
            m170 m170Var = g470.A.c;
            if (!m170.g(this.b) || zzmVar.t != null) {
                nq50.b(this.b, zzmVar.g);
                return this.c.b(zzmVar, this.d, null, new qvy((Object) this, (byte) 25));
            }
            zvz.T("Failed to load the ad because app ID is missing.");
            mj50 mj50Var = this.e;
            if (mj50Var != null) {
                mj50Var.b1(qq50.e(4, null, null));
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final boolean c4() {
        boolean z;
        if (((Boolean) ac40.d.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return this.h.d < ((Integer) qb40.d.c.a(xa40.Pa)).intValue() || !z;
    }

    @Override // defpackage.mo40
    public final eg40 e() {
        return this.e.a();
    }

    @Override // defpackage.mo40
    public final synchronized zzr f() {
        cn1.t("getAdSize must be called on the main UI thread.");
        cy40 cy40Var = this.j;
        if (cy40Var != null) {
            return fq50.a(this.b, Collections.singletonList(cy40Var.c()));
        }
        return this.g.b;
    }

    @Override // defpackage.mo40
    public final void g3(na50 na50Var) {
        if (c4()) {
            cn1.t("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!na50Var.d()) {
                this.i.b();
            }
        } catch (RemoteException e) {
            zvz.S("Error in making CSI ping for reporting paid event callback", e);
        }
        this.e.d.set(na50Var);
    }

    @Override // defpackage.mo40
    public final uw40 j() {
        uw40 uw40Var;
        mj50 mj50Var = this.e;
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
    public final boolean k0() {
        return false;
    }

    @Override // defpackage.mo40
    public final synchronized zf50 m() {
        cn1.t("getVideoController must be called from the main thread.");
        cy40 cy40Var = this.j;
        zf50 zf50VarMo666b = null;
        if (cy40Var == null) {
            return null;
        }
        try {
            zf50VarMo666b = cy40Var.n.mo666b();
        } catch (zzfaw unused) {
        }
        return zf50VarMo666b;
    }

    @Override // defpackage.mo40
    public final synchronized void o0() {
        cn1.t("recordManualImpression must be called on the main UI thread.");
        cy40 cy40Var = this.j;
        if (cy40Var != null) {
            cy40Var.p.i();
        }
    }

    @Override // defpackage.mo40
    public final synchronized void p2(zzfx zzfxVar) {
        try {
            if (c4()) {
                cn1.t("setVideoOptions must be called on the main UI thread.");
            }
            this.g.d = zzfxVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mo40
    public final h7g r() {
        if (c4()) {
            cn1.t("getAdFrame must be called on the main UI thread.");
        }
        return new ngn(this.c.f);
    }

    @Override // defpackage.mo40
    public final void s3(ue40 ue40Var) {
        if (c4()) {
            cn1.t("setAdListener must be called on the main UI thread.");
        }
        oj50 oj50Var = this.c.e;
        synchronized (oj50Var) {
            oj50Var.b = ue40Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003d, B:15:0x0041, B:12:0x0038), top: B:22:0x0001 }] */
    @Override // defpackage.mo40
    public final synchronized void x() {
        try {
            if (((Boolean) ac40.c.e()).booleanValue()) {
                qa40 qa40Var = xa40.La;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    if (this.h.d < ((Integer) qb40Var.c.a(xa40.Qa)).intValue()) {
                        cn1.t("destroy must be called on the main UI thread.");
                    }
                } else {
                    cn1.t("destroy must be called on the main UI thread.");
                }
            } else {
                cn1.t("destroy must be called on the main UI thread.");
            }
            cy40 cy40Var = this.j;
            if (cy40Var != null) {
                m150 m150Var = cy40Var.c;
                m150Var.getClass();
                m150Var.R1(new ho3(null, (byte) 3));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.mo40
    public final void F() {
    }

    @Override // defpackage.mo40
    public final void N0() {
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
    public final void G2(zzx zzxVar) {
    }

    @Override // defpackage.mo40
    public final void Q0(u640 u640Var) {
    }

    @Override // defpackage.mo40
    public final void f3(h7g h7gVar) {
    }

    @Override // defpackage.mo40
    public final void g2(tm40 tm40Var) {
    }

    @Override // defpackage.mo40
    public final void q1(zz40 zz40Var) {
    }

    @Override // defpackage.mo40
    public final void z3(boolean z) {
    }

    @Override // defpackage.mo40
    public final void e2(zzm zzmVar, di40 di40Var) {
    }
}
