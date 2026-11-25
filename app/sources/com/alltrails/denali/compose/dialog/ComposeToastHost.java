package com.alltrails.denali.compose.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import defpackage.apy;
import defpackage.bx8;
import defpackage.c39;
import defpackage.c9g;
import defpackage.d39;
import defpackage.dfh;
import defpackage.e3o;
import defpackage.e9g;
import defpackage.gh5;
import defpackage.jg2;
import defpackage.k530;
import defpackage.mx8;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.wce;
import defpackage.x8g;
import defpackage.zfx;
import defpackage.zxu;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/denali/compose/dialog/ComposeToastHost;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "denali_main_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
public class ComposeToastHost extends ComposeHostDialogFragment {
    public final zxu s = zxu.TRANSPARENT;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        q activity = getActivity();
        if (activity == null) {
            k530.f("Unable to create a dialog for null activity.");
            return null;
        }
        Dialog dialog = new Dialog(activity);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setFlags(32, 32);
            window.clearFlags(2);
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            window.setGravity(80);
            window.setBackgroundDrawableResource(R.color.color_neutral_transparent);
        }
        return dialog;
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void c0(gh5 gh5Var, wce wceVar) {
        wceVar.F0(-1712492014);
        gh5Var.invoke(wceVar, 6);
        wceVar.w(false);
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public void d0(rk5 rk5Var, int i) {
        boolean z;
        bx8 bx8Var;
        e3o e3oVar = e3o.u;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-569221445);
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.getClass();
        String string = bundleRequireArguments.getString("toasthost.text");
        if (string == null) {
            k530.l("Toast text must not be null.");
            return;
        }
        apy apyVar = new apy(string);
        String string2 = bundleRequireArguments.getString("toasthost.actionText");
        apy apyVar2 = string2 != null ? new apy(string2) : null;
        Serializable serializable = bundleRequireArguments.getSerializable("toasthost.duration");
        c39 c39Var = serializable instanceof c39 ? (c39) serializable : null;
        if (c39Var == null) {
            c39Var = c39.SHORT;
        }
        boolean zJ = wceVar.j(this);
        Object objO0 = wceVar.o0();
        if (zJ || objO0 == qk5.a) {
            jg2 jg2Var = new jg2(0, this, ComposeToastHost.class, "dismissAllowingStateLoss", "dismissAllowingStateLoss()V", 0, (byte) 17);
            wceVar.R0(jg2Var);
            objO0 = jg2Var;
        }
        dfh dfhVar = (dfh) objO0;
        Serializable serializable2 = bundleRequireArguments.getSerializable("toasthost.style");
        if (serializable2 == null) {
            serializable2 = d39.INFO;
        }
        d39 d39Var = d39.INFO;
        c9g c9gVar = c9g.b;
        if (serializable2 == d39Var) {
            wceVar.F0(-1144585147);
            Serializable serializable3 = bundleRequireArguments.getSerializable("toasthost.infoIcon");
            x8g x8gVar = serializable3 instanceof x8g ? (x8g) serializable3 : null;
            Serializable serializable4 = bundleRequireArguments.getSerializable("toasthost.infoIconStyle");
            e9g e9gVar = serializable4 instanceof e9g ? (e9g) serializable4 : null;
            e3oVar.g(apyVar, (Function0) dfhVar, null, c39Var, x8gVar, e9gVar == null ? c9gVar : e9gVar, apyVar2, null, null, g0(), h0(), false, wceVar, 0, 0, 2436);
            wceVar.w(false);
            z = false;
        } else {
            c39 c39Var2 = c39Var;
            z = false;
            if (serializable2 == d39.ERROR) {
                wceVar.F0(-1144077584);
                if (bundleRequireArguments.getBoolean("toasthost.showIcon")) {
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    bx8Var = bx8.I;
                } else {
                    bx8Var = null;
                }
                Serializable serializable5 = bundleRequireArguments.getSerializable("toasthost.infoIconStyle");
                e9g e9gVar2 = serializable5 instanceof e9g ? (e9g) serializable5 : null;
                e3oVar.f(apyVar, (Function0) dfhVar, null, c39Var2, bx8Var, e9gVar2 == null ? c9gVar : e9gVar2, apyVar2, null, null, g0(), h0(), false, wceVar, 0, 0, 2436);
                z = false;
                wceVar.w(false);
            } else {
                wceVar.F0(-1143615033);
                wceVar.w(false);
            }
        }
        wceVar.w(z);
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final zxu getR() {
        return this.s;
    }

    public Function0 g0() {
        return null;
    }

    public Function0 h0() {
        return null;
    }
}
