package com.alltrails.invalid.localmunity.connections.integrations.permission;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import defpackage.aqu;
import defpackage.c9c;
import defpackage.dgh;
import defpackage.e78;
import defpackage.eh4;
import defpackage.fw5;
import defpackage.g7;
import defpackage.gl;
import defpackage.gw5;
import defpackage.hk;
import defpackage.hw5;
import defpackage.isg;
import defpackage.iw5;
import defpackage.j16;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nn1;
import defpackage.p45;
import defpackage.rvd;
import defpackage.svd;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.v23;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.wj;
import defpackage.ycd;
import defpackage.yj;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/community/connections/integrations/permission/ConnectPermissionPromptFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "hw5", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConnectPermissionPromptFragment extends Fragment {
    public j16 b;
    public c9c c;
    public aqu d;
    public final g7 e;
    public final zn2 f = e78.h(this);
    public final yj g;
    public final v2y h;
    public static final /* synthetic */ dgh[] j = {new khl(ConnectPermissionPromptFragment.class, "binding", "getBinding$cmty_general()Lcom/alltrails/cmty/general/databinding/FragmentConnectPermissionsBinding;", 0)};
    public static final hw5 i = new hw5();

    public ConnectPermissionPromptFragment() {
        byte b = 0;
        this.e = p45.z(this, tos.a.b(a.class), new iw5(this, b), new iw5(this, (byte) 1));
        yj yjVarRegisterForActivityResult = registerForActivityResult(new wj((byte) 9), new hk(this, (byte) 2));
        yjVarRegisterForActivityResult.getClass();
        this.g = yjVarRegisterForActivityResult;
        this.h = myh.b(new gw5(this, b));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i2 = rvd.B;
        rvd rvdVar = (rvd) z68.c(layoutInflater, R.layout.fragment_connect_permissions, viewGroup, false);
        rvdVar.s(getViewLifecycleOwner());
        svd svdVar = (svd) rvdVar;
        svdVar.A = new fw5(rvdVar, nn1.H(this), ((a) this.e.getValue()).d.d, (a) this.e.getValue());
        synchronized (svdVar) {
            svdVar.E |= 64;
        }
        svdVar.m(21);
        svdVar.p();
        zn2 zn2Var = this.f;
        dgh[] dghVarArr = j;
        dgh dghVar = dghVarArr[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = rvdVar;
        q activity = getActivity();
        v23 v23Var = activity instanceof v23 ? (v23) activity : null;
        if (v23Var != null) {
            v23Var.U(false);
        }
        View view = ((rvd) this.f.getValue(this, dghVarArr[0])).d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((a) this.e.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8VarC, k7i.STARTED, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 21), 3);
    }
}
