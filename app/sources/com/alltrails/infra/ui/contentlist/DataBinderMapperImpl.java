package com.alltrails.infra.ui.contentlist;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import com.facebook.shimmer.ShimmerFrameLayout;
import defpackage.cf;
import defpackage.dhz;
import defpackage.ek20;
import defpackage.fc6;
import defpackage.h68;
import defpackage.i68;
import defpackage.jg;
import defpackage.k530;
import defpackage.kc6;
import defpackage.pc6;
import defpackage.rr4;
import defpackage.ta6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_card_composable_layout, 1);
        sparseIntArray.put(R.layout.activity_card_shimmer, 2);
        sparseIntArray.put(R.layout.content_card_header, 3);
        sparseIntArray.put(R.layout.content_list_build_custom_route_item, 4);
        sparseIntArray.put(R.layout.content_list_description_field_container, 5);
        sparseIntArray.put(R.layout.content_list_footer, 6);
        sparseIntArray.put(R.layout.trail_card_composable_layout, 7);
    }

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.denali.traditional.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.glideextensions.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.infra.legacy.groupie.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.legacy.shared.databinding.DataBinderMapperImpl());
        arrayList.add(new com.alltrails.map_ui.DataBinderMapperImpl());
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
                        if (!"layout/activity_card_composable_layout_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for activity_card_composable_layout is invalid. Received: "));
                            return null;
                        }
                        cf cfVar = new cf(null, view, (ComposeView) ek20.l(view, 1, null, null)[0]);
                        cfVar.t = -1L;
                        cfVar.s.setTag(null);
                        view.setTag(R.id.dataBinding, cfVar);
                        cfVar.j();
                        return cfVar;
                    case 2:
                        if (!"layout/activity_card_shimmer_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for activity_card_shimmer is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL = ek20.l(view, 7, null, jg.v);
                        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
                        jg jgVar = new jg(null, view, constraintLayout);
                        jgVar.u = -1L;
                        jgVar.s.setTag(null);
                        view.setTag(R.id.dataBinding, jgVar);
                        jgVar.j();
                        return jgVar;
                    case 3:
                        if (!"layout/content_card_header_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for content_card_header is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL2 = ek20.l(view, 3, null, ta6.u);
                        ta6 ta6Var = new ta6(null, view, (ShimmerFrameLayout) objArrL2[0], (TextView) objArrL2[2], (TextView) objArrL2[1]);
                        ta6Var.t = -1L;
                        ta6Var.s.setTag(null);
                        view.setTag(R.id.dataBinding, ta6Var);
                        ta6Var.j();
                        return ta6Var;
                    case 4:
                        if (!"layout/content_list_build_custom_route_item_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for content_list_build_custom_route_item is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL3 = ek20.l(view, 3, null, fc6.v);
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrL3[0];
                        fc6 fc6Var = new fc6(null, view, constraintLayout2);
                        fc6Var.u = -1L;
                        fc6Var.s.setTag(null);
                        view.setTag(R.id.dataBinding, fc6Var);
                        fc6Var.j();
                        return fc6Var;
                    case 5:
                        if (!"layout/content_list_description_field_container_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for content_list_description_field_container is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL4 = ek20.l(view, 2, null, kc6.v);
                        kc6 kc6Var = new kc6(null, view, (TextView) objArrL4[1]);
                        kc6Var.u = -1L;
                        ((ConstraintLayout) objArrL4[0]).setTag(null);
                        view.setTag(R.id.dataBinding, kc6Var);
                        kc6Var.j();
                        return kc6Var;
                    case 6:
                        if (!"layout/content_list_footer_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for content_list_footer is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrL5 = ek20.l(view, 4, null, pc6.w);
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrL5[0];
                        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL5[3];
                        pc6 pc6Var = new pc6(null, view, constraintLayout3, denaliButtonPrimaryMedium);
                        pc6Var.v = -1L;
                        pc6Var.s.setTag(null);
                        view.setTag(R.id.dataBinding, pc6Var);
                        pc6Var.j();
                        return pc6Var;
                    case 7:
                        if (!"layout/trail_card_composable_layout_0".equals(tag)) {
                            k530.l(rr4.j(tag, "The tag for trail_card_composable_layout is invalid. Received: "));
                            return null;
                        }
                        dhz dhzVar = new dhz(null, view, (ComposeView) ek20.l(view, 1, null, null)[0]);
                        dhzVar.t = -1L;
                        dhzVar.s.setTag(null);
                        view.setTag(R.id.dataBinding, dhzVar);
                        dhzVar.j();
                        return dhzVar;
                }
            }
            k530.m("view must have a tag");
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) i68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
