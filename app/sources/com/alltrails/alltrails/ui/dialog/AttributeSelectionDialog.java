package com.alltrails.alltrails.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import defpackage.cd9;
import defpackage.cev;
import defpackage.dgh;
import defpackage.e78;
import defpackage.eev;
import defpackage.ggz;
import defpackage.isg;
import defpackage.jz4;
import defpackage.khl;
import defpackage.oa2;
import defpackage.pa2;
import defpackage.u8o;
import defpackage.v78;
import defpackage.x3h;
import defpackage.y9a;
import defpackage.zn2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/dialog/AttributeSelectionDialog;", "Lcom/alltrails/alltrails/ui/dialog/BaseDialogFragment;", "Lcev;", "<init>", "()V", "pa2", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AttributeSelectionDialog extends BaseDialogFragment implements cev {
    public static final /* synthetic */ dgh[] y = {new khl(AttributeSelectionDialog.class, "binding", "getBinding()Lcom/alltrails/databinding/DialogFragmentActivitySelectorBinding;", 0)};
    public eev u;
    public List v = y9a.b;
    public final zn2 w = e78.h(this);
    public pa2 x;

    @Override // androidx.fragment.app.DialogFragment
    public final int W() {
        return R.style.FullScreenDialog;
    }

    public final cd9 c0() {
        return (cd9) this.w.getValue(this, y[0]);
    }

    @Override // dagger.android.support.DaggerDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
        if (getParentFragment() == null) {
            getActivity();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        String string2;
        layoutInflater.getClass();
        cd9 cd9VarB = cd9.b(layoutInflater, viewGroup);
        final byte b = 0;
        dgh dghVar = y[0];
        zn2 zn2Var = this.w;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = cd9VarB;
        ConstraintLayout constraintLayoutA = c0().a();
        constraintLayoutA.getClass();
        Context context = getContext();
        if (context != null) {
            pa2 pa2Var = this.x;
            if (pa2Var == null) {
                Intrinsics.l("dataManager");
                throw null;
            }
            this.v = u8o.O(((v78) pa2Var).m());
            Bundle arguments = getArguments();
            String str = "";
            if (arguments != null && (string2 = arguments.getString("ATTRIBUTE_UID", "")) != null) {
                str = string2;
            }
            List list = this.v;
            ArrayList<ggz> arrayList = new ArrayList();
            for (Object obj : list) {
                ggz ggzVar = (ggz) obj;
                if (!ggzVar.isDefault() && !ggzVar.getUid().equals(ggz.DOGS_NO)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (ggz ggzVar2 : arrayList) {
                String name = ggzVar2.getName();
                name.getClass();
                arrayList2.add(new x3h(name, ggzVar2.getUid()));
            }
            Iterator it = arrayList2.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (String.valueOf(((x3h) it.next()).a()).equalsIgnoreCase(str)) {
                    break;
                }
                i++;
            }
            LayoutInflater layoutInflater2 = getLayoutInflater();
            layoutInflater2.getClass();
            eev eevVar = new eev(layoutInflater2, arrayList2, this);
            this.u = eevVar;
            eevVar.n(i);
            c0().b.setAdapter(this.u);
            c0().b.setLayoutManager(new LinearLayoutManager(context));
            Toolbar toolbar = c0().d.s;
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string = arguments2.getString("ATTRIBUTE_SELECTION_TITLE", getString(R.string.select_activity))) == null) {
                string = getString(R.string.select_activity);
                string.getClass();
            }
            toolbar.setTitle(string);
            toolbar.setNavigationIcon(context.getDrawable(R.drawable.abc_ic_ab_back_material));
            toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: na2
                public final /* synthetic */ AttributeSelectionDialog c;

                {
                    this.c = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    AttributeSelectionDialog attributeSelectionDialog = this.c;
                    switch (b2) {
                        case 0:
                            dgh[] dghVarArr = AttributeSelectionDialog.y;
                            attributeSelectionDialog.V(false, false);
                            break;
                        default:
                            dgh[] dghVarArr2 = AttributeSelectionDialog.y;
                            eev eevVar2 = attributeSelectionDialog.u;
                            ArrayList<Integer> arrayList3 = eevVar2 != null ? (ArrayList) eevVar2.b : null;
                            if (arrayList3 != null && !arrayList3.isEmpty()) {
                                for (Integer num : arrayList3) {
                                    if (num != null && num.intValue() == -1) {
                                    }
                                }
                                wg3.r("Collection contains no element matching the predicate.");
                            }
                            attributeSelectionDialog.V(false, false);
                            break;
                    }
                }
            });
            final byte b2 = 1;
            c0().c.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                public final /* synthetic */ AttributeSelectionDialog c;

                {
                    this.c = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    AttributeSelectionDialog attributeSelectionDialog = this.c;
                    switch (b3) {
                        case 0:
                            dgh[] dghVarArr = AttributeSelectionDialog.y;
                            attributeSelectionDialog.V(false, false);
                            break;
                        default:
                            dgh[] dghVarArr2 = AttributeSelectionDialog.y;
                            eev eevVar2 = attributeSelectionDialog.u;
                            ArrayList<Integer> arrayList3 = eevVar2 != null ? (ArrayList) eevVar2.b : null;
                            if (arrayList3 != null && !arrayList3.isEmpty()) {
                                for (Integer num : arrayList3) {
                                    if (num != null && num.intValue() == -1) {
                                    }
                                }
                                wg3.r("Collection contains no element matching the predicate.");
                            }
                            attributeSelectionDialog.V(false, false);
                            break;
                    }
                }
            });
            c0().c.setEnabled(false);
            eev eevVar2 = this.u;
            if (eevVar2 != null) {
                eevVar2.o(new oa2(i, eevVar2, this));
            }
        }
        return constraintLayoutA;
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
        eev eevVar = this.u;
        ArrayList arrayListG = eevVar != null ? eevVar.g() : null;
        if (arrayListG == null || arrayListG.isEmpty()) {
            return;
        }
        Integer num = (Integer) CollectionsKt.U(arrayListG);
        if (num.intValue() > 0) {
            int iIntValue = num.intValue();
            c adapter = c0().b.getAdapter();
            if (iIntValue < (adapter != null ? adapter.getItemCount() : 0)) {
                c0().b.p0(num.intValue());
            }
        }
    }

    @Override // defpackage.cev
    public final void w(x3h x3hVar) {
        eev eevVar = this.u;
        if (eevVar != null) {
            eevVar.a();
        }
        Iterator it = this.v.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (kotlin.text.c.n(((ggz) it.next()).getUid(), String.valueOf(x3hVar.a()), true)) {
                break;
            } else {
                i++;
            }
        }
        eev eevVar2 = this.u;
        if (eevVar2 != null) {
            eevVar2.n(i);
        }
    }
}
