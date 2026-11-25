package com.qazaqtour.qazaqtour.ui.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import defpackage.lm20;
import defpackage.qvh;
import defpackage.vke;
import defpackage.wyo;
import defpackage.y;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class HackyViewPager extends lm20 {
    public static final /* synthetic */ int z1 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HackyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        addOnLayoutChangeListener(new qvh());
    }

    @Override // defpackage.lm20, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            y.b("HackyViewPager", "Error in onInterceptTouchEvent", e);
            return false;
        }
    }

    @Override // defpackage.lm20, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        y.g("HackyViewPager", i2 + " - " + View.MeasureSpec.getMode(i2) + ServerSentEventKt.SPACE + View.MeasureSpec.getSize(i2));
        wyo adapter = getAdapter();
        if (View.MeasureSpec.getMode(i2) != 0) {
            View.MeasureSpec.getMode(i2);
        }
        if (adapter == null || adapter.d() <= 0) {
            setMeasuredDimension(View.MeasureSpec.getMode(i) == 1073741824 ? View.MeasureSpec.getSize(i) : 0, View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : 0);
            return;
        }
        super.onMeasure(i, i2);
        if (measuredWidth == getMeasuredWidth() && measuredHeight == getMeasuredHeight()) {
            return;
        }
        post(new vke(this, (byte) 1));
    }

    @Override // defpackage.lm20, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            y.b("HackyViewPager", "Error in onTouchEvent", e);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HackyViewPager(Context context) {
        super(context);
        context.getClass();
        addOnLayoutChangeListener(new qvh());
    }
}
