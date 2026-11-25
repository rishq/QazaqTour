package com.qazaqtour.qazaqtour.ui.foryou;

import android.net.ConnectivityManager;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import defpackage.a23;
import defpackage.am0;
import defpackage.ast;
import defpackage.bpg;
import defpackage.cgg;
import defpackage.dte;
import defpackage.dy9;
import defpackage.egn;
import defpackage.fbr;
import defpackage.fx7;
import defpackage.gh5;
import defpackage.gx7;
import defpackage.hx7;
import defpackage.hz0;
import defpackage.il9;
import defpackage.io6;
import defpackage.iso;
import defpackage.j740;
import defpackage.jiu;
import defpackage.juo;
import defpackage.k1g;
import defpackage.k6o;
import defpackage.k7i;
import defpackage.kf;
import defpackage.kol;
import defpackage.ln1;
import defpackage.luf;
import defpackage.lx7;
import defpackage.o8v;
import defpackage.ofy;
import defpackage.owm;
import defpackage.p28;
import defpackage.p9b;
import defpackage.pl40;
import defpackage.pvk;
import defpackage.rrd;
import defpackage.s0o;
import defpackage.s36;
import defpackage.s9;
import defpackage.srd;
import defpackage.trd;
import defpackage.tx7;
import defpackage.u8h;
import defpackage.ucb;
import defpackage.ued;
import defpackage.un8;
import defpackage.uo1;
import defpackage.uwl;
import defpackage.v23;
import defpackage.vbh;
import defpackage.vlf;
import defpackage.vrd;
import defpackage.vvk;
import defpackage.xme;
import defpackage.xo1;
import defpackage.ycd;
import defpackage.yvk;
import defpackage.zdk;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ForYouActivity extends v23 implements a23 {
    public static final /* synthetic */ int M = 0;
    public boolean I = false;
    public uwl J;
    public owm K;
    public cgg L;

    public ForYouActivity() {
        addOnContextAvailableListener(new luf(this, (byte) 1));
    }

    @Override // defpackage.v23
    public final int L() {
        return R.menu.bottom_navigation_for_you;
    }

    @Override // defpackage.v23
    public final int N() {
        return R.id.navigation_for_you;
    }

    @Override // defpackage.v23
    public final k6o P() {
        return k6o.FOR_YOU;
    }

    @Override // defpackage.v23
    public final void T() {
        ln1.f0(vbh.B(getLifecycle()), null, null, new srd(this, null), 3);
    }

    public final uwl W() {
        uwl uwlVar = this.J;
        if (uwlVar != null) {
            return uwlVar;
        }
        Intrinsics.l("navigator");
        throw null;
    }

    @Override // defpackage.a23
    public final uo1 c() {
        kol kolVar = (kol) CollectionsKt.U(W().a);
        kolVar.getClass();
        return kolVar.equals(yvk.INSTANCE) ? uo1.MEMBERSHIP : uo1.FOR_YOU;
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Continuation continuation = null;
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        getSupportActionBar().g();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.full_screen_layout);
        byte b = 6;
        ComposeView composeView = new ComposeView(this, null, 6);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, -1884838856, new rrd(this, (byte) 0)));
        viewGroup.addView(composeView);
        un8 un8Var = new un8(this);
        owm owmVar = this.K;
        if (owmVar == null) {
            Intrinsics.l("slotRoot");
            throw null;
        }
        p9b p9bVar = (p9b) owmVar.c;
        ucb ucbVar = new ucb(j740.v(ued.c(j740.v(new kf(((dte) p9bVar.c).a(), (byte) 8)), new k1g(continuation, p9bVar, b))), owmVar, (byte) 14);
        ln1.f0(vbh.B(getLifecycle()), null, null, new s36(un8Var, k7i.STARTED, (ycd) ucbVar, (Continuation) null, (Object) this, (byte) 25), 3);
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        K().d(c(), true);
    }

    @Override // defpackage.z13
    public final void t() {
        if (this.I) {
            return;
        }
        this.I = true;
        lx7 lx7Var = (lx7) ((trd) C());
        p28 p28Var = lx7Var.c;
        this.h = (ast) p28Var.n6.get();
        this.k = (ofy) p28Var.c3.get();
        this.l = (ConnectivityManager) p28Var.W2.get();
        this.m = (s0o) p28Var.N3.get();
        this.n = lx7Var.b();
        il9.a(p28Var.Q7);
        this.q = (hz0) p28Var.T2.get();
        this.r = (xo1) p28Var.J9.get();
        il9.a(p28Var.K9);
        this.s = (s9) p28Var.V2.get();
        this.t = (io6) p28Var.x8.get();
        this.u = (io6) p28Var.M2.get();
        this.v = (u8h) p28Var.p4.get();
        this.w = p28Var.P1();
        this.x = p28Var.a0();
        this.y = p28Var.n1();
        this.z = (fbr) lx7Var.R.get();
        this.A = il9.a(p28Var.S8);
        tx7 tx7Var = lx7Var.d;
        this.J = (uwl) tx7Var.i.get();
        this.K = new owm((Object) tx7Var.c.n1(), (byte) 22);
        fx7 fx7Var = (fx7) lx7Var.S.get();
        juo juoVar = (juo) lx7Var.U.get();
        gx7 gx7Var = (gx7) lx7Var.X.get();
        gx7Var.getClass();
        pl40 pl40Var = new pl40(fx7Var, juoVar, gx7Var.a(new iso(UpsellTrigger.Generic.ForYouBannerCta, am0.ForYou, bpg.ForYou)));
        byte b = 0;
        vrd vrdVar = new vrd(pl40Var, b);
        gx7 gx7Var2 = (gx7) lx7Var.X.get();
        gx7Var2.getClass();
        o8v o8vVarA = gx7Var2.a(new iso(null, am0.Membership, bpg.Membership));
        vvk vvkVar = (vvk) lx7Var.Y.get();
        fx7 fx7Var2 = (fx7) lx7Var.S.get();
        vvkVar.getClass();
        fx7Var2.getClass();
        xme xmeVar = new xme();
        xmeVar.b = o8vVarA;
        xmeVar.c = vvkVar;
        xmeVar.d = fx7Var2;
        this.L = cgg.s(3, vrdVar, new pvk(xmeVar, b), new egn((Object) new zdk((hx7) lx7Var.b0.get(), (jiu) lx7Var.T.get(), (juo) lx7Var.U.get(), (uwl) tx7Var.i.get()), (byte) 20));
    }

    @Override // defpackage.z13
    public final boolean u() {
        return true;
    }
}
