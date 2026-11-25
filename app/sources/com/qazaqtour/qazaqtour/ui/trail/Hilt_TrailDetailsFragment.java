package com.qazaqtour.qazaqtour.ui.trail;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.qazaqtour.qazaqtour.BaseTrailPhotoUploadFragment;
import defpackage.akz;
import defpackage.aqu;
import defpackage.art;
import defpackage.ast;
import defpackage.b9y;
import defpackage.baw;
import defpackage.blv;
import defpackage.cgg;
import defpackage.cgn;
import defpackage.cl00;
import defpackage.cmt;
import defpackage.da2;
import defpackage.dms;
import defpackage.dpe;
import defpackage.el20;
import defpackage.el5;
import defpackage.ene;
import defpackage.fhe;
import defpackage.fs6;
import defpackage.ftg;
import defpackage.fx7;
import defpackage.g5q;
import defpackage.ghv;
import defpackage.har;
import defpackage.hi8;
import defpackage.hm2;
import defpackage.i550;
import defpackage.iet;
import defpackage.ihs;
import defpackage.il20;
import defpackage.iwd;
import defpackage.j1k;
import defpackage.jiu;
import defpackage.jlx;
import defpackage.jqs;
import defpackage.juf;
import defpackage.kf60;
import defpackage.kzz;
import defpackage.lce;
import defpackage.lj4;
import defpackage.lx7;
import defpackage.mgt;
import defpackage.ml6;
import defpackage.mlw;
import defpackage.net;
import defpackage.nz5;
import defpackage.oe00;
import defpackage.ofg;
import defpackage.ofy;
import defpackage.p28;
import defpackage.p9b;
import defpackage.pl1;
import defpackage.pn8;
import defpackage.ps8;
import defpackage.puz;
import defpackage.pw5;
import defpackage.q810;
import defpackage.qej;
import defpackage.qp1;
import defpackage.r7s;
import defpackage.s0o;
import defpackage.s9;
import defpackage.sd00;
import defpackage.sfk;
import defpackage.t5a;
import defpackage.tfj;
import defpackage.ti00;
import defpackage.tuc;
import defpackage.tx7;
import defpackage.u8h;
import defpackage.uj20;
import defpackage.v1k;
import defpackage.vge;
import defpackage.vjv;
import defpackage.vyx;
import defpackage.vz7;
import defpackage.wgc;
import defpackage.wz7;
import defpackage.xcp;
import defpackage.xfg;
import defpackage.xp30;
import defpackage.xyb;
import defpackage.ypu;
import defpackage.ys00;
import defpackage.yvx;
import defpackage.z63;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Hilt_TrailDetailsFragment extends BaseTrailPhotoUploadFragment implements fhe {
    public uj20 v;
    public volatile qp1 x;
    public boolean w = false;
    public final Object y = new Object();
    public boolean z = false;

    @Override // defpackage.ehe
    public final Object C() {
        if (this.x == null) {
            synchronized (this.y) {
                try {
                    if (this.x == null) {
                        this.x = new qp1(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.x.C();
    }

    @Override // androidx.fragment.app.Fragment
    public final Context getContext() {
        if (super.getContext() == null && !this.w) {
            return null;
        }
        i0();
        return this.v;
    }

    @Override // androidx.fragment.app.Fragment, defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        il20 defaultViewModelProviderFactory = super.getDefaultViewModelProviderFactory();
        lx7 lx7Var = ((wz7) ((ps8) ml6.D(ps8.class, this))).c;
        pn8 pn8VarC = lx7Var.c();
        i550 i550Var = new i550((Object) lx7Var.c, (Object) lx7Var.d, (byte) 21);
        defaultViewModelProviderFactory.getClass();
        return new juf(pn8VarC, defaultViewModelProviderFactory, i550Var);
    }

    public final void i0() {
        if (this.v == null) {
            Context context = super.getContext();
            context.getClass();
            uj20 uj20Var = new uj20(context);
            el5 el5Var = new el5(uj20Var, (byte) 4);
            uj20Var.a = null;
            getLifecycle().a(el5Var);
            this.v = uj20Var;
            Context context2 = super.getContext();
            context2.getClass();
            ((p28) ((iwd) ml6.D(iwd.class, kf60.B(context2.getApplicationContext())))).getClass();
            int i = cgg.d;
            jqs jqsVar = jqs.k;
            qej.J(jqsVar.i <= 1, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
            this.w = jqsVar.isEmpty() ? true : ((Boolean) ((ofg) jqsVar.iterator()).next()).booleanValue();
        }
    }

    public final void j0() {
        if (this.z) {
            return;
        }
        this.z = true;
        puz puzVar = (puz) C();
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this;
        wz7 wz7Var = (wz7) puzVar;
        lx7 lx7Var = wz7Var.c;
        trailDetailsFragment.b = lx7Var.b();
        p28 p28Var = wz7Var.a;
        trailDetailsFragment.j = new xp30(p28Var.m0());
        trailDetailsFragment.l = (oe00) p28Var.A6.get();
        trailDetailsFragment.m = (z63) p28Var.h3.get();
        trailDetailsFragment.n = (sd00) p28Var.y6.get();
        trailDetailsFragment.o = (ti00) p28Var.r5.get();
        trailDetailsFragment.p = (s9) p28Var.V2.get();
        trailDetailsFragment.q = (yvx) p28Var.R2.get();
        trailDetailsFragment.r = (s0o) p28Var.N3.get();
        trailDetailsFragment.s = new tuc(p28Var.c.b, p28Var.M1(), (ofy) p28Var.c3.get());
        trailDetailsFragment.t = p28Var.M1();
        trailDetailsFragment.u = (ofy) p28Var.c3.get();
        trailDetailsFragment.A = (r7s) p28Var.d7.get();
        trailDetailsFragment.B = (baw) p28Var.S8.get();
        trailDetailsFragment.C = new t5a((baw) p28Var.S8.get(), new ypu((byte) 1), (jlx) wz7Var.d.get(), (ghv) wz7Var.C.get(), (wgc) wz7Var.D.get());
        pl1 pl1VarA = xfg.a(13);
        pl1VarA.g(g5q.class, lx7Var.o);
        pl1VarA.g(ihs.class, lx7Var.r);
        pl1VarA.g(iet.class, lx7Var.s);
        pl1VarA.g(mgt.class, lx7Var.t);
        pl1VarA.g(art.class, lx7Var.u);
        pl1VarA.g(net.class, lx7Var.w);
        pl1VarA.g(xcp.class, lx7Var.x);
        pl1VarA.g(b9y.class, lx7Var.D);
        pl1VarA.g(fs6.class, lx7Var.G);
        pl1VarA.g(dms.class, lx7Var.I);
        pl1VarA.g(blv.class, wz7Var.F);
        pl1VarA.g(vjv.class, wz7Var.G);
        pl1VarA.g(nz5.class, wz7Var.H);
        trailDetailsFragment.D = new el20(pl1VarA.d(true));
        trailDetailsFragment.E = (vyx) p28Var.W3.get();
        tx7 tx7Var = wz7Var.b;
        trailDetailsFragment.F = tx7Var.b();
        trailDetailsFragment.G = (kzz) tx7Var.l.get();
        trailDetailsFragment.H = new vge((s9) p28Var.V2.get(), (ast) p28Var.n6.get(), (tfj) p28Var.D2.get());
        trailDetailsFragment.I = new pw5();
        trailDetailsFragment.J = (jiu) lx7Var.T.get();
        trailDetailsFragment.K = p28Var.E0();
        trailDetailsFragment.L = (cl00) tx7Var.m.get();
        trailDetailsFragment.M = (aqu) wz7Var.P.get();
        trailDetailsFragment.N = (hm2) p28Var.U2.get();
        trailDetailsFragment.O = (hi8) lx7Var.J.get();
        trailDetailsFragment.P = (lce) tx7Var.g.get();
        trailDetailsFragment.Q = (akz) p28Var.od.get();
        trailDetailsFragment.R = (ene) p28Var.u4.get();
        trailDetailsFragment.S = (q810) p28Var.M7.get();
        trailDetailsFragment.T = (u8h) p28Var.p4.get();
        p28 p28Var2 = tx7Var.c;
        trailDetailsFragment.U = new p9b((s9) p28Var2.V2.get(), p28Var2.c.b);
        trailDetailsFragment.V = new lj4((ofy) p28Var.c3.get(), (byte) 1);
        trailDetailsFragment.I1 = (fx7) lx7Var.S.get();
        trailDetailsFragment.L1 = (xyb) p28Var.ea.get();
        trailDetailsFragment.M1 = (da2) wz7Var.T.get();
        trailDetailsFragment.N1 = (har) wz7Var.U.get();
        trailDetailsFragment.O1 = (dpe) p28Var.L7.get();
        trailDetailsFragment.P1 = (ys00) wz7Var.V.get();
        trailDetailsFragment.R1 = new ftg((hm2) p28Var.k3.get(), (sfk) p28Var.E5.get(), (cgn) p28Var.Y4.get(), (v1k) p28Var.s5.get(), (j1k) p28Var.f5.get(), p28Var.f0());
        trailDetailsFragment.S1 = (mlw) p28Var.H5.get();
        trailDetailsFragment.g2 = (vz7) wz7Var.W.get();
        trailDetailsFragment.k2 = (cmt) tx7Var.n.get();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        boolean z;
        super.onAttach(activity);
        Context baseContext = this.v;
        if (baseContext != null) {
            while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof Activity)) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (baseContext == activity) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        qej.J(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        i0();
        j0();
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        layoutInflaterOnGetLayoutInflater.getClass();
        Context context = layoutInflaterOnGetLayoutInflater.getContext();
        context.getClass();
        uj20 uj20Var = new uj20(context);
        el5 el5Var = new el5(uj20Var, (byte) 4);
        uj20Var.a = layoutInflaterOnGetLayoutInflater;
        getLifecycle().a(el5Var);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(uj20Var);
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        i0();
        j0();
    }
}
