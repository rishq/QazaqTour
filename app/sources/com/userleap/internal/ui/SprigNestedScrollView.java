package com.userleap.internal.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import ch.qos.logback.classic.Level;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class SprigNestedScrollView extends NestedScrollView {
    public static final /* synthetic */ int K = 0;
    public int H;
    public Integer I;
    public ValueAnimator J;

    /* JADX WARN: Illegal instructions before constructor call */
    public SprigNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        super(context, attributeSet, 0);
        this.H = Integer.MAX_VALUE;
    }

    public final Integer getFixedHeight() {
        return this.I;
    }

    public final int getMaxHeight() {
        return this.H;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num = this.I;
        super.onMeasure(i, num != null ? View.MeasureSpec.makeMeasureSpec(num.intValue(), Pow2.MAX_POW2) : View.MeasureSpec.makeMeasureSpec(this.H, Level.ALL_INT));
    }

    public final void setFixedHeight(Integer num) {
        this.I = num;
    }

    public final void setMaxHeight(int i) {
        this.H = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SprigNestedScrollView(Context context) {
        this(context, null, 6);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SprigNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        context.getClass();
    }
}
