package com.canhub.cropper;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ScaleGestureDetector;
import android.view.View;
import defpackage.az6;
import defpackage.b0f;
import defpackage.cd3;
import defpackage.hx6;
import defpackage.ix6;
import defpackage.iz4;
import defpackage.jx6;
import defpackage.k530;
import defpackage.uw6;
import defpackage.ww6;
import defpackage.xw6;
import defpackage.xy6;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class CropOverlayView extends View {
    public boolean A;
    public int B;
    public int C;
    public float D;
    public xw6 E;
    public ww6 F;
    public uw6 G;
    public boolean H;
    public String I;
    public float J;
    public int K;
    public final Rect L;
    public boolean M;
    public final float N;
    public float b;
    public Integer c;
    public CropImageOptions d;
    public ScaleGestureDetector e;
    public boolean f;
    public boolean g;
    public final xy6 h;
    public hx6 i;
    public final RectF j;
    public Paint k;
    public Paint l;
    public Paint m;
    public Paint n;
    public Paint o;
    public final Path p;
    public final float[] q;
    public final RectF r;
    public int s;
    public int t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public az6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.g = true;
        this.h = new xy6();
        this.j = new RectF();
        this.p = new Path();
        this.q = new float[8];
        this.r = new RectF();
        this.D = this.B / this.C;
        this.I = "";
        this.J = 20.0f;
        this.K = -1;
        this.L = new Rect();
        this.N = TypedValue.applyDimension(1, 200.0f, Resources.getSystem().getDisplayMetrics());
    }

    public final boolean a(RectF rectF) {
        float f;
        float f2;
        Rect rect = cd3.a;
        float[] fArr = this.q;
        float fN = cd3.n(fArr);
        float fP = cd3.p(fArr);
        float fO = cd3.o(fArr);
        float fL = cd3.l(fArr);
        float f3 = fArr[0];
        float f4 = fArr[6];
        RectF rectF2 = this.r;
        if (f3 == f4 || fArr[1] == fArr[7]) {
            rectF2.set(fN, fP, fO, fL);
            return false;
        }
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[6];
        float f10 = fArr[7];
        if (f10 < f6) {
            float f11 = fArr[3];
            if (f6 < f11) {
                float f12 = fArr[2];
                f = f10;
                f10 = f11;
                f2 = f9;
                f6 = f8;
                f9 = f12;
                f5 = f7;
            } else {
                f9 = f5;
                f10 = f6;
                f6 = f11;
                f5 = fArr[2];
                f2 = f7;
                f = f8;
            }
        } else {
            f = fArr[3];
            if (f6 > f) {
                f2 = fArr[2];
            } else {
                f2 = f5;
                f5 = f9;
                f = f6;
                f6 = f10;
                f9 = f7;
                f10 = f8;
            }
        }
        float f13 = (f6 - f) / (f5 - f2);
        float f14 = (-1.0f) / f13;
        float f15 = f - (f13 * f2);
        float f16 = f - (f2 * f14);
        float f17 = f10 - (f13 * f9);
        float f18 = f10 - (f9 * f14);
        float fCenterY = rectF.centerY() - rectF.top;
        float fCenterX = rectF.centerX();
        float f19 = rectF.left;
        float f20 = fCenterY / (fCenterX - f19);
        float f21 = -f20;
        float f22 = rectF.top;
        float f23 = f22 - (f19 * f20);
        float f24 = rectF.right;
        float f25 = f22 - (f21 * f24);
        float f26 = f13 - f20;
        float f27 = (f23 - f15) / f26;
        float fMax = Math.max(fN, f27 < f24 ? f27 : fN);
        float f28 = (f23 - f16) / (f14 - f20);
        if (f28 >= rectF.right) {
            f28 = fMax;
        }
        float fMax2 = Math.max(fMax, f28);
        float f29 = f14 - f21;
        float f30 = (f25 - f18) / f29;
        float fMax3 = Math.max(fMax2, f30 < rectF.right ? f30 : fMax2);
        float f31 = (f25 - f16) / f29;
        if (f31 <= rectF.left) {
            f31 = fO;
        }
        float fMin = Math.min(fO, f31);
        float f32 = (f25 - f17) / (f13 - f21);
        if (f32 <= rectF.left) {
            f32 = fMin;
        }
        float fMin2 = Math.min(fMin, f32);
        float f33 = (f23 - f17) / f26;
        if (f33 <= rectF.left) {
            f33 = fMin2;
        }
        float fMin3 = Math.min(fMin2, f33);
        float fMax4 = Math.max(fP, Math.max((f13 * fMax3) + f15, (f14 * fMin3) + f16));
        float fMin4 = Math.min(fL, Math.min((f14 * fMax3) + f18, (f13 * fMin3) + f17));
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        ww6 ww6Var = this.F;
        int i = ww6Var == null ? -1 : jx6.a[ww6Var.ordinal()];
        if (i == 1) {
            float f3 = this.b;
            uw6 uw6Var = this.G;
            int i2 = uw6Var != null ? jx6.b[uw6Var.ordinal()] : -1;
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                d(canvas, rectF, f, f2);
                return;
            }
            float f4 = rectF.left - f;
            float f5 = rectF.top - f;
            Paint paint = this.l;
            paint.getClass();
            canvas.drawCircle(f4, f5, f3, paint);
            float f6 = rectF.right + f;
            float f7 = rectF.top - f;
            Paint paint2 = this.l;
            paint2.getClass();
            canvas.drawCircle(f6, f7, f3, paint2);
            float f8 = rectF.left - f;
            float f9 = rectF.bottom + f;
            Paint paint3 = this.l;
            paint3.getClass();
            canvas.drawCircle(f8, f9, f3, paint3);
            float f10 = rectF.right + f;
            float f11 = rectF.bottom + f;
            Paint paint4 = this.l;
            paint4.getClass();
            canvas.drawCircle(f10, f11, f3, paint4);
            return;
        }
        if (i == 2) {
            float fCenterX = rectF.centerX() - this.v;
            float f12 = rectF.top - f;
            float fCenterX2 = this.v + rectF.centerX();
            float f13 = rectF.top - f;
            Paint paint5 = this.l;
            paint5.getClass();
            canvas.drawLine(fCenterX, f12, fCenterX2, f13, paint5);
            float fCenterX3 = rectF.centerX() - this.v;
            float f14 = rectF.bottom + f;
            float fCenterX4 = rectF.centerX() + this.v;
            float f15 = rectF.bottom + f;
            Paint paint6 = this.l;
            paint6.getClass();
            canvas.drawLine(fCenterX3, f14, fCenterX4, f15, paint6);
            return;
        }
        if (i != 3) {
            if (i == 4) {
                d(canvas, rectF, f, f2);
                return;
            } else {
                k530.f("Unrecognized crop shape");
                return;
            }
        }
        float f16 = rectF.left - f;
        float fCenterY = rectF.centerY() - this.v;
        float f17 = rectF.left - f;
        float fCenterY2 = this.v + rectF.centerY();
        Paint paint7 = this.l;
        paint7.getClass();
        canvas.drawLine(f16, fCenterY, f17, fCenterY2, paint7);
        float f18 = rectF.right + f;
        float fCenterY3 = rectF.centerY() - this.v;
        float f19 = rectF.right + f;
        float fCenterY4 = rectF.centerY() + this.v;
        Paint paint8 = this.l;
        paint8.getClass();
        canvas.drawLine(f18, fCenterY3, f19, fCenterY4, paint8);
    }

    public final void c(Canvas canvas) {
        if (this.m != null) {
            Paint paint = this.k;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF rectFG = this.h.g();
            rectFG.inset(strokeWidth, strokeWidth);
            float fWidth = rectFG.width() / 3.0f;
            float fHeight = rectFG.height() / 3.0f;
            ww6 ww6Var = this.F;
            int i = ww6Var == null ? -1 : jx6.a[ww6Var.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                float f = rectFG.left + fWidth;
                float f2 = rectFG.right - fWidth;
                float f3 = rectFG.top;
                float f4 = rectFG.bottom;
                Paint paint2 = this.m;
                paint2.getClass();
                canvas.drawLine(f, f3, f, f4, paint2);
                float f5 = rectFG.top;
                float f6 = rectFG.bottom;
                Paint paint3 = this.m;
                paint3.getClass();
                canvas.drawLine(f2, f5, f2, f6, paint3);
                float f7 = rectFG.top + fHeight;
                float f8 = rectFG.bottom - fHeight;
                float f9 = rectFG.left;
                float f10 = rectFG.right;
                Paint paint4 = this.m;
                paint4.getClass();
                canvas.drawLine(f9, f7, f10, f7, paint4);
                float f11 = rectFG.left;
                float f12 = rectFG.right;
                Paint paint5 = this.m;
                paint5.getClass();
                canvas.drawLine(f11, f8, f12, f8, paint5);
                return;
            }
            if (i != 4) {
                k530.f("Unrecognized crop shape");
                return;
            }
            float fWidth2 = (rectFG.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rectFG.height() / 2.0f) - strokeWidth;
            float f13 = rectFG.left + fWidth;
            float f14 = rectFG.right - fWidth;
            float fSin = (float) (Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)) * ((double) fHeight2));
            float f15 = (rectFG.top + fHeight2) - fSin;
            float f16 = (rectFG.bottom - fHeight2) + fSin;
            Paint paint6 = this.m;
            paint6.getClass();
            canvas.drawLine(f13, f15, f13, f16, paint6);
            float f17 = (rectFG.top + fHeight2) - fSin;
            float f18 = (rectFG.bottom - fHeight2) + fSin;
            Paint paint7 = this.m;
            paint7.getClass();
            canvas.drawLine(f14, f17, f14, f18, paint7);
            float f19 = rectFG.top + fHeight;
            float f20 = rectFG.bottom - fHeight;
            float fCos = (float) (Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)) * ((double) fWidth2));
            float f21 = (rectFG.left + fWidth2) - fCos;
            float f22 = (rectFG.right - fWidth2) + fCos;
            Paint paint8 = this.m;
            paint8.getClass();
            canvas.drawLine(f21, f19, f22, f19, paint8);
            float f23 = (rectFG.left + fWidth2) - fCos;
            float f24 = (rectFG.right - fWidth2) + fCos;
            Paint paint9 = this.m;
            paint9.getClass();
            canvas.drawLine(f23, f20, f24, f20, paint9);
        }
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2) {
        float f3 = rectF.left - f;
        float f4 = rectF.top;
        float f5 = f4 + this.v;
        Paint paint = this.l;
        paint.getClass();
        canvas.drawLine(f3, f4 - f2, f3, f5, paint);
        float f6 = rectF.left;
        float f7 = rectF.top - f;
        float f8 = f6 + this.v;
        Paint paint2 = this.l;
        paint2.getClass();
        canvas.drawLine(f6 - f2, f7, f8, f7, paint2);
        float f9 = rectF.right + f;
        float f10 = rectF.top;
        float f11 = f10 + this.v;
        Paint paint3 = this.l;
        paint3.getClass();
        canvas.drawLine(f9, f10 - f2, f9, f11, paint3);
        float f12 = rectF.right;
        float f13 = rectF.top - f;
        float f14 = f12 - this.v;
        Paint paint4 = this.l;
        paint4.getClass();
        canvas.drawLine(f12 + f2, f13, f14, f13, paint4);
        float f15 = rectF.left - f;
        float f16 = rectF.bottom;
        float f17 = f16 - this.v;
        Paint paint5 = this.l;
        paint5.getClass();
        canvas.drawLine(f15, f16 + f2, f15, f17, paint5);
        float f18 = rectF.left;
        float f19 = rectF.bottom + f;
        float f20 = f18 + this.v;
        Paint paint6 = this.l;
        paint6.getClass();
        canvas.drawLine(f18 - f2, f19, f20, f19, paint6);
        float f21 = rectF.right + f;
        float f22 = rectF.bottom;
        float f23 = f22 - this.v;
        Paint paint7 = this.l;
        paint7.getClass();
        canvas.drawLine(f21, f22 + f2, f21, f23, paint7);
        float f24 = rectF.right;
        float f25 = rectF.bottom + f;
        float f26 = f24 - this.v;
        Paint paint8 = this.l;
        paint8.getClass();
        canvas.drawLine(f24 + f2, f25, f26, f25, paint8);
    }

    public final void e(RectF rectF) {
        float fWidth = rectF.width();
        xy6 xy6Var = this.h;
        if (fWidth < xy6Var.e()) {
            float fE = (xy6Var.e() - rectF.width()) / 2.0f;
            rectF.left -= fE;
            rectF.right += fE;
        }
        if (rectF.height() < xy6Var.d()) {
            float fD = (xy6Var.d() - rectF.height()) / 2.0f;
            rectF.top -= fD;
            rectF.bottom += fD;
        }
        if (rectF.width() > xy6Var.c()) {
            float fWidth2 = (rectF.width() - xy6Var.c()) / 2.0f;
            rectF.left += fWidth2;
            rectF.right -= fWidth2;
        }
        if (rectF.height() > xy6Var.b()) {
            float fHeight = (rectF.height() - xy6Var.b()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        a(rectF);
        RectF rectF2 = this.r;
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            float fMax = Math.max(rectF2.left, 0.0f);
            float fMax2 = Math.max(rectF2.top, 0.0f);
            float fMin = Math.min(rectF2.right, getWidth());
            float fMin2 = Math.min(rectF2.bottom, getHeight());
            if (rectF.left < fMax) {
                rectF.left = fMax;
            }
            if (rectF.top < fMax2) {
                rectF.top = fMax2;
            }
            if (rectF.right > fMin) {
                rectF.right = fMin;
            }
            if (rectF.bottom > fMin2) {
                rectF.bottom = fMin2;
            }
        }
        if (!this.A || Math.abs(rectF.width() - (rectF.height() * this.D)) <= 0.1d) {
            return;
        }
        if (rectF.width() > rectF.height() * this.D) {
            float fAbs = Math.abs((rectF.height() * this.D) - rectF.width()) / 2.0f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        } else {
            float fAbs2 = Math.abs((rectF.width() / this.D) - rectF.height()) / 2.0f;
            rectF.top += fAbs2;
            rectF.bottom -= fAbs2;
        }
    }

    public final void f() {
        Rect rect = cd3.a;
        float[] fArr = this.q;
        float fMax = Math.max(cd3.n(fArr), 0.0f);
        float fMax2 = Math.max(cd3.p(fArr), 0.0f);
        float fMin = Math.min(cd3.o(fArr), getWidth());
        float fMin2 = Math.min(cd3.l(fArr), getHeight());
        if (fMin <= fMax || fMin2 <= fMax2) {
            return;
        }
        RectF rectF = new RectF();
        this.M = true;
        float f = this.w;
        float f2 = fMin - fMax;
        float f3 = f * f2;
        float f4 = fMin2 - fMax2;
        float f5 = f * f4;
        Rect rect2 = this.L;
        int iWidth = rect2.width();
        xy6 xy6Var = this.h;
        if (iWidth > 0 && rect2.height() > 0) {
            float f6 = (rect2.left / xy6Var.k) + fMax;
            rectF.left = f6;
            rectF.top = (rect2.top / xy6Var.l) + fMax2;
            rectF.right = (rect2.width() / xy6Var.k) + f6;
            rectF.bottom = (rect2.height() / xy6Var.l) + rectF.top;
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.A || fMin <= fMax || fMin2 <= fMax2) {
            rectF.left = fMax + f3;
            rectF.top = fMax2 + f5;
            rectF.right = fMin - f3;
            rectF.bottom = fMin2 - f5;
        } else if (f2 / f4 > this.D) {
            rectF.top = fMax2 + f5;
            rectF.bottom = fMin2 - f5;
            float width = getWidth() / 2.0f;
            this.D = this.B / this.C;
            float fMax3 = Math.max(xy6Var.e(), rectF.height() * this.D) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f3;
            rectF.right = fMin - f3;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(xy6Var.d(), rectF.width() / this.D) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        e(rectF);
        xy6Var.getClass();
        xy6Var.a.set(rectF);
    }

    public final void g() {
        if (this.M) {
            setCropWindowRect(cd3.b);
            f();
            invalidate();
        }
    }

    public final int getAspectRatioX() {
        return this.B;
    }

    public final int getAspectRatioY() {
        return this.C;
    }

    public final uw6 getCornerShape() {
        return this.G;
    }

    public final ww6 getCropShape() {
        return this.F;
    }

    public final RectF getCropWindowRect() {
        return this.h.g();
    }

    public final xw6 getGuidelines() {
        return this.E;
    }

    public final Rect getInitialCropWindowRect() {
        return this.L;
    }

    public final void h(int i, int i2, float[] fArr) {
        float[] fArr2 = this.q;
        if (fArr == null || !Arrays.equals(fArr2, fArr)) {
            if (fArr == null) {
                Arrays.fill(fArr2, 0.0f);
            } else {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            }
            this.s = i;
            this.t = i2;
            RectF rectFG = this.h.g();
            if (rectFG.width() == 0.0f || rectFG.height() == 0.0f) {
                f();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Canvas canvas2;
        Paint paint;
        canvas.getClass();
        super.onDraw(canvas);
        xy6 xy6Var = this.h;
        RectF rectFG = xy6Var.g();
        Rect rect = cd3.a;
        float[] fArr = this.q;
        float fMax = Math.max(cd3.n(fArr), 0.0f);
        float fMax2 = Math.max(cd3.p(fArr), 0.0f);
        float fMin = Math.min(cd3.o(fArr), getWidth());
        float fMin2 = Math.min(cd3.l(fArr), getHeight());
        ww6 ww6Var = this.F;
        int i3 = ww6Var == null ? -1 : jx6.a[ww6Var.ordinal()];
        Path path = this.p;
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            i = 4;
            i2 = 3;
            if (fArr[0] == fArr[6] || fArr[1] == fArr[7]) {
                float f = rectFG.top;
                Paint paint2 = this.n;
                paint2.getClass();
                canvas2 = canvas;
                canvas2.drawRect(fMax, fMax2, fMin, f, paint2);
                float f2 = rectFG.bottom;
                Paint paint3 = this.n;
                paint3.getClass();
                canvas2.drawRect(fMax, f2, fMin, fMin2, paint3);
                float f3 = rectFG.top;
                float f4 = rectFG.left;
                float f5 = rectFG.bottom;
                Paint paint4 = this.n;
                paint4.getClass();
                canvas2.drawRect(fMax, f3, f4, f5, paint4);
                float f6 = rectFG.right;
                float f7 = rectFG.top;
                float f8 = rectFG.bottom;
                Paint paint5 = this.n;
                paint5.getClass();
                canvas2.drawRect(f6, f7, fMin, f8, paint5);
            } else {
                path.reset();
                path.moveTo(fArr[0], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
                path.lineTo(fArr[4], fArr[5]);
                path.lineTo(fArr[6], fArr[7]);
                path.close();
                canvas.save();
                canvas.clipOutPath(path);
                Paint paint6 = this.n;
                paint6.getClass();
                canvas2 = canvas;
                canvas2.drawRect(fMax, fMax2, fMin, fMin2, paint6);
                canvas2.restore();
            }
        } else {
            if (i3 != 4) {
                k530.f("Unrecognized crop shape");
                return;
            }
            path.reset();
            float f9 = rectFG.left;
            float f10 = rectFG.top;
            i = 4;
            float f11 = rectFG.right;
            float f12 = rectFG.bottom;
            i2 = 3;
            RectF rectF = this.j;
            rectF.set(f9, f10, f11, f12);
            path.addOval(rectF, Path.Direction.CW);
            canvas.save();
            canvas.clipOutPath(path);
            Paint paint7 = this.n;
            paint7.getClass();
            canvas.drawRect(fMax, fMax2, fMin, fMin2, paint7);
            canvas.restore();
            canvas2 = canvas;
        }
        RectF rectF2 = xy6Var.a;
        if (rectF2.width() >= 100.0f && rectF2.height() >= 100.0f) {
            xw6 xw6Var = this.E;
            if (xw6Var == xw6.ON) {
                c(canvas);
            } else if (xw6Var == xw6.ON_TOUCH && this.z != null) {
                c(canvas);
            }
        }
        CropImageOptions cropImageOptions = this.d;
        this.l = b0f.s(cropImageOptions != null ? cropImageOptions.B : -1, cropImageOptions != null ? cropImageOptions.y : 0.0f);
        if (this.H) {
            RectF rectFG2 = xy6Var.g();
            float f13 = (rectFG2.left + rectFG2.right) / 2.0f;
            float f14 = rectFG2.top - 50.0f;
            Paint paint8 = this.o;
            if (paint8 != null) {
                paint8.setTextSize(this.J);
                paint8.setColor(this.K);
            }
            String str = this.I;
            Paint paint9 = this.o;
            paint9.getClass();
            canvas2.drawText(str, f13, f14, paint9);
            canvas2.save();
        }
        Paint paint10 = this.k;
        if (paint10 != null) {
            float strokeWidth = paint10.getStrokeWidth();
            RectF rectFG3 = xy6Var.g();
            float f15 = strokeWidth / 2.0f;
            rectFG3.inset(f15, f15);
            ww6 ww6Var2 = this.F;
            int i4 = ww6Var2 == null ? -1 : jx6.a[ww6Var2.ordinal()];
            if (i4 == 1 || i4 == 2 || i4 == i2) {
                Paint paint11 = this.k;
                paint11.getClass();
                canvas2.drawRect(rectFG3, paint11);
            } else if (i4 != i) {
                k530.f("Unrecognized crop shape");
                return;
            } else {
                Paint paint12 = this.k;
                paint12.getClass();
                canvas2.drawOval(rectFG3, paint12);
            }
        }
        if (this.l != null) {
            Paint paint13 = this.k;
            float strokeWidth2 = paint13 != null ? paint13.getStrokeWidth() : 0.0f;
            Paint paint14 = this.l;
            paint14.getClass();
            float strokeWidth3 = paint14.getStrokeWidth();
            float f16 = (strokeWidth3 - strokeWidth2) / 2.0f;
            float f17 = strokeWidth3 / 2.0f;
            float f18 = f17 + f16;
            ww6 ww6Var3 = this.F;
            int i5 = ww6Var3 == null ? -1 : jx6.a[ww6Var3.ordinal()];
            if (i5 == 1 || i5 == 2 || i5 == 3) {
                f17 += this.u;
            } else if (i5 != 4) {
                k530.f("Unrecognized crop shape");
                return;
            }
            RectF rectFG4 = xy6Var.g();
            rectFG4.inset(f17, f17);
            b(canvas2, rectFG4, f16, f18);
            if (this.G == uw6.OVAL) {
                Integer num = this.c;
                if (num != null) {
                    int iIntValue = num.intValue();
                    paint = new Paint();
                    paint.setColor(iIntValue);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setAntiAlias(true);
                } else {
                    paint = null;
                }
                this.l = paint;
                b(canvas2, rectFG4, f16, f18);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            RectF rectFG5 = xy6Var.g();
            List systemGestureExclusionRects = getSystemGestureExclusionRects();
            systemGestureExclusionRects.getClass();
            Rect rect2 = (Rect) (systemGestureExclusionRects.size() - 1 >= 0 ? systemGestureExclusionRects.get(0) : new Rect());
            List systemGestureExclusionRects2 = getSystemGestureExclusionRects();
            systemGestureExclusionRects2.getClass();
            Rect rect3 = (Rect) (1 <= systemGestureExclusionRects2.size() - 1 ? systemGestureExclusionRects2.get(1) : new Rect());
            List systemGestureExclusionRects3 = getSystemGestureExclusionRects();
            systemGestureExclusionRects3.getClass();
            Rect rect4 = (Rect) (2 <= systemGestureExclusionRects3.size() - 1 ? systemGestureExclusionRects3.get(2) : new Rect());
            float f19 = rectFG5.left;
            float f20 = this.x;
            int i6 = (int) (f19 - f20);
            rect2.left = i6;
            int i7 = (int) (rectFG5.right + f20);
            rect2.right = i7;
            float f21 = rectFG5.top;
            int i8 = (int) (f21 - f20);
            rect2.top = i8;
            float f22 = this.N;
            float f23 = 0.3f * f22;
            rect2.bottom = (int) (i8 + f23);
            rect3.left = i6;
            rect3.right = i7;
            float f24 = rectFG5.bottom;
            int i9 = (int) (((f21 + f24) / 2.0f) - (0.2f * f22));
            rect3.top = i9;
            rect3.bottom = (int) ((f22 * 0.4f) + i9);
            rect4.left = rect2.left;
            rect4.right = rect2.right;
            int i10 = (int) (f24 + f20);
            rect4.bottom = i10;
            rect4.top = (int) (i10 - f23);
            setSystemGestureExclusionRects(iz4.j(rect2, rect3, rect4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0411  */
    /* JADX WARN: Code duplicated, block: B:171:0x042d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0437  */
    /* JADX WARN: Code duplicated, block: B:178:0x0449  */
    /* JADX WARN: Code duplicated, block: B:180:0x0459  */
    /* JADX WARN: Code duplicated, block: B:185:0x0465  */
    /* JADX WARN: Code duplicated, block: B:187:0x0475  */
    /* JADX WARN: Code duplicated, block: B:192:0x0481 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x0483  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:204:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:207:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:209:0x04bf A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (r1 != 3) goto L211;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instruction units count: 1260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.canhub.cropper.CropOverlayView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setAspectRatioX(int i) {
        if (i <= 0) {
            k530.l("Cannot set aspect ratio value to a number less than or equal to 0.");
            return;
        }
        if (this.B != i) {
            this.B = i;
            this.D = i / this.C;
            if (this.M) {
                f();
                invalidate();
            }
        }
    }

    public final void setAspectRatioY(int i) {
        if (i <= 0) {
            k530.l("Cannot set aspect ratio value to a number less than or equal to 0.");
            return;
        }
        if (this.C != i) {
            this.C = i;
            this.D = this.B / i;
            if (this.M) {
                f();
                invalidate();
            }
        }
    }

    public final void setCropCornerRadius(float f) {
        this.b = f;
    }

    public final void setCropCornerShape(uw6 uw6Var) {
        uw6Var.getClass();
        if (this.G != uw6Var) {
            this.G = uw6Var;
            invalidate();
        }
    }

    public final void setCropLabelText(String str) {
        if (str != null) {
            this.I = str;
        }
    }

    public final void setCropLabelTextColor(int i) {
        this.K = i;
        invalidate();
    }

    public final void setCropLabelTextSize(float f) {
        this.J = f;
        invalidate();
    }

    public final void setCropShape(ww6 ww6Var) {
        ww6Var.getClass();
        if (this.F != ww6Var) {
            this.F = ww6Var;
            invalidate();
        }
    }

    public final void setCropWindowChangeListener(hx6 hx6Var) {
        this.i = hx6Var;
    }

    public final void setCropWindowRect(RectF rectF) {
        rectF.getClass();
        xy6 xy6Var = this.h;
        xy6Var.getClass();
        xy6Var.a.set(rectF);
    }

    public final void setCropperTextLabelVisibility(boolean z) {
        this.H = z;
        invalidate();
    }

    public final void setFixedAspectRatio(boolean z) {
        if (this.A != z) {
            this.A = z;
            if (this.M) {
                f();
                invalidate();
            }
        }
    }

    public final void setGuidelines(xw6 xw6Var) {
        xw6Var.getClass();
        if (this.E != xw6Var) {
            this.E = xw6Var;
            if (this.M) {
                invalidate();
            }
        }
    }

    public final void setInitialAttributeValues(CropImageOptions cropImageOptions) {
        hx6 hx6Var;
        cropImageOptions.getClass();
        int i = cropImageOptions.v;
        int i2 = cropImageOptions.u;
        boolean z = cropImageOptions.t;
        boolean zF = Intrinsics.f(this.d, cropImageOptions);
        CropImageOptions cropImageOptions2 = this.d;
        boolean z2 = (cropImageOptions2 != null && z == cropImageOptions2.t && i2 == cropImageOptions2.u && i == cropImageOptions2.v) ? false : true;
        this.d = cropImageOptions;
        int i3 = cropImageOptions.I;
        float f = cropImageOptions.H1;
        int i4 = cropImageOptions.I1;
        int i5 = cropImageOptions.L;
        int i6 = cropImageOptions.K;
        int i7 = cropImageOptions.J;
        xy6 xy6Var = this.h;
        xy6Var.g = i3;
        float f2 = i7;
        xy6Var.h = f2;
        float f3 = i6;
        xy6Var.i = f3;
        float f4 = i5;
        xy6Var.j = f4;
        if (zF) {
            return;
        }
        xy6Var.c = cropImageOptions.G;
        xy6Var.d = cropImageOptions.H;
        xy6Var.g = i3;
        xy6Var.h = f2;
        xy6Var.i = f3;
        xy6Var.j = f4;
        this.K = i4;
        this.J = f;
        String str = cropImageOptions.J1;
        if (str == null) {
            str = "";
        }
        this.I = str;
        this.H = cropImageOptions.l;
        this.b = cropImageOptions.f;
        this.G = cropImageOptions.e;
        this.F = cropImageOptions.d;
        this.y = cropImageOptions.g;
        this.E = cropImageOptions.i;
        this.A = z;
        setAspectRatioX(i2);
        setAspectRatioY(i);
        boolean z3 = cropImageOptions.p;
        this.f = z3;
        if (z3 && this.e == null) {
            this.e = new ScaleGestureDetector(getContext(), new ix6(this));
        }
        this.g = cropImageOptions.q;
        this.x = cropImageOptions.h;
        this.w = cropImageOptions.s;
        this.k = b0f.s(cropImageOptions.x, cropImageOptions.w);
        this.u = cropImageOptions.z;
        this.v = cropImageOptions.A;
        this.c = Integer.valueOf(cropImageOptions.C);
        this.l = b0f.s(cropImageOptions.B, cropImageOptions.y);
        this.m = b0f.s(cropImageOptions.E, cropImageOptions.D);
        int i8 = cropImageOptions.F;
        Paint paint = new Paint();
        paint.setColor(i8);
        this.n = paint;
        Paint paint2 = new Paint();
        paint2.setStrokeWidth(1.0f);
        paint2.setTextSize(f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setColor(i4);
        this.o = paint2;
        if (z2) {
            f();
        }
        invalidate();
        if (!z2 || (hx6Var = this.i) == null) {
            return;
        }
        ((CropImageView) hx6Var).c(false, true);
    }

    public final void setInitialCropWindowRect(Rect rect) {
        if (rect == null) {
            rect = cd3.a;
        }
        this.L.set(rect);
        if (this.M) {
            f();
            invalidate();
            hx6 hx6Var = this.i;
            if (hx6Var != null) {
                ((CropImageView) hx6Var).c(false, true);
            }
        }
    }

    public final void setSnapRadius(float f) {
        this.y = f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropOverlayView(Context context) {
        this(context, null);
        context.getClass();
    }
}
