package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iut extends View {
    public static final int[] g = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] h = new int[0];
    public tc10 b;
    public Boolean c;
    public Long d;
    public z1 e;
    public u8 f;

    private final void setRippleState(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.e;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.d;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? g : h;
            tc10 tc10Var = this.b;
            if (tc10Var != null) {
                tc10Var.setState(iArr);
            }
        } else {
            z1 z1Var = new z1(this, (byte) 14);
            this.e = z1Var;
            postDelayed(z1Var, 50L);
        }
        this.d = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(iut iutVar) {
        tc10 tc10Var = iutVar.b;
        if (tc10Var != null) {
            tc10Var.setState(h);
        }
        iutVar.e = null;
    }

    public final void b(c4r c4rVar, boolean z, long j, int i, long j2, float f, u8 u8Var) {
        long j3 = c4rVar.a;
        if (this.b == null || !Boolean.valueOf(z).equals(this.c)) {
            tc10 tc10Var = new tc10(z);
            setBackground(tc10Var);
            this.b = tc10Var;
            this.c = Boolean.valueOf(z);
        }
        tc10 tc10Var2 = this.b;
        tc10Var2.getClass();
        this.f = u8Var;
        e(j, i, j2, f);
        if (z) {
            tc10Var2.setHotspot(z1o.f(j3), z1o.g(j3));
        } else {
            tc10Var2.setHotspot(tc10Var2.getBounds().centerX(), tc10Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f = null;
        z1 z1Var = this.e;
        if (z1Var != null) {
            removeCallbacks(z1Var);
            z1 z1Var2 = this.e;
            z1Var2.getClass();
            z1Var2.run();
        } else {
            tc10 tc10Var = this.b;
            if (tc10Var != null) {
                tc10Var.setState(h);
            }
        }
        tc10 tc10Var2 = this.b;
        if (tc10Var2 == null) {
            return;
        }
        tc10Var2.setVisible(false, false);
        unscheduleDrawable(tc10Var2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(long j, int i, long j2, float f) {
        tc10 tc10Var = this.b;
        if (tc10Var == null) {
            return;
        }
        if (tc10Var.getRadius() != i) {
            tc10Var.setRadius(i);
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jC = vz4.c(j2, f);
        vz4 vz4Var = tc10Var.c;
        if (!(vz4Var == null ? false : l610.a(vz4Var.a, jC))) {
            tc10Var.c = new vz4(jC);
            tc10Var.setColor(ColorStateList.valueOf(uq50.g0(jC)));
        }
        Rect rect = new Rect(0, 0, gmk.b(bhw.e(j)), gmk.b(bhw.c(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        tc10Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        u8 u8Var = this.f;
        if (u8Var != null) {
            u8Var.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
