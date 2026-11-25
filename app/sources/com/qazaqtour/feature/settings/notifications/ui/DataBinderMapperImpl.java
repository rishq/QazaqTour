package com.qazaqtour.feature.settings.notifications.ui;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import defpackage.ek20;
import defpackage.h68;
import defpackage.k530;
import defpackage.kbn;
import defpackage.kji;
import defpackage.nbn;
import defpackage.pbn;
import defpackage.rr4;
import defpackage.s68;
import defpackage.tbn;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.list_item_settings_spacer, 1);
        sparseIntArray.put(R.layout.notification_settings_header, 2);
        sparseIntArray.put(R.layout.notification_settings_header_shimmer, 3);
        sparseIntArray.put(R.layout.notification_settings_row, 4);
        sparseIntArray.put(R.layout.notification_settings_row_shimmer, 5);
    }

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.denali.traditional.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.infra.legacy.groupie.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.legacy.shared.databinding.DataBinderMapperImpl());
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
                    if ("layout/list_item_settings_spacer_0".equals(tag)) {
                        return new kji(view);
                    }
                    k530.l(rr4.j(tag, "The tag for list_item_settings_spacer is invalid. Received: "));
                    return null;
                }
                if (i2 == 2) {
                    if (!"layout/notification_settings_header_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for notification_settings_header is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL = ek20.l(view, 5, null, kbn.x);
                    kbn kbnVar = new kbn(null, view, (ImageView) objArrL[1], (TextView) objArrL[2]);
                    kbnVar.w = -1L;
                    kbnVar.s.setTag(null);
                    ((ConstraintLayout) objArrL[0]).setTag(null);
                    kbnVar.t.setTag(null);
                    view.setTag(R.id.dataBinding, kbnVar);
                    kbnVar.j();
                    return kbnVar;
                }
                if (i2 == 3) {
                    if (!"layout/notification_settings_header_shimmer_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for notification_settings_header_shimmer is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL2 = ek20.l(view, 4, null, nbn.u);
                    nbn nbnVar = new nbn(null, view, 0);
                    nbnVar.t = -1L;
                    ((ConstraintLayout) objArrL2[0]).setTag(null);
                    view.setTag(R.id.dataBinding, nbnVar);
                    nbnVar.j();
                    return nbnVar;
                }
                if (i2 == 4) {
                    if (!"layout/notification_settings_row_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for notification_settings_row is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL3 = ek20.l(view, 5, null, pbn.y);
                    TextView textView = (TextView) objArrL3[1];
                    AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrL3[2];
                    pbn pbnVar = new pbn(null, view, textView, appCompatCheckBox, (ConstraintLayout) objArrL3[0]);
                    pbnVar.x = -1L;
                    pbnVar.s.setTag(null);
                    pbnVar.t.setTag(null);
                    pbnVar.u.setTag(null);
                    view.setTag(R.id.dataBinding, pbnVar);
                    pbnVar.j();
                    return pbnVar;
                }
                if (i2 == 5) {
                    if (!"layout/notification_settings_row_shimmer_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for notification_settings_row_shimmer is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL4 = ek20.l(view, 5, null, tbn.v);
                    tbn tbnVar = new tbn(null, view, (ConstraintLayout) objArrL4[0]);
                    tbnVar.u = -1L;
                    tbnVar.s.setTag(null);
                    view.setTag(R.id.dataBinding, tbnVar);
                    tbnVar.j();
                    return tbnVar;
                }
            }
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) s68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
