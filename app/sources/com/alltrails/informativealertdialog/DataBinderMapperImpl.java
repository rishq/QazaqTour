package com.alltrails.informativealertdialog;

import android.util.SparseIntArray;
import android.view.View;
import com.alltrails.alltrails.R;
import defpackage.ek20;
import defpackage.h68;
import defpackage.k530;
import defpackage.qc9;
import defpackage.rr4;
import defpackage.v68;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.dialog_alert_informative, 1);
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
            } else if (i2 == 1) {
                if ("layout/dialog_alert_informative_0".equals(tag)) {
                    return new qc9(view);
                }
                k530.l(rr4.j(tag, "The tag for dialog_alert_informative is invalid. Received: "));
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) v68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
