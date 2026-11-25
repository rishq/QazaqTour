package com.qazaqtour.denali.view;

import android.content.Context;
import android.util.AttributeSet;
import com.qazaqtour.qazaqtour.R;
import defpackage.t4y;
import defpackage.w4y;
import defpackage.x4y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class DenaliTabLayout extends x4y {
    /* JADX WARN: Illegal instructions before constructor call */
    public DenaliTabLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        super(context, attributeSet);
        p();
    }

    public final void p() {
        w4y w4yVar;
        int i;
        int tabCount = getTabCount();
        int i2 = 0;
        while (i2 < tabCount) {
            t4y t4yVarG = g(i2);
            if (t4yVarG != null && (w4yVar = t4yVarG.e) != null) {
                if (i2 == 0) {
                    i = R.drawable.denali_tab_bar_bottom_border_first_tab;
                } else {
                    i = i2 == getTabCount() + (-1) ? R.drawable.denali_tab_bar_bottom_border_last_tab : R.drawable.denali_tab_bar_bottom_border_middle_tab;
                }
                w4yVar.setBackgroundResource(i);
            }
            i2++;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DenaliTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DenaliTabLayout(Context context) {
        this(context, null, 6);
        context.getClass();
    }
}
