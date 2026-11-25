package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.internal.ads.zzfaw;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gj50 extends wn40 {
    public final Context b;
    public final eg40 c;
    public final dq50 d;
    public final cy40 e;
    public final FrameLayout f;
    public final pa50 g;

    public gj50(Context context, eg40 eg40Var, dq50 dq50Var, cy40 cy40Var, pa50 pa50Var) {
        this.b = context;
        this.c = eg40Var;
        this.d = dq50Var;
        this.e = cy40Var;
        this.g = pa50Var;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        View view = cy40Var.k;
        m170 m170Var = g470.A.c;
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setMinimumHeight(f().d);
        frameLayout.setMinimumWidth(f().g);
        this.f = frameLayout;
    }

    @Override // defpackage.mo40
    public final String A() {
        return this.e.f.b;
    }

    @Override // defpackage.mo40
    public final void B2(vy40 vy40Var) {
        zvz.V("setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mo40
    public final void C1(eb40 eb40Var) {
        zvz.V("setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mo40
    public final String E() {
        return this.d.f;
    }

    @Override // defpackage.mo40
    public final void E2(eg40 eg40Var) {
        zvz.V("setAdListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mo40
    public final boolean G1(zzm zzmVar) {
        zvz.V("loadAd is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    @Override // defpackage.mo40
    public final void H() {
        cn1.t("destroy must be called on the main UI thread.");
        m150 m150Var = this.e.c;
        m150Var.getClass();
        m150Var.R1(new sr1((Context) null));
    }

    @Override // defpackage.mo40
    public final String J() {
        return this.e.f.b;
    }

    @Override // defpackage.mo40
    public final void M() {
        cn1.t("destroy must be called on the main UI thread.");
        m150 m150Var = this.e.c;
        m150Var.getClass();
        m150Var.R1(new i51((Context) null, (char) 0));
    }

    @Override // defpackage.mo40
    public final void P() {
        zvz.V("setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mo40
    public final void T0(uw40 uw40Var) {
        mj50 mj50Var = this.d.c;
        if (mj50Var != null) {
            mj50Var.g(uw40Var);
        }
    }

    @Override // defpackage.mo40
    public final boolean U1() {
        cy40 cy40Var = this.e;
        return cy40Var != null && cy40Var.b.q0;
    }

    @Override // defpackage.mo40
    public final void W3(boolean z) {
        zvz.V("setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mo40
    public final vd50 a() {
        return this.e.f;
    }

    @Override // defpackage.mo40
    public final void a1(zzr zzrVar) {
        FrameLayout frameLayout;
        gt40 gt40Var;
        cn1.t("setAdSize must be called on the main UI thread.");
        cy40 cy40Var = this.e;
        if (cy40Var == null || (frameLayout = this.f) == null || (gt40Var = cy40Var.l) == null) {
            return;
        }
        gt40Var.u0(cu40.a(zzrVar));
        frameLayout.setMinimumHeight(zzrVar.d);
        frameLayout.setMinimumWidth(zzrVar.g);
        cy40Var.s = zzrVar;
    }

    @Override // defpackage.mo40
    public final boolean a2() {
        return false;
    }

    @Override // defpackage.mo40
    public final eg40 e() {
        return this.c;
    }

    @Override // defpackage.mo40
    public final zzr f() {
        cn1.t("getAdSize must be called on the main UI thread.");
        return fq50.a(this.b, Collections.singletonList(this.e.c()));
    }

    @Override // defpackage.mo40
    public final void g3(na50 na50Var) {
        if (!((Boolean) qb40.d.c.a(xa40.hb)).booleanValue()) {
            zvz.V("setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader.");
            return;
        }
        mj50 mj50Var = this.d.c;
        if (mj50Var != null) {
            try {
                if (!na50Var.d()) {
                    this.g.b();
                }
            } catch (RemoteException e) {
                zvz.S("Error in making CSI ping for reporting paid event callback", e);
            }
            mj50Var.d.set(na50Var);
        }
    }

    @Override // defpackage.mo40
    public final uw40 j() {
        return this.d.n;
    }

    @Override // defpackage.mo40
    public final Bundle k() {
        zvz.V("getAdMetadata is not supported in Ad Manager AdView returned by AdLoader.");
        return new Bundle();
    }

    @Override // defpackage.mo40
    public final boolean k0() {
        return false;
    }

    @Override // defpackage.mo40
    public final zf50 m() {
        cy40 cy40Var = this.e;
        cy40Var.getClass();
        try {
            return cy40Var.n.mo666b();
        } catch (zzfaw unused) {
            return null;
        }
    }

    @Override // defpackage.mo40
    public final void o0() {
        this.e.p.i();
    }

    @Override // defpackage.mo40
    public final void p2(zzfx zzfxVar) {
        zvz.V("setVideoOptions is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mo40
    public final h7g r() {
        return new ngn(this.f);
    }

    @Override // defpackage.mo40
    public final void s3(ue40 ue40Var) {
        zvz.V("setAdClickListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // defpackage.mo40
    public final void x() {
        cn1.t("destroy must be called on the main UI thread.");
        m150 m150Var = this.e.c;
        m150Var.getClass();
        m150Var.R1(new ho3(null, (byte) 3));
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
