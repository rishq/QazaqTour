package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.alltrails.alltrails.R;
import com.google.android.material.navigation.b;
import defpackage.c9j;
import defpackage.dh3;
import defpackage.eh3;
import defpackage.fh3;
import defpackage.ga20;
import defpackage.isg;
import defpackage.uvr;
import defpackage.vlf;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationView extends b {
    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c9j c9jVarP = isg.P(getContext(), attributeSet, uvr.d, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, new int[0]);
        TypedArray typedArray = (TypedArray) c9jVarP.d;
        setItemHorizontalTranslationEnabled(typedArray.getBoolean(1, true));
        if (typedArray.hasValue(0)) {
            setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        c9jVarP.u();
        ga20.c(this, new vlf((byte) 27));
    }

    @Override // com.google.android.material.navigation.b
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i2) != 1073741824 && suggestedMinimumHeight > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), getPaddingBottom() + getPaddingTop() + suggestedMinimumHeight), Pow2.MAX_POW2);
        }
        super.onMeasure(i, i2);
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        dh3 dh3Var = (dh3) getMenuView();
        if (dh3Var.J != z) {
            dh3Var.setItemHorizontalTranslationEnabled(z);
            getPresenter().i(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(eh3 eh3Var) {
        setOnItemReselectedListener(eh3Var);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(fh3 fh3Var) {
        setOnItemSelectedListener(fh3Var);
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }
}
