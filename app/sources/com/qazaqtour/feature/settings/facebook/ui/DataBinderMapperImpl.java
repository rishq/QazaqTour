package com.qazaqtour.feature.settings.facebook.ui;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonDefaultMedium;
import com.qazaqtour.denali.view.DenaliButtonDestructiveMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.facebook.shimmer.ShimmerFrameLayout;
import defpackage.aji;
import defpackage.cji;
import defpackage.ek20;
import defpackage.h68;
import defpackage.k530;
import defpackage.r68;
import defpackage.rr4;
import defpackage.uii;
import defpackage.wii;
import defpackage.yii;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.list_item_facebook_account_linked, 1);
        sparseIntArray.put(R.layout.list_item_facebook_account_unlinked, 2);
        sparseIntArray.put(R.layout.list_item_facebook_friends_linked, 3);
        sparseIntArray.put(R.layout.list_item_facebook_shimmer, 4);
        sparseIntArray.put(R.layout.list_item_facebook_sync_friends, 5);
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
                    if (!"layout/list_item_facebook_account_linked_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for list_item_facebook_account_linked is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL = ek20.l(view, 4, null, uii.v);
                    DenaliButtonDefaultMedium denaliButtonDefaultMedium = (DenaliButtonDefaultMedium) objArrL[3];
                    uii uiiVar = new uii(null, view, denaliButtonDefaultMedium);
                    uiiVar.u = -1L;
                    ((ConstraintLayout) objArrL[0]).setTag(null);
                    view.setTag(R.id.dataBinding, uiiVar);
                    uiiVar.j();
                    return uiiVar;
                }
                if (i2 == 2) {
                    if (!"layout/list_item_facebook_account_unlinked_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for list_item_facebook_account_unlinked is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL2 = ek20.l(view, 4, null, wii.v);
                    TextView textView = (TextView) objArrL2[3];
                    wii wiiVar = new wii(null, view, textView);
                    wiiVar.u = -1L;
                    ((ConstraintLayout) objArrL2[0]).setTag(null);
                    view.setTag(R.id.dataBinding, wiiVar);
                    wiiVar.j();
                    return wiiVar;
                }
                if (i2 == 3) {
                    if (!"layout/list_item_facebook_friends_linked_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for list_item_facebook_friends_linked is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL3 = ek20.l(view, 5, null, yii.x);
                    DenaliButtonDestructiveMedium denaliButtonDestructiveMedium = (DenaliButtonDestructiveMedium) objArrL3[4];
                    yii yiiVar = new yii(null, view, denaliButtonDestructiveMedium, (TextView) objArrL3[2], (DenaliButtonDefaultMedium) objArrL3[3]);
                    yiiVar.w = -1L;
                    ((ConstraintLayout) objArrL3[0]).setTag(null);
                    view.setTag(R.id.dataBinding, yiiVar);
                    yiiVar.j();
                    return yiiVar;
                }
                if (i2 == 4) {
                    if (!"layout/list_item_facebook_shimmer_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for list_item_facebook_shimmer is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL4 = ek20.l(view, 4, null, aji.x);
                    aji ajiVar = new aji(null, view, (View) objArrL4[3], (View) objArrL4[2], (View) objArrL4[1]);
                    ajiVar.w = -1L;
                    ((ShimmerFrameLayout) objArrL4[0]).setTag(null);
                    view.setTag(R.id.dataBinding, ajiVar);
                    ajiVar.j();
                    return ajiVar;
                }
                if (i2 == 5) {
                    if (!"layout/list_item_facebook_sync_friends_0".equals(tag)) {
                        k530.l(rr4.j(tag, "The tag for list_item_facebook_sync_friends is invalid. Received: "));
                        return null;
                    }
                    Object[] objArrL5 = ek20.l(view, 4, null, cji.v);
                    cji cjiVar = new cji(null, view, (DenaliButtonPrimaryMedium) objArrL5[3]);
                    cjiVar.u = -1L;
                    ((ConstraintLayout) objArrL5[0]).setTag(null);
                    view.setTag(R.id.dataBinding, cjiVar);
                    cjiVar.j();
                    return cjiVar;
                }
            }
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) r68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
