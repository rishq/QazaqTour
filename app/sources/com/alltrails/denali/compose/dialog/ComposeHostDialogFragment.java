package com.alltrails.denali.compose.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.DialogFragment;
import com.alltrails.alltrails.R;
import defpackage.cd2;
import defpackage.gh5;
import defpackage.gj5;
import defpackage.hj5;
import defpackage.k530;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.szr;
import defpackage.ux;
import defpackage.wce;
import defpackage.zxu;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "denali_main_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class ComposeHostDialogFragment extends DialogFragment {
    public final zxu r = zxu.TRANSPARENT;

    public void c0(gh5 gh5Var, wce wceVar) {
        wceVar.F0(-665696872);
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = Boolean.valueOf(f0());
            wceVar.R0(objO0);
        }
        cd2.f(((Boolean) objO0).booleanValue(), null, 0.0f, szr.K(612929310, wceVar, new ux(gh5Var, (byte) 4)), wceVar, 3078);
        wceVar.C();
    }

    public abstract void d0(rk5 rk5Var, int i);

    /* JADX INFO: renamed from: e0, reason: from getter */
    public zxu getS() {
        return this.r;
    }

    public boolean f0() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        int i2 = hj5.a[getS().ordinal()];
        if (i2 == 1) {
            i = R.style.Denali_DialogFragment;
        } else if (i2 == 2) {
            i = R.style.Denali_DialogFragment_ScrimLight;
        } else {
            if (i2 != 3) {
                k530.a();
                return;
            }
            i = R.style.Denali_DialogFragment_ScrimDark;
        }
        Z(1, i);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
        composeView.setContent(new gh5(true, 2022592332, new gj5(this, (byte) 0)));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        if (!f0() || (dialog = this.m) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
    }
}
