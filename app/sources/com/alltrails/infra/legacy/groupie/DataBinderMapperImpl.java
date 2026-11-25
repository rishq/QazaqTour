package com.alltrails.infra.legacy.groupie;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import defpackage.dg20;
import defpackage.een;
import defpackage.ek20;
import defpackage.h68;
import defpackage.hen;
import defpackage.k530;
import defpackage.rr4;
import defpackage.w68;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.null_state, 1);
        sparseIntArray.put(R.layout.null_state_centered, 2);
        sparseIntArray.put(R.layout.vertical_spacing_item, 3);
    }

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.denali.traditional.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // defpackage.h68
    public final ek20 b(int i, View[] viewArr) {
        if (viewArr.length != 0 && a.get(i) > 0 && viewArr[0].getTag() == null) {
            k530.m("view must have a tag");
        }
        return null;
    }

    @Override // defpackage.h68
    public final ek20 c(View view, int i) {
        int i2 = a.get(i);
        if (i2 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                k530.m("view must have a tag");
            } else {
                if (i2 == 1) {
                    if ("layout/null_state_0".equals(tag)) {
                        return new een(view);
                    }
                    k530.l(rr4.j(tag, "The tag for null_state is invalid. Received: "));
                    return null;
                }
                if (i2 == 2) {
                    if (!"layout/null_state_centered_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for null_state_centered is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL = ek20.l(view, 3, hen.x, hen.y);
                    hen henVar = new hen(null, view, (een) objArrL[1]);
                    henVar.w = -1L;
                    een eenVar = henVar.s;
                    if (eenVar != null) {
                        eenVar.i = henVar;
                    }
                    ((ConstraintLayout) objArrL[0]).setTag(null);
                    view.setTag(R.id.dataBinding, henVar);
                    henVar.j();
                    return henVar;
                }
                if (i2 == 3) {
                    if (!"layout/vertical_spacing_item_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for vertical_spacing_item is invalid. Received: "));
                        return null;
                    }
                    dg20 dg20Var = new dg20(null, view, (View) ek20.l(view, 1, null, null)[0]);
                    dg20Var.u = -1L;
                    dg20Var.s.setTag(null);
                    view.setTag(R.id.dataBinding, dg20Var);
                    dg20Var.j();
                    return dg20Var;
                }
            }
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) w68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
