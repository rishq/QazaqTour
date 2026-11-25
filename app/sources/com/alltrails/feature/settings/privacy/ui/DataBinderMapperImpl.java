package com.alltrails.feature.settings.privacy.ui;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import com.alltrails.privacylineitem.PrivacyLineItem;
import defpackage.b9r;
import defpackage.e7r;
import defpackage.ek20;
import defpackage.f9r;
import defpackage.h68;
import defpackage.h9r;
import defpackage.j6r;
import defpackage.k530;
import defpackage.k7r;
import defpackage.m7r;
import defpackage.rr4;
import defpackage.t68;
import defpackage.y8r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(8);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.privacy_preference_action, 1);
        sparseIntArray.put(R.layout.privacy_preference_header, 2);
        sparseIntArray.put(R.layout.privacy_preference_info, 3);
        sparseIntArray.put(R.layout.privacy_preference_loading, 4);
        sparseIntArray.put(R.layout.privacy_settings_screen_clickable_item, 5);
        sparseIntArray.put(R.layout.privacy_settings_screen_description, 6);
        sparseIntArray.put(R.layout.privacy_settings_screen_header, 7);
        sparseIntArray.put(R.layout.privacy_settings_screen_item, 8);
    }

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.denali.traditional.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.infra.legacy.groupie.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.legacy.shared.databinding.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.privacylineitem.DataBinderMapperImpl());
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
            if (tag != null) {
                switch (i2) {
                    case 1:
                        if (!"layout/privacy_preference_action_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for privacy_preference_action is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL = ek20.l(view, 2, null, null);
                        j6r j6rVar = new j6r(null, view, (DenaliButtonPrimaryMedium) objArrL[1]);
                        j6rVar.u = -1L;
                        j6rVar.s.setTag(null);
                        ((ConstraintLayout) objArrL[0]).setTag(null);
                        view.setTag(R.id.dataBinding, j6rVar);
                        j6rVar.j();
                        return j6rVar;
                    case 2:
                        if (!"layout/privacy_preference_header_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for privacy_preference_header is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL2 = ek20.l(view, 3, null, null);
                        e7r e7rVar = new e7r(null, view, (TextView) objArrL2[2], (TextView) objArrL2[1]);
                        e7rVar.v = -1L;
                        e7rVar.s.setTag(null);
                        ((ConstraintLayout) objArrL2[0]).setTag(null);
                        e7rVar.t.setTag(null);
                        view.setTag(R.id.dataBinding, e7rVar);
                        e7rVar.j();
                        return e7rVar;
                    case 3:
                        if (!"layout/privacy_preference_info_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for privacy_preference_info is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL3 = ek20.l(view, 3, null, k7r.w);
                        k7r k7rVar = new k7r(null, view, (TextView) objArrL3[2], (TextView) objArrL3[1]);
                        k7rVar.v = -1L;
                        ((ConstraintLayout) objArrL3[0]).setTag(null);
                        view.setTag(R.id.dataBinding, k7rVar);
                        k7rVar.j();
                        return k7rVar;
                    case 4:
                        if (!"layout/privacy_preference_loading_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for privacy_preference_loading is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL4 = ek20.l(view, 1, null, null);
                        m7r m7rVar = new m7r(null, view, 0);
                        m7rVar.s = -1L;
                        ((ConstraintLayout) objArrL4[0]).setTag(null);
                        view.setTag(R.id.dataBinding, m7rVar);
                        m7rVar.j();
                        return m7rVar;
                    case 5:
                        if ("layout/privacy_settings_screen_clickable_item_0".equals(tag)) {
                            return new y8r(view);
                        }
                        k530.l(rr4.j(tag, "The tag for privacy_settings_screen_clickable_item is invalid. Received: "));
                        return null;
                    case 6:
                        if (!"layout/privacy_settings_screen_description_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for privacy_settings_screen_description is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL5 = ek20.l(view, 4, null, b9r.w);
                        TextView textView = (TextView) objArrL5[1];
                        b9r b9rVar = new b9r(null, view, textView);
                        b9rVar.v = -1L;
                        b9rVar.s.setTag(null);
                        ((ConstraintLayout) objArrL5[0]).setTag(null);
                        view.setTag(R.id.dataBinding, b9rVar);
                        b9rVar.j();
                        return b9rVar;
                    case 7:
                        if (!"layout/privacy_settings_screen_header_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for privacy_settings_screen_header is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL6 = ek20.l(view, 4, null, f9r.w);
                        f9r f9rVar = new f9r(null, view, (TextView) objArrL6[1]);
                        f9rVar.v = -1L;
                        ((ConstraintLayout) objArrL6[0]).setTag(null);
                        f9rVar.s.setTag(null);
                        view.setTag(R.id.dataBinding, f9rVar);
                        f9rVar.j();
                        return f9rVar;
                    case 8:
                        if (!"layout/privacy_settings_screen_item_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for privacy_settings_screen_item is invalid. Received: "));
                            return null;
                        }
                        h9r h9rVar = new h9r(null, view, (PrivacyLineItem) ek20.l(view, 1, null, null)[0]);
                        h9rVar.u = -1L;
                        h9rVar.s.setTag(null);
                        view.setTag(R.id.dataBinding, h9rVar);
                        h9rVar.j();
                        return h9rVar;
                }
            }
            k530.m("view must have a tag");
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) t68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
