package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vm4 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final kbc i = new kbc((byte) 1);
    public static final int[] j = {-16777216};
    public final um4 b;
    public float c;
    public final Resources d;
    public final ValueAnimator e;
    public float f;
    public boolean g;

    public vm4(Context context) {
        context.getClass();
        this.d = context.getResources();
        um4 um4Var = new um4();
        this.b = um4Var;
        um4Var.i = j;
        um4Var.a(0);
        um4Var.h = 2.5f;
        um4Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new gk1(this, um4Var, (byte) 1));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(h);
        valueAnimatorOfFloat.addListener(new tm4(this, um4Var));
        this.e = valueAnimatorOfFloat;
    }

    public static void d(float f, um4 um4Var) {
        if (f <= 0.75f) {
            um4Var.u = um4Var.i[um4Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = um4Var.i;
        int i2 = um4Var.j;
        int i3 = iArr[i2];
        int i4 = iArr[(i2 + 1) % iArr.length];
        int i5 = (i3 >> 24) & 255;
        int i6 = (i3 >> 16) & 255;
        int i7 = (i3 >> 8) & 255;
        int i8 = i3 & 255;
        um4Var.u = ((i5 + ((int) ((((i4 >> 24) & 255) - i5) * f2))) << 24) | ((i6 + ((int) ((((i4 >> 16) & 255) - i6) * f2))) << 16) | ((i7 + ((int) ((((i4 >> 8) & 255) - i7) * f2))) << 8) | (i8 + ((int) (f2 * ((i4 & 255) - i8))));
    }

    public final void a(float f, um4 um4Var, boolean z) {
        float interpolation;
        if (this.g) {
            d(f, um4Var);
            float fFloor = (float) (Math.floor(um4Var.m / 0.8f) + 1.0d);
            float f2 = um4Var.k;
            float f3 = um4Var.l;
            um4Var.e = (((f3 - 0.01f) - f2) * f) + f2;
            um4Var.f = f3;
            float f4 = um4Var.m;
            um4Var.g = u.a(fFloor, f4, f, f4);
            return;
        }
        if (f != 1.0f || z) {
            float f5 = um4Var.m;
            float interpolation2 = um4Var.k;
            kbc kbcVar = i;
            if (f < 0.5f) {
                interpolation = (kbcVar.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                float f6 = interpolation2 + 0.79f;
                interpolation2 = f6 - (((1.0f - kbcVar.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f6;
            }
            float f7 = (0.20999998f * f) + f5;
            float f8 = (f + this.f) * 216.0f;
            um4Var.e = interpolation2;
            um4Var.f = interpolation;
            um4Var.g = f7;
            this.c = f8;
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        float f5 = this.d.getDisplayMetrics().density;
        float f6 = f2 * f5;
        um4 um4Var = this.b;
        um4Var.h = f6;
        um4Var.b.setStrokeWidth(f6);
        um4Var.q = f * f5;
        um4Var.a(0);
        um4Var.r = (int) (f3 * f5);
        um4Var.s = (int) (f4 * f5);
    }

    public final void c(int i2) {
        if (i2 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.c, bounds.exactCenterX(), bounds.exactCenterY());
        um4 um4Var = this.b;
        Paint paint = um4Var.b;
        RectF rectF = um4Var.a;
        float f = um4Var.q;
        float fMin = (um4Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((um4Var.r * um4Var.p) / 2.0f, um4Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = um4Var.e;
        float f3 = um4Var.g;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((um4Var.f + f3) * 360.0f) - f4;
        paint.setColor(um4Var.u);
        paint.setAlpha(um4Var.t);
        float f6 = um4Var.h / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, um4Var.d);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        Paint paint2 = um4Var.c;
        if (um4Var.n) {
            Path path = um4Var.o;
            if (path == null) {
                Path path2 = new Path();
                um4Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (um4Var.r * um4Var.p) / 2.0f;
            um4Var.o.moveTo(0.0f, 0.0f);
            um4Var.o.lineTo(um4Var.r * um4Var.p, 0.0f);
            Path path3 = um4Var.o;
            float f9 = um4Var.r;
            float f10 = um4Var.p;
            path3.lineTo((f9 * f10) / 2.0f, um4Var.s * f10);
            um4Var.o.offset((rectF.centerX() + fMin2) - f8, (um4Var.h / 2.0f) + rectF.centerY());
            um4Var.o.close();
            paint2.setColor(um4Var.u);
            paint2.setAlpha(um4Var.t);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(um4Var.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.b.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.e.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.b.t = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.e;
        valueAnimator.cancel();
        um4 um4Var = this.b;
        float f = um4Var.e;
        um4Var.k = f;
        float f2 = um4Var.f;
        um4Var.l = f2;
        um4Var.m = um4Var.g;
        if (f2 != f) {
            this.g = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        um4Var.a(0);
        um4Var.k = 0.0f;
        um4Var.l = 0.0f;
        um4Var.m = 0.0f;
        um4Var.e = 0.0f;
        um4Var.f = 0.0f;
        um4Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.e.cancel();
        this.c = 0.0f;
        um4 um4Var = this.b;
        if (um4Var.n) {
            um4Var.n = false;
        }
        um4Var.a(0);
        um4Var.k = 0.0f;
        um4Var.l = 0.0f;
        um4Var.m = 0.0f;
        um4Var.e = 0.0f;
        um4Var.f = 0.0f;
        um4Var.g = 0.0f;
        invalidateSelf();
    }
}
