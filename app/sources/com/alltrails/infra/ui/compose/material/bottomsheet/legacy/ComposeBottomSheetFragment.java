package com.alltrails.infra.ui.compose.material.bottomsheet.legacy;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.c6j;
import defpackage.dgh;
import defpackage.e78;
import defpackage.el20;
import defpackage.gh5;
import defpackage.isg;
import defpackage.j530;
import defpackage.khl;
import defpackage.l530;
import defpackage.m530;
import defpackage.o41;
import defpackage.qpy;
import defpackage.rk5;
import defpackage.v39;
import defpackage.vlf;
import defpackage.wi5;
import defpackage.xi5;
import defpackage.zn2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/infra/ui/compose/material/bottomsheet/legacy/ComposeBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "infra-ui-compose-material"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public abstract class ComposeBottomSheetFragment extends BottomSheetDialogFragment {
    public static final /* synthetic */ dgh[] t = {new khl(ComposeBottomSheetFragment.class, "binding", "getBinding()Lcom/alltrails/infra/ui/compose/material/databinding/ComposeBottomSheetFragmentBinding;", 0)};
    public el20 r;
    public final zn2 s = e78.h(this);

    public abstract void Content(rk5 rk5Var, int i);

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        xi5 xi5VarB = xi5.b(layoutInflater, viewGroup);
        dgh[] dghVarArr = t;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.s;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = xi5VarB;
        ComposeView composeView = ((xi5) zn2Var.getValue(this, dghVarArr[0])).b;
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, -1482924610, new wi5(this, (byte) 0)));
        LinearLayoutCompat linearLayoutCompatA = ((xi5) zn2Var.getValue(this, dghVarArr[0])).a();
        linearLayoutCompatA.getClass();
        return linearLayoutCompatA;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        qpy l530Var;
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = this.m;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        c6j c6jVar = new c6j(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        Context context = window.getContext();
        context.getClass();
        l530Var.f(!o41.K(context));
    }
}
