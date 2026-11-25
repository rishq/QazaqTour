package com.alltrails.denali.compose.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import com.alltrails.alltrails.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.ai3;
import defpackage.c6j;
import defpackage.cj5;
import defpackage.gh5;
import defpackage.j530;
import defpackage.k530;
import defpackage.l530;
import defpackage.m530;
import defpackage.mx8;
import defpackage.o41;
import defpackage.py8;
import defpackage.qpy;
import defpackage.rk5;
import defpackage.zfx;
import defpackage.zi5;
import defpackage.zxu;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/denali/compose/dialog/ComposeHostBottomSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "xi50", "denali_main_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class ComposeHostBottomSheetDialogFragment extends BottomSheetDialogFragment {
    public final zxu r = zxu.SCRIM_DARK;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog X(Bundle bundle) {
        qpy l530Var;
        ai3 ai3Var = new ai3(requireContext(), this.g);
        BottomSheetBehavior bottomSheetBehaviorG = ai3Var.g();
        bottomSheetBehaviorG.H = true;
        bottomSheetBehaviorG.F(3);
        Window window = ai3Var.getWindow();
        if (window != null) {
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            Context context = ai3Var.getContext();
            context.getClass();
            window.setNavigationBarColor(py8Var.b.a(context));
            c6j c6jVar = new c6j(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                l530Var = new m530(window, c6jVar);
            } else {
                l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
            }
            Context context2 = ai3Var.getContext();
            context2.getClass();
            l530Var.f(!o41.K(context2));
        }
        return ai3Var;
    }

    public abstract void c0(rk5 rk5Var, int i);

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        int i2 = cj5.a[this.r.ordinal()];
        if (i2 == 1) {
            i = R.style.Denali_BottomSheetDialogFragment;
        } else if (i2 == 2) {
            i = R.style.Denali_BottomSheetDialogFragment_ScrimLight;
        } else {
            if (i2 != 3) {
                k530.a();
                return;
            }
            i = R.style.Denali_BottomSheetDialogFragment_ScrimDark;
        }
        Z(1, i);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
        composeView.setContent(new gh5(true, -1357561060, new zi5((Object) this, (byte) 1)));
        return composeView;
    }
}
