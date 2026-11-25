package com.qazaqtour.qazaqtour.ui.user.profile.photo;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import defpackage.a2e;
import defpackage.aqu;
import defpackage.dgh;
import defpackage.e78;
import defpackage.eh4;
import defpackage.g7;
import defpackage.isg;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l2e;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.m2e;
import defpackage.n530;
import defpackage.nn1;
import defpackage.p45;
import defpackage.r2e;
import defpackage.roy;
import defpackage.s36;
import defpackage.skd;
import defpackage.spu;
import defpackage.sx5;
import defpackage.szr;
import defpackage.tj20;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.v23;
import defpackage.vbh;
import defpackage.xdr;
import defpackage.ycd;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/user/profile/photo/FullProfilePhotoFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "sx5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FullProfilePhotoFragment extends Fragment {
    public aqu b;
    public final g7 c = p45.z(this, tos.a.b(r2e.class), new m2e(this, (byte) 0), new m2e(this, (byte) 1));
    public final zn2 d = e78.h(this);
    public static final /* synthetic */ dgh[] f = {new khl(FullProfilePhotoFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FullProfilePhotoBinding;", 0)};
    public static final sx5 e = new sx5();

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        szr.f(requireActivity().getOnBackPressedDispatcher(), this, new l2e(this, (byte) 1), 2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = a2e.z;
        a2e a2eVar = (a2e) z68.c(layoutInflater, R.layout.full_profile_photo, viewGroup, false);
        a2eVar.s(getViewLifecycleOwner());
        a2eVar.v = new skd(((r2e) this.c.getValue()).d.d, nn1.H(this));
        synchronized (a2eVar) {
            a2eVar.y |= 16;
        }
        a2eVar.m(3);
        a2eVar.p();
        zn2 zn2Var = this.d;
        dgh[] dghVarArr = f;
        dgh dghVar = dghVarArr[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = a2eVar;
        View view = ((a2e) this.d.getValue(this, dghVarArr[0])).d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        q activity = getActivity();
        if (activity != null) {
            Window window = activity.getWindow();
            roy.n(window, false);
            window.setStatusBarColor(0);
        }
        q activity2 = getActivity();
        v23 v23Var = activity2 instanceof v23 ? (v23) activity2 : null;
        if (v23Var != null) {
            v23Var.U(false);
        }
        n530 n530VarG = tj20.g(((a2e) this.d.getValue(this, f[0])).d);
        if (n530VarG != null) {
            n530VarG.b(false);
        }
        r2e r2eVar = (r2e) this.c.getValue();
        spu spuVar = r2eVar.e;
        spuVar.getClass();
        Long l = (Long) spuVar.b.h("USER_REMOTE_ID");
        if (l != null) {
            r2eVar.g.b(new xdr(String.valueOf(l.longValue())));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        q activity = getActivity();
        if (activity != null) {
            Window window = activity.getWindow();
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(android.R.attr.statusBarColor, typedValue, true);
            window.setStatusBarColor(typedValue.data);
            BottomNavigationView bottomNavigationView = (BottomNavigationView) activity.findViewById(R.id.bottom_navigation_view);
            if (bottomNavigationView != null) {
                bottomNavigationView.setPadding(0, 0, 0, 0);
            }
        }
        q activity2 = getActivity();
        v23 v23Var = activity2 instanceof v23 ? (v23) activity2 : null;
        if (v23Var != null) {
            v23Var.U(true);
        }
        n530 n530VarG = tj20.g(((a2e) this.d.getValue(this, f[0])).d);
        if (n530VarG != null) {
            n530VarG.b(true);
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((r2e) this.c.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7i.STARTED, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 26), 3);
    }
}
