package com.qazaqtour.qazaqtour.ui.navigator.listselection;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import defpackage.dni;
import defpackage.el20;
import defpackage.ene;
import defpackage.eni;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gzh;
import defpackage.h2f;
import defpackage.hm2;
import defpackage.isg;
import defpackage.l3j;
import defpackage.ln1;
import defpackage.lxm;
import defpackage.mgl;
import defpackage.mk1;
import defpackage.myh;
import defpackage.n35;
import defpackage.nwh;
import defpackage.oo3;
import defpackage.ot6;
import defpackage.rog;
import defpackage.tos;
import defpackage.tvu;
import defpackage.udq;
import defpackage.ut3;
import defpackage.vdq;
import defpackage.xb;
import defpackage.xvh;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/navigator/listselection/ListSelectionFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ListSelectionFragment extends Fragment {
    public el20 b;
    public hm2 c;
    public ene d;
    public udq e;
    public final g7 f;

    public ListSelectionFragment() {
        rog rogVar = new rog(this, (byte) 16);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 0), (byte) 1));
        this.f = new g7(tos.a.b(eni.class), new ot6(xvhVarA, (byte) 22), rogVar, new ot6(xvhVarA, (byte) 23));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        eni eniVar = (eni) this.f.getValue();
        eniVar.l.a(ln1.D0(oo3.S(h.b, new h2f(eniVar.c, null, (byte) 20)).m().E(eniVar.f).w(eniVar.g), "ListSelectionFragmentViewModel", null, null, new gzh(eniVar, (byte) 12), 6));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = udq.v;
        udq udqVar = (udq) z68.c(layoutInflater, R.layout.plain_groupie_list_page, viewGroup, false);
        udqVar.getClass();
        this.e = udqVar;
        udqVar.t.s.setTitle(getResources().getString(R.string.navigator_my_lists));
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            udq udqVar2 = this.e;
            if (udqVar2 == null) {
                Intrinsics.l("binding");
                throw null;
            }
            mk1Var.setSupportActionBar(udqVar2.t.s);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.q(true);
            }
        }
        udq udqVar3 = this.e;
        if (udqVar3 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        udqVar3.s(this);
        mgl mglVar = ((eni) this.f.getValue()).i;
        eni eniVar = (eni) this.f.getValue();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        hm2 hm2Var = this.c;
        if (hm2Var == null) {
            Intrinsics.l("authenticationManager");
            throw null;
        }
        long jP = hm2Var.k.p();
        ene eneVar = this.d;
        if (eneVar == null) {
            Intrinsics.l("getCurrentNetworkConstraintTierUseCase");
            throw null;
        }
        lxm lxmVarA = eneVar.a();
        eniVar.getClass();
        contextRequireContext.getClass();
        lxmVarA.getClass();
        n35 n35Var = new n35();
        n35Var.b = contextRequireContext;
        n35Var.d = this;
        n35Var.c = jP;
        n35Var.e = lxmVarA;
        n35Var.f = l3j.J(mglVar, new nwh((Object) n35Var, (Object) eniVar, (byte) 10));
        udq udqVar4 = this.e;
        if (udqVar4 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        vdq vdqVar = (vdq) udqVar4;
        vdqVar.u = n35Var;
        synchronized (vdqVar) {
            vdqVar.w |= 4;
        }
        vdqVar.m(3);
        vdqVar.p();
        udq udqVar5 = this.e;
        if (udqVar5 != null) {
            return udqVar5.d;
        }
        Intrinsics.l("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ut3.m0(ln1.D0(((eni) this.f.getValue()).k.w(tvu.e), "ListSelectionFragment", null, null, new gzh(this, (byte) 11), 6), this);
    }
}
