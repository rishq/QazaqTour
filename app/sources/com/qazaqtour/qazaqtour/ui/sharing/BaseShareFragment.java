package com.qazaqtour.qazaqtour.ui.sharing;

import android.net.ConnectivityManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import defpackage.al5;
import defpackage.bfw;
import defpackage.c2w;
import defpackage.cn1;
import defpackage.dgh;
import defpackage.e78;
import defpackage.gfw;
import defpackage.gif;
import defpackage.go;
import defpackage.hvp;
import defpackage.hyv;
import defpackage.hz0;
import defpackage.jj9;
import defpackage.k8r;
import defpackage.khl;
import defpackage.m00;
import defpackage.ox50;
import defpackage.p5w;
import defpackage.p63;
import defpackage.q0b;
import defpackage.q63;
import defpackage.qgn;
import defpackage.qoi;
import defpackage.r63;
import defpackage.rr4;
import defpackage.sjk;
import defpackage.tew;
import defpackage.tvu;
import defpackage.tyd;
import defpackage.u8;
import defpackage.vf3;
import defpackage.vnh;
import defpackage.wyv;
import defpackage.y;
import defpackage.y92;
import defpackage.yd5;
import defpackage.ys0;
import defpackage.z0;
import defpackage.zn2;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/sharing/BaseShareFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "r63", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class BaseShareFragment extends BaseFragment {
    public static final /* synthetic */ dgh[] r = {new khl(BaseShareFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentSharingCollectionBinding;", 0)};
    public k8r f;
    public p5w g;
    public ConnectivityManager h;
    public hz0 i;
    public boolean k;
    public vnh n;
    public int q;
    public final hvp j = new hvp("BaseShareFragment", "Initialization");
    public final String l = rr4.f();
    public final ArrayList m = new ArrayList();
    public final zn2 o = e78.h(this);
    public final al5 p = new al5();

    public final tew a0(gfw gfwVar, r63 r63Var) {
        r63Var.getClass();
        y.e("BaseShareFragment", "New share requirement: " + r63Var);
        this.m.add(r63Var);
        p0();
        return new tew(new tew(gfwVar, new m00(new q63(this, r63Var, (byte) 0), (byte) 6), (byte) 3), new m00(new q63(this, r63Var, (byte) 1), (byte) 7), (byte) 1);
    }

    public final void c0() {
        if (this.k) {
            return;
        }
        this.k = true;
        U(null, getString(R.string.share_failure_text), new ox50(this, (byte) 8));
        e0().b(new hyv(g0()));
    }

    public final void d0(r63 r63Var) {
        r63Var.getClass();
        y.c("BaseShareFragment", "failShareRequirement", true);
        hvp hvpVar = this.j;
        hvpVar.getClass();
        hvpVar.e("Failed share requirement: " + r63Var);
        this.m.remove(r63Var);
        l0();
        if (r63Var.getHardFailure()) {
            j0(r63Var);
        }
        getActivity().invalidateOptionsMenu();
    }

    public final hz0 e0() {
        hz0 hz0Var = this.i;
        if (hz0Var != null) {
            return hz0Var;
        }
        Intrinsics.l("analyticsLogger");
        throw null;
    }

    /* JADX INFO: renamed from: f0 */
    public abstract long getX();

    public abstract ys0 g0();

    public final tyd h0() {
        return (tyd) this.o.getValue(this, r[0]);
    }

    public abstract bfw i0();

    public final void j0(r63 r63Var) {
        r63Var.getClass();
        hvp hvpVar = this.j;
        hvpVar.getClass();
        hvpVar.e("Error for share requirement: " + r63Var);
        m0(r63Var.getAnalyticsName());
        y.b("BaseShareFragment", "handleFailedShareRequirement: " + r63Var, new RuntimeException("failed share requirements"));
        c0();
    }

    public final boolean k0() {
        return this.m.size() > 0;
    }

    public final void l0() {
        int i = this.q;
        if (i > 0) {
            i--;
            this.q = i;
        }
        y.e("BaseShareFragment", "hideProgressIndicator: " + i);
        if (this.q > 0) {
            h0().f.setVisibility(0);
        } else {
            this.q = 0;
            h0().f.setVisibility(8);
        }
    }

    public final void m0(String str) {
        hvp hvpVar = this.j;
        hvpVar.b("");
        e0().b(new c2w(hvpVar.a.b() / 1000, str, g0()));
    }

    public final void n0(r63 r63Var) {
        hvp hvpVar = this.j;
        hvpVar.getClass();
        hvpVar.e("Satisfied share requirement: " + r63Var);
        this.m.remove(r63Var);
        l0();
        if (k0()) {
            return;
        }
        b0(false);
        if (!k0()) {
            y.e("BaseShareFragment", "All share requirements satisfied");
            vnh vnhVar = this.n;
            if (vnhVar != null) {
                jj9.dispose(vnhVar);
            }
            m0("shareable");
            e0().b(new wyv(null, null, null, null, String.valueOf(getX()), null, null, null, null, null, null, null, null, null, g0(), 196575));
            if (getContext() != null) {
                e0().b(new wyv(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143));
                e0().a(sjk.d(new Pair("source", g0().getAnalyticsValue())));
            }
        }
        getActivity().invalidateOptionsMenu();
    }

    public abstract void o0();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        setHasOptionsMenu(true);
        tyd tydVarB = tyd.b(layoutInflater, viewGroup);
        dgh dghVar = r[0];
        zn2 zn2Var = this.o;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = tydVarB;
        h0().h.setLayoutManager(new GridLayoutManager(getContext(), 3));
        bfw bfwVarI0 = i0();
        q0b q0bVar = tvu.a;
        gfw gfwVarL = bfwVarI0.l(q0bVar);
        gif gifVar = tvu.e;
        yd5 yd5VarH0 = cn1.h0(a0(gfwVarL.g(gifVar), r63.Overlay), new y92((byte) 10), new z0(this));
        al5 al5Var = this.p;
        al5Var.getClass();
        al5Var.a(yd5VarH0);
        hvp hvpVar = this.j;
        hvpVar.getClass();
        hvpVar.e("View created");
        vnh vnhVarK0 = cn1.k0(qgn.G(1L, TimeUnit.MINUTES).E(q0bVar).w(gifVar), null, new u8(this, (byte) 28), null, 5);
        this.n = vnhVarK0;
        W().a(vnhVarK0);
        h0().i.setOnClickListener(new go(this, (byte) 3));
        return h0().a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.p.dispose();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ConnectivityManager connectivityManager = this.h;
        if (connectivityManager == null) {
            Intrinsics.l("connectivityManager");
            throw null;
        }
        vnh vnhVarK0 = cn1.k0(new vf3(new qoi(connectivityManager, getResources(), (byte) 14), (byte) 2).E(tvu.b).w(tvu.e), new y92((byte) 11), null, new p63(this, (byte) 0), 2);
        al5 al5Var = this.p;
        al5Var.getClass();
        al5Var.a(vnhVarK0);
    }

    public final void p0() {
        int i = this.q + 1;
        this.q = i;
        y.e("BaseShareFragment", "showProgressIndicator: " + i);
        h0().f.setVisibility(0);
    }

    public void b0(boolean z) {
    }
}
