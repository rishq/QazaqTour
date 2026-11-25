package com.alltrails.alltrails.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.invalid.localponent.ProgressDialogFragment;
import defpackage.aid;
import defpackage.al5;
import defpackage.cn1;
import defpackage.ejf;
import defpackage.fp1;
import defpackage.fpr;
import defpackage.hu5;
import defpackage.isg;
import defpackage.m00;
import defpackage.m7a;
import defpackage.mq1;
import defpackage.p61;
import defpackage.qi9;
import defpackage.sl5;
import defpackage.tvu;
import defpackage.uwm;
import defpackage.xb;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFragment extends Fragment implements ejf {
    public qi9 b;
    public al5 c;
    public boolean d = false;
    public fpr e = null;

    public final void T() {
        y childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        Fragment fragmentF = childFragmentManager.F("ProgressDialogFragment");
        ProgressDialogFragment progressDialogFragment = fragmentF instanceof ProgressDialogFragment ? (ProgressDialogFragment) fragmentF : null;
        if (progressDialogFragment != null) {
            progressDialogFragment.U();
        }
    }

    public final void U(String str, String str2, hu5 hu5Var) {
        ConfirmationDialogFragment confirmationDialogFragmentE = uwm.E(Level.TRACE_INT);
        confirmationDialogFragmentE.g0(str);
        confirmationDialogFragmentE.c0(str2);
        confirmationDialogFragmentE.f0(getString(R.string.button_ok));
        if (hu5Var != null) {
            confirmationDialogFragmentE.u = hu5Var;
        }
        q activity = getActivity();
        if (activity == null || !(activity instanceof z13)) {
            return;
        }
        z13 z13Var = (z13) activity;
        if (z13Var.g) {
            try {
                if (z13Var.isFinishing()) {
                    return;
                }
                try {
                    confirmationDialogFragmentE.b0(getFragmentManager(), "ConfirmationDialogFragment");
                } catch (IllegalStateException e) {
                    defpackage.y.i("BaseFragment", "Unable to display error", e);
                }
            } catch (Exception e2) {
                defpackage.y.b("BaseFragment", "Unable to accept", e2);
            }
        }
    }

    public final xb V() {
        q activity = getActivity();
        if (activity instanceof z13) {
            return ((z13) activity).getSupportActionBar();
        }
        return null;
    }

    public final al5 W() {
        al5 al5Var = this.c;
        if (al5Var != null) {
            return al5Var;
        }
        al5 al5Var2 = new al5();
        this.c = al5Var2;
        return al5Var2;
    }

    public final fpr X() {
        if (this.e == null) {
            fpr fprVar = new fpr();
            this.e = fprVar;
            fprVar.j(tvu.e).n(new m00(this, (byte) 1), cn1.g, cn1.e, aid.INSTANCE);
        }
        return this.e;
    }

    public final Toolbar Y() {
        q activity = getActivity();
        if (activity instanceof z13) {
            return ((z13) activity).f;
        }
        return null;
    }

    public abstract boolean Z();

    @Override // defpackage.ejf
    public p61 androidInjector() {
        return this.b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        if (!Z()) {
            isg.J(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        al5 al5Var = this.c;
        if (al5Var != null) {
            al5Var.dispose();
            this.c = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getArguments() == null || !getArguments().getBoolean("SHOW_OVERFLOW_MENU", false) || this.d) {
            return;
        }
        Y().u();
        this.d = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        sl5 sl5VarA = fp1.a();
        sl5VarA.c(mq1.TimeToInitialDisplay);
        sl5VarA.d(m7a.a);
    }
}
