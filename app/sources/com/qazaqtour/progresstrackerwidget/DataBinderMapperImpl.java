package com.qazaqtour.progresstrackerwidget;

import android.util.SparseIntArray;
import android.view.View;
import defpackage.ek20;
import defpackage.h68;
import defpackage.k530;
import defpackage.m68;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a = new SparseIntArray(0);

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.denali.traditional.DataBinderMapperImpl());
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
        if (a.get(i) <= 0 || view.getTag() != null) {
            return null;
        }
        k530.m("view must have a tag");
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) m68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
