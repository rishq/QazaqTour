package com.qazaqtour.qazaqtour.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import defpackage.cev;
import defpackage.dd9;
import defpackage.dgh;
import defpackage.e78;
import defpackage.eev;
import defpackage.ik9;
import defpackage.khl;
import defpackage.w52;
import defpackage.x3h;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/dialog/ItemSelectionDialog;", "Lcom/qazaqtour/qazaqtour/ui/dialog/BaseDialogFragment;", "Lcev;", "<init>", "()V", "x3h", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ItemSelectionDialog extends BaseDialogFragment implements cev {
    public x3h[] u;
    public eev w;
    public static final /* synthetic */ dgh[] y = {new khl(ItemSelectionDialog.class, "binding", "getBinding()Lcom/qazaqtour/databinding/DialogFragmentItemSelectorBinding;", 0)};
    public static final String z = "DATA_ITEMS";
    public static final String A = "SELECTED_INDEX";
    public int v = -1;
    public final zn2 x = e78.h(this);

    public final dd9 c0() {
        return (dd9) this.x.getValue(this, y[0]);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Object serializable = arguments != null ? arguments.getSerializable(z) : null;
        serializable.getClass();
        this.u = (x3h[]) serializable;
        Bundle arguments2 = getArguments();
        this.v = arguments2 != null ? arguments2.getInt(A) : -1;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        dd9 dd9VarB = dd9.b(layoutInflater, viewGroup);
        dgh dghVar = y[0];
        zn2 zn2Var = this.x;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = dd9VarB;
        Context context = getContext();
        if (context == null) {
            return c0().a();
        }
        c0().b.setLayoutManager(new LinearLayoutManager(context));
        x3h[] x3hVarArr = this.u;
        if (x3hVarArr == null) {
            Intrinsics.l("items");
            throw null;
        }
        this.w = new eev(layoutInflater, w52.X(x3hVarArr), this);
        RecyclerView recyclerView = c0().b;
        eev eevVar = this.w;
        if (eevVar == null) {
            Intrinsics.l("adapter");
            throw null;
        }
        recyclerView.setAdapter(eevVar);
        ik9 ik9Var = new ik9(context);
        Drawable drawable = requireContext().getDrawable(R.drawable.recycler_item_separator_full_width);
        drawable.getClass();
        ik9Var.e(drawable);
        c0().b.i(ik9Var);
        int i = this.v;
        if (i != -1) {
            eev eevVar2 = this.w;
            if (eevVar2 == null) {
                Intrinsics.l("adapter");
                throw null;
            }
            eevVar2.n(i);
            c0().b.m0(this.v);
        }
        return c0().a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Dialog dialog = this.m;
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        Dialog dialog2 = this.m;
        dialog2.getClass();
        Window window2 = dialog2.getWindow();
        window2.getClass();
        window2.setAttributes(attributes);
    }

    @Override // defpackage.cev
    public final void w(x3h x3hVar) {
        V(false, false);
    }
}
