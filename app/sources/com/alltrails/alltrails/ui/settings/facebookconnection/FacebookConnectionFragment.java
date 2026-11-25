package com.alltrails.alltrails.ui.settings.facebookconnection;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.b8c;
import defpackage.c8c;
import defpackage.ca6;
import defpackage.d8c;
import defpackage.dgh;
import defpackage.e78;
import defpackage.e8c;
import defpackage.el20;
import defpackage.ewd;
import defpackage.f2i;
import defpackage.f8c;
import defpackage.g1s;
import defpackage.g7;
import defpackage.g8c;
import defpackage.hu5;
import defpackage.jz4;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.m7c;
import defpackage.myh;
import defpackage.n7c;
import defpackage.n8c;
import defpackage.oo3;
import defpackage.ot6;
import defpackage.r8c;
import defpackage.s36;
import defpackage.s7c;
import defpackage.s7j;
import defpackage.s8c;
import defpackage.sh5;
import defpackage.t7f;
import defpackage.tos;
import defpackage.un8;
import defpackage.us5;
import defpackage.v7c;
import defpackage.vbh;
import defpackage.w7c;
import defpackage.w7f;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.z68;
import defpackage.z8c;
import defpackage.zn2;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/settings/facebookconnection/FacebookConnectionFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "us5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FacebookConnectionFragment extends BaseFragment {
    public v7c f;
    public el20 g;
    public final g7 h;
    public final zn2 i;
    public final zn2 j;
    public static final /* synthetic */ dgh[] l = {new khl(FacebookConnectionFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FragmentFacebookConnectionBinding;", 0), new khl(FacebookConnectionFragment.class, "adapter", "getAdapter()Lcom/alltrails/infra/legacy/groupie/GroupAdapter;", 0)};
    public static final us5 k = new us5(9, false);

    public FacebookConnectionFragment() {
        s7c s7cVar = new s7c(this, (byte) 0);
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new ca6(this, (byte) 12), HttpConstants.CR));
        this.h = new g7(tos.a.b(n8c.class), new ot6(xvhVarA, (byte) 6), s7cVar, new ot6(xvhVarA, (byte) 7));
        this.i = e78.h(this);
        this.j = e78.h(this);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final n8c a0() {
        return (n8c) this.h.getValue();
    }

    public final void b0(int i, hu5 hu5Var) {
        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
        sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 4, confirmationDialogFragment);
        confirmationDialogFragment.g0(getString(i));
        confirmationDialogFragment.f0(getString(R.string.facebook_unlink_confirmation_confirm_button));
        String string = getString(R.string.facebook_unlink_confirmation_cancel_button);
        string.getClass();
        confirmationDialogFragment.d0(string);
        confirmationDialogFragment.u = hu5Var;
        confirmationDialogFragment.b0(getChildFragmentManager(), "ConfirmationDialogFragment");
    }

    public final void c0(List list) {
        t7f z8cVar;
        w7f w7fVar = (w7f) this.j.getValue(this, l[1]);
        List<g8c> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (g8c g8cVar : list2) {
            v7c v7cVar = this.f;
            if (v7cVar == null) {
                Intrinsics.l("facebookConnectionItemFactory");
                throw null;
            }
            w7c w7cVar = v7cVar.a;
            g8cVar.getClass();
            if (g8cVar instanceof b8c) {
                z8cVar = new m7c(g8cVar, w7cVar);
            } else if (g8cVar instanceof c8c) {
                z8cVar = new n7c(g8cVar, w7cVar);
            } else if (g8cVar instanceof d8c) {
                z8cVar = new r8c((d8c) g8cVar, w7cVar);
            } else if (g8cVar instanceof e8c) {
                z8cVar = new s8c(g8cVar, w7cVar);
            } else {
                if (!(g8cVar instanceof f8c)) {
                    k530.a();
                    return;
                }
                z8cVar = new z8c(g8cVar, w7cVar);
            }
            arrayList.add(z8cVar);
        }
        w7fVar.k(arrayList, true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = ewd.u;
        ewd ewdVar = (ewd) z68.c(layoutInflater, R.layout.fragment_facebook_connection, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(ewdVar, viewLifecycleOwner);
        dgh[] dghVarArr = l;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.i;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = ewdVar;
        View view = ((ewd) zn2Var.getValue(this, dghVarArr[0])).d;
        view.getClass();
        return view;
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Toolbar toolbarY = Y();
        if (toolbarY != null) {
            toolbarY.setTitle(getString(R.string.facebook_connection_title));
        }
        w7f w7fVar = new w7f();
        dgh[] dghVarArr = l;
        dgh dghVar = dghVarArr[1];
        zn2 zn2Var = this.j;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = w7fVar;
        ((ewd) this.i.getValue(this, dghVarArr[0])).s.setAdapter((w7f) zn2Var.getValue(this, dghVarArr[1]));
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        g1s g1sVarS = oo3.s(a0().r);
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8Var, k7iVar, (ycd) g1sVarS, continuation, (Object) this, (byte) 18), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8Var, k7iVar, (ycd) a0().t, continuation, (Object) this, (byte) 19), 3);
    }
}
