package com.alltrails.alltrails.ui.trail.flyovers.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.FullscreenActivity;
import com.alltrails.alltrails.ui.flyover.FlyoverAnimationView;
import defpackage.akd;
import defpackage.aqu;
import defpackage.baw;
import defpackage.bfr;
import defpackage.bkd;
import defpackage.e1s;
import defpackage.g7;
import defpackage.go;
import defpackage.isg;
import defpackage.k530;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.nm00;
import defpackage.p45;
import defpackage.q2j;
import defpackage.s36;
import defpackage.si0;
import defpackage.skd;
import defpackage.szr;
import defpackage.tos;
import defpackage.u;
import defpackage.ujd;
import defpackage.ulz;
import defpackage.un8;
import defpackage.v30;
import defpackage.vbh;
import defpackage.y1x;
import defpackage.ycd;
import defpackage.yj;
import defpackage.z68;
import defpackage.zjd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/trail/flyovers/ui/FlyoverFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "", "<init>", "()V", "com/alltrails/alltrails/ui/trail/flyovers/ui/a", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FlyoverFragment extends BaseFragment {
    public aqu f;
    public baw g;
    public nm00 i;
    public ViewPropertyAnimator j;
    public final g7 h = p45.z(this, tos.a.b(b.class), new bkd(this, (byte) 0), new bkd(this, (byte) 1));
    public final yj k = q2j.U(this, new zjd(this, (byte) 0));

    public static void b0(FrameLayout frameLayout) {
        if (frameLayout == null || frameLayout.getAlpha() == 1.0f) {
            return;
        }
        frameLayout.setVisibility(0);
        frameLayout.animate().alpha(1.0f).setDuration(800L).setListener(null);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final void a0() {
        q activity = getActivity();
        if (activity != null) {
            if (activity instanceof FullscreenActivity) {
                activity.finish();
            } else {
                activity.onBackPressed();
            }
        }
    }

    public final b c0() {
        return (b) this.h.getValue();
    }

    public final void d0(boolean z) {
        Window window;
        Window window2;
        if (z) {
            q activity = getActivity();
            if (activity == null || (window2 = activity.getWindow()) == null) {
                return;
            }
            window2.addFlags(128);
            return;
        }
        q activity2 = getActivity();
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        window.clearFlags(128);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    public final void e0(ulz ulzVar) {
        double dDoubleValue;
        FlyoverAnimationView flyoverAnimationView;
        FlyoverAnimationView flyoverAnimationView2;
        ulzVar.getClass();
        int i = akd.a[ulzVar.ordinal()];
        boolean zBooleanValue = true;
        if (i != 1 && i != 2) {
            k530.a();
            return;
        }
        b bVarC0 = c0();
        nm00 nm00Var = this.i;
        if (nm00Var != null && (flyoverAnimationView2 = nm00Var.t) != null) {
            bfr bfrVar = flyoverAnimationView2.c;
            Boolean boolValueOf = bfrVar != null ? Boolean.valueOf(bfrVar.h) : null;
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
        }
        boolean z = zBooleanValue;
        nm00 nm00Var2 = this.i;
        if (nm00Var2 == null || (flyoverAnimationView = nm00Var2.t) == null) {
            dDoubleValue = 0.0d;
        } else {
            bfr bfrVar2 = flyoverAnimationView.c;
            Double dValueOf = bfrVar2 != null ? Double.valueOf(bfrVar2.i) : null;
            if (dValueOf != null) {
                dDoubleValue = dValueOf.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
        }
        si0 si0Var = si0.TrailDetails;
        v30 v30VarH6 = c0().H6();
        ujd ujdVar = new ujd(z, dDoubleValue, si0Var, Long.valueOf(v30VarH6 != null ? v30VarH6.a : -1L));
        skd skdVar = bVarC0.j;
        skdVar.getClass();
        skdVar.e(ujdVar);
        b bVarC1 = c0();
        y1x y1xVar = bVarC1.w;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        bVarC1.w = null;
        a0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        getLifecycle().a(c0());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = nm00.y;
        nm00 nm00Var = (nm00) z68.c(layoutInflater, R.layout.trails_flyover_fragment_main, viewGroup, false);
        nm00Var.s(getViewLifecycleOwner());
        this.i = nm00Var;
        View view = nm00Var.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        FlyoverAnimationView flyoverAnimationView;
        nm00 nm00Var = this.i;
        if (nm00Var != null && (flyoverAnimationView = nm00Var.t) != null) {
            flyoverAnimationView.f();
        }
        super.onDestroy();
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        d0(false);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ImageButton imageButton;
        FlyoverAnimationView flyoverAnimationView;
        view.getClass();
        super.onViewCreated(view, bundle);
        q activity = getActivity();
        if (activity != null) {
            szr.f(activity.getOnBackPressedDispatcher(), getViewLifecycleOwner(), new zjd(this, (byte) 1), 2);
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        e1s e1sVar = (e1s) c0().k.c;
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7iVar, (ycd) e1sVar, continuation, (Object) this, (byte) 23), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7iVar, (ycd) c0().s, continuation, (Object) this, (byte) 24), 3);
        nm00 nm00Var = this.i;
        if (nm00Var != null && (flyoverAnimationView = nm00Var.t) != null) {
            flyoverAnimationView.setCallbacks(c0());
        }
        nm00 nm00Var2 = this.i;
        if (nm00Var2 == null || (imageButton = nm00Var2.s) == null) {
            return;
        }
        imageButton.setOnClickListener(new go(this, (byte) 19));
    }
}
