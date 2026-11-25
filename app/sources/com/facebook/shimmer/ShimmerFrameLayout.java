package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.l7w;
import defpackage.n7w;
import defpackage.qvr;
import defpackage.s7w;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public final Paint b;
    public final s7w c;
    public boolean d;

    public ShimmerFrameLayout(Context context) {
        super(context);
        this.b = new Paint();
        this.c = new s7w();
        this.d = true;
        b(context, null);
    }

    public final void a() {
        if (this.d) {
            e();
            this.d = false;
            invalidate();
        }
    }

    public final void b(Context context, AttributeSet attributeSet) {
        l7w l7wVar;
        setWillNotDraw(false);
        this.c.setCallback(this);
        if (attributeSet == null) {
            c(new l7w((byte) 0).h1());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qvr.a, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(4) && typedArrayObtainStyledAttributes.getBoolean(4, false)) {
                l7wVar = new l7w((byte) 1);
                ((n7w) l7wVar.c).p = false;
            } else {
                l7wVar = new l7w((byte) 0);
            }
            c(l7wVar.j1(typedArrayObtainStyledAttributes).h1());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void c(n7w n7wVar) {
        boolean zIsStarted;
        s7w s7wVar = this.c;
        s7wVar.f = n7wVar;
        if (n7wVar != null) {
            s7wVar.b.setXfermode(new PorterDuffXfermode(s7wVar.f.p ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        s7wVar.b();
        if (s7wVar.f != null) {
            ValueAnimator valueAnimator = s7wVar.e;
            if (valueAnimator != null) {
                zIsStarted = valueAnimator.isStarted();
                s7wVar.e.cancel();
                s7wVar.e.removeAllUpdateListeners();
            } else {
                zIsStarted = false;
            }
            n7w n7wVar2 = s7wVar.f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (n7wVar2.t / n7wVar2.s) + 1.0f);
            s7wVar.e = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setRepeatMode(s7wVar.f.r);
            s7wVar.e.setRepeatCount(s7wVar.f.q);
            ValueAnimator valueAnimator2 = s7wVar.e;
            n7w n7wVar3 = s7wVar.f;
            valueAnimator2.setDuration(n7wVar3.s + n7wVar3.t);
            s7wVar.e.addUpdateListener(s7wVar.a);
            if (zIsStarted) {
                s7wVar.e.start();
            }
        }
        s7wVar.invalidateSelf();
        if (n7wVar == null || !n7wVar.n) {
            setLayerType(0, null);
        } else {
            setLayerType(2, this.b);
        }
    }

    public final void d() {
        if (this.d) {
            return;
        }
        this.d = true;
        s7w s7wVar = this.c;
        ValueAnimator valueAnimator = s7wVar.e;
        if (valueAnimator != null) {
            if ((valueAnimator == null || !valueAnimator.isStarted()) && s7wVar.getCallback() != null) {
                s7wVar.e.start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            this.c.draw(canvas);
        }
    }

    public final void e() {
        s7w s7wVar = this.c;
        ValueAnimator valueAnimator = s7wVar.e;
        if (valueAnimator == null || valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        s7wVar.e.cancel();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.c;
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Paint();
        this.c = new s7w();
        this.d = true;
        b(context, attributeSet);
    }
}
