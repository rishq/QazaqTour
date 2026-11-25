package com.alltrails.legacy.shared.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonFlatMedium;
import defpackage.ek20;
import defpackage.h68;
import defpackage.j68;
import defpackage.k530;
import defpackage.rr4;
import defpackage.sk20;
import defpackage.wn;
import defpackage.xc9;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_you_null_state_item, 1);
        sparseIntArray.put(R.layout.dialog_confirmation, 2);
        sparseIntArray.put(R.layout.view_indicator_download_map, 3);
    }

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.denali.traditional.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.glideextensions.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.infra.legacy.groupie.DataBinderMapperImpl());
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
                    if (!"layout/activity_you_null_state_item_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for activity_you_null_state_item is invalid. Received: "));
                        return null;
                    }
                    wn wnVar = new wn(null, view, (ComposeView) ek20.l(view, 1, null, null)[0]);
                    wnVar.t = -1L;
                    wnVar.s.setTag(null);
                    view.setTag(R.id.dataBinding, wnVar);
                    wnVar.j();
                    return wnVar;
                }
                if (i2 == 2) {
                    if (!"layout/dialog_confirmation_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for dialog_confirmation is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL = ek20.l(view, 8, null, xc9.F);
                    xc9 xc9Var = new xc9(null, view, (ImageView) objArrL[1], (ConstraintLayout) objArrL[0], (DenaliButtonFlatMedium) objArrL[5], (DenaliButtonFlatMedium) objArrL[6], (DenaliButtonFlatMedium) objArrL[4], (TextView) objArrL[3], (TextView) objArrL[2]);
                    xc9Var.E = -1L;
                    xc9Var.s.setTag(null);
                    xc9Var.t.setTag(null);
                    xc9Var.u.setTag(null);
                    xc9Var.v.setTag(null);
                    xc9Var.w.setTag(null);
                    xc9Var.x.setTag(null);
                    xc9Var.y.setTag(null);
                    view.setTag(R.id.dataBinding, xc9Var);
                    xc9Var.j();
                    return xc9Var;
                }
                if (i2 == 3) {
                    if ("layout/view_indicator_download_map_0".equals(tag)) {
                        return new sk20(view);
                    }
                    k530.l(rr4.j(tag, "The tag for view_indicator_download_map is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) j68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
