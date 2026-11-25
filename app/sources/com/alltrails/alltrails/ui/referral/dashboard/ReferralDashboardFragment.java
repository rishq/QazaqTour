package com.alltrails.alltrails.ui.referral.dashboard;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.referral.dashboard.ReferralDashboardFragment;
import defpackage.a3k;
import defpackage.dcs;
import defpackage.dgh;
import defpackage.djq;
import defpackage.e78;
import defpackage.eh4;
import defpackage.ei;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.hz0;
import defpackage.ir5;
import defpackage.isg;
import defpackage.j740;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.myd;
import defpackage.myh;
import defpackage.nyd;
import defpackage.oo3;
import defpackage.sb60;
import defpackage.tos;
import defpackage.u;
import defpackage.uln;
import defpackage.ums;
import defpackage.un8;
import defpackage.uos;
import defpackage.vbh;
import defpackage.xb;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.yls;
import defpackage.z68;
import defpackage.zls;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/referral/dashboard/ReferralDashboardFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "ir5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ReferralDashboardFragment extends BaseFragment {
    public hz0 f;
    public el20 g;
    public final g7 h;
    public final g7 i;
    public final zn2 j;
    public static final /* synthetic */ dgh[] l = {new khl(ReferralDashboardFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FragmentReferralDashboardBinding;", 0)};
    public static final ir5 k = new ir5();

    public ReferralDashboardFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: xls
            public final /* synthetic */ ReferralDashboardFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ReferralDashboardFragment referralDashboardFragment = this.c;
                switch (b2) {
                    case 0:
                        ir5 ir5Var = ReferralDashboardFragment.k;
                        el20 el20Var = referralDashboardFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        ir5 ir5Var2 = ReferralDashboardFragment.k;
                        el20 el20Var2 = referralDashboardFragment.g;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new dcs((Object) new yls(this, (byte) 2), (byte) 3));
        uos uosVar = tos.a;
        this.h = new g7(uosVar.b(zls.class), new a3k(xvhVarA, (byte) 22), function0, new a3k(xvhVarA, (byte) 23));
        final byte b2 = 1;
        this.i = new g7(uosVar.b(ums.class), new yls(this, b), new Function0(this) { // from class: xls
            public final /* synthetic */ ReferralDashboardFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ReferralDashboardFragment referralDashboardFragment = this.c;
                switch (b3) {
                    case 0:
                        ir5 ir5Var = ReferralDashboardFragment.k;
                        el20 el20Var = referralDashboardFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        ir5 ir5Var2 = ReferralDashboardFragment.k;
                        el20 el20Var2 = referralDashboardFragment.g;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        }, new yls(this, b2));
        this.j = e78.h(this);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final myd a0() {
        return (myd) this.j.getValue(this, l[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = myd.z;
        myd mydVar = (myd) z68.c(layoutInflater, R.layout.fragment_referral_dashboard, viewGroup, false);
        mydVar.getClass();
        zn2 zn2Var = this.j;
        dgh dghVar = l[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = mydVar;
        myd mydVarA0 = a0();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        mydVarA0.s(viewLifecycleOwner);
        nyd nydVar = (nyd) a0();
        nydVar.y = new sb60(oo3.s(((zls) this.h.getValue()).c), (ums) this.i.getValue(), vbh.B(getLifecycle()));
        synchronized (nydVar) {
            nydVar.B |= 32;
        }
        nydVar.m(3);
        nydVar.p();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ((Toolbar) ((ei) a0().u.e).c).setBackgroundColor(j740.y(R.attr.denaliColorTransparent, contextRequireContext));
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar((Toolbar) ((ei) a0().u.e).c);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.z("");
            }
            xb supportActionBar2 = mk1Var.getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.t(R.drawable.ic_denali_arrow_sq_left);
            }
            xb supportActionBar3 = mk1Var.getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.q(true);
            }
        }
        setHasOptionsMenu(true);
        ((TextView) a0().u.d).setText(getString(R.string.refer_your_invites));
        a0().s.setRepeatCount(-1);
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        q activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        hz0 hz0Var = this.f;
        if (hz0Var != null) {
            hz0Var.b(new uln((byte) 17));
        } else {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((ums) this.i.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8VarC, k7i.STARTED, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 6), 3);
    }
}
