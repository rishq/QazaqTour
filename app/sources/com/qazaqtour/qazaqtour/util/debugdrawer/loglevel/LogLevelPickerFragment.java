package com.qazaqtour.qazaqtour.util.debugdrawer.loglevel;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.dgh;
import defpackage.dni;
import defpackage.e6x;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.ga6;
import defpackage.isg;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.lwd;
import defpackage.mwd;
import defpackage.myh;
import defpackage.ot6;
import defpackage.rog;
import defpackage.skd;
import defpackage.tos;
import defpackage.u;
import defpackage.unf;
import defpackage.vbh;
import defpackage.xdj;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/util/debugdrawer/loglevel/LogLevelPickerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "ga6", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LogLevelPickerFragment extends BottomSheetDialogFragment {
    public el20 r;
    public final g7 s;
    public final zn2 t;
    public static final /* synthetic */ dgh[] v = {new khl(LogLevelPickerFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentLogLevelPickerBinding;", 0)};
    public static final ga6 u = new ga6();

    public LogLevelPickerFragment() {
        rog rogVar = new rog(this, (byte) 27);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 5), (byte) 6));
        this.s = new g7(tos.a.b(xdj.class), new ot6(xvhVarA, (byte) 28), rogVar, new ot6(xvhVarA, (byte) 29));
        this.t = e78.h(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = lwd.x;
        lwd lwdVar = (lwd) z68.c(layoutInflater, R.layout.fragment_log_level_picker, viewGroup, false);
        lwdVar.s(getViewLifecycleOwner());
        e6x e6xVar = ((xdj) this.s.getValue()).f;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        skd skdVar = new skd(e6xVar, viewLifecycleOwner, (xdj) this.s.getValue(), vbh.B(getLifecycle()));
        mwd mwdVar = (mwd) lwdVar;
        mwdVar.w = skdVar;
        synchronized (mwdVar) {
            mwdVar.C |= 8;
        }
        mwdVar.m(21);
        mwdVar.p();
        zn2 zn2Var = this.t;
        dgh[] dghVarArr = v;
        dgh dghVar = dghVarArr[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = lwdVar;
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new unf(u.c(viewLifecycleOwner2, viewLifecycleOwner2), k7i.STARTED, (ycd) ((xdj) this.s.getValue()).g, (Continuation) null, (Object) this, (byte) 5), 3);
        View view = ((lwd) this.t.getValue(this, dghVarArr[0])).d;
        view.getClass();
        return view;
    }
}
