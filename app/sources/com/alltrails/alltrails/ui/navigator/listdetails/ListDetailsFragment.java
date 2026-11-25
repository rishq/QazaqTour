package com.alltrails.alltrails.ui.navigator.listdetails;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import defpackage.a4y;
import defpackage.bwm;
import defpackage.ca6;
import defpackage.dgh;
import defpackage.e78;
import defpackage.egd;
import defpackage.el20;
import defpackage.ene;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gd8;
import defpackage.isg;
import defpackage.ixd;
import defpackage.jxd;
import defpackage.khl;
import defpackage.ln1;
import defpackage.lxm;
import defpackage.m7i;
import defpackage.mk1;
import defpackage.mqe;
import defpackage.myh;
import defpackage.njn;
import defpackage.ot6;
import defpackage.pw5;
import defpackage.qfi;
import defpackage.qgn;
import defpackage.qin;
import defpackage.tos;
import defpackage.tvu;
import defpackage.un8;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vfi;
import defpackage.w7f;
import defpackage.wfi;
import defpackage.xb;
import defpackage.xe6;
import defpackage.xvh;
import defpackage.xyb;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/navigator/listdetails/ListDetailsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "pw5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ListDetailsFragment extends BaseFragment {
    public el20 f;
    public a4y g;
    public xyb h;
    public xe6 i;
    public ene j;
    public final v2y k;
    public final v2y m;
    public final g7 o;
    public static final /* synthetic */ dgh[] q = {new khl(ListDetailsFragment.class, "groupAdapter", "getGroupAdapter()Lcom/alltrails/infra/legacy/groupie/GroupAdapter;", 0), new khl(ListDetailsFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FragmentNavigatorListDetailsBinding;", 0)};
    public static final pw5 p = new pw5();
    public final zn2 l = e78.h(this);
    public final zn2 n = e78.h(this);

    public ListDetailsFragment() {
        final byte b = 0;
        this.k = myh.b(new Function0(this) { // from class: pfi
            public final /* synthetic */ ListDetailsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b2 = b;
                ListDetailsFragment listDetailsFragment = this.c;
                switch (b2) {
                    case 0:
                        pw5 pw5Var = ListDetailsFragment.p;
                        a4y a4yVar = listDetailsFragment.g;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return xc5.b(new vf3(v93Var, (byte) 5));
                    case 1:
                        pw5 pw5Var2 = ListDetailsFragment.p;
                        Bundle arguments = listDetailsFragment.getArguments();
                        return (arguments == null || (string = arguments.getString("arg:title")) == null) ? "" : string;
                    default:
                        el20 el20Var = listDetailsFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b2 = 1;
        this.m = myh.b(new Function0(this) { // from class: pfi
            public final /* synthetic */ ListDetailsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b3 = b2;
                ListDetailsFragment listDetailsFragment = this.c;
                switch (b3) {
                    case 0:
                        pw5 pw5Var = ListDetailsFragment.p;
                        a4y a4yVar = listDetailsFragment.g;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return xc5.b(new vf3(v93Var, (byte) 5));
                    case 1:
                        pw5 pw5Var2 = ListDetailsFragment.p;
                        Bundle arguments = listDetailsFragment.getArguments();
                        return (arguments == null || (string = arguments.getString("arg:title")) == null) ? "" : string;
                    default:
                        el20 el20Var = listDetailsFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b3 = 2;
        Function0 function0 = new Function0(this) { // from class: pfi
            public final /* synthetic */ ListDetailsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b4 = b3;
                ListDetailsFragment listDetailsFragment = this.c;
                switch (b4) {
                    case 0:
                        pw5 pw5Var = ListDetailsFragment.p;
                        a4y a4yVar = listDetailsFragment.g;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return xc5.b(new vf3(v93Var, (byte) 5));
                    case 1:
                        pw5 pw5Var2 = ListDetailsFragment.p;
                        Bundle arguments = listDetailsFragment.getArguments();
                        return (arguments == null || (string = arguments.getString("arg:title")) == null) ? "" : string;
                    default:
                        el20 el20Var = listDetailsFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new ca6(this, (byte) 28), (byte) 29));
        this.o = new g7(tos.a.b(wfi.class), new ot6(xvhVarA, (byte) 20), function0, new ot6(xvhVarA, (byte) 21));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final jxd a0() {
        return (jxd) this.n.getValue(this, q[1]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        m7i lifecycle = getLifecycle();
        a4y a4yVar = this.g;
        if (a4yVar == null) {
            Intrinsics.l("systemListMonitor");
            throw null;
        }
        lifecycle.a(a4yVar);
        m7i lifecycle2 = getLifecycle();
        xyb xybVar = this.h;
        if (xybVar == null) {
            Intrinsics.l("exploreTileDownloadResourceManager");
            throw null;
        }
        lifecycle2.a(xybVar);
        wfi wfiVar = (wfi) this.o.getValue();
        qgn qgnVar = (qgn) this.k.getValue();
        xyb xybVar2 = this.h;
        if (xybVar2 == null) {
            Intrinsics.l("exploreTileDownloadResourceManager");
            throw null;
        }
        qin qinVarA = xybVar2.a().a();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        qgnVar.getClass();
        lxm lxmVarA = wfiVar.n.a();
        wfiVar.o.a(ln1.D0(new qin(qgn.j(new njn[]{wfiVar.c.a(), qgnVar, qinVarA}, new un8((Object) new bwm((byte) 28), (byte) 16), egd.b).E(wfiVar.j).w(wfiVar.k), new mqe(new gd8((Object) contextRequireContext, (Object) wfiVar, (Object) lxmVarA, (byte) 27), (byte) 28), (byte) 0), "ListDetailsFragmentViewModel", null, null, new vfi(wfiVar, (byte) 4), 6));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = jxd.u;
        jxd jxdVar = (jxd) z68.c(layoutInflater, R.layout.fragment_navigator_list_details, viewGroup, false);
        jxdVar.getClass();
        dgh[] dghVarArr = q;
        dgh dghVar = dghVarArr[1];
        zn2 zn2Var = this.n;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = jxdVar;
        a0().t.s.setTitle((String) this.m.getValue());
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar(a0().t.s);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.q(true);
            }
        }
        w7f w7fVar = new w7f();
        dgh dghVar2 = dghVarArr[0];
        zn2 zn2Var2 = this.l;
        zn2Var2.getClass();
        dghVar2.getClass();
        zn2Var2.d = w7fVar;
        a0().s.setAdapter((w7f) zn2Var2.getValue(this, dghVarArr[0]));
        return a0().d;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ut3.m0(ln1.D0(((wfi) this.o.getValue()).s.w(tvu.e), "ListDetailsFragment", null, null, new qfi(this, (byte) 0), 6), this);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        byte b = 1;
        ((wfi) this.o.getValue()).q.e(this, new ixd(new qfi(this, b), b));
    }
}
