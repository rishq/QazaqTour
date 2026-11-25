package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s7w extends Drawable {
    public final hr4 a = new hr4(this, 5);
    public final Paint b;
    public final Rect c;
    public final Matrix d;
    public ValueAnimator e;
    public n7w f;

    public s7w() {
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Rect();
        this.d = new Matrix();
        paint.setAntiAlias(true);
    }

    public final void a() {
        n7w n7wVar;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator == null || valueAnimator.isStarted() || (n7wVar = this.f) == null || !n7wVar.o || getCallback() == null) {
            return;
        }
        this.e.start();
    }

    public final void b() {
        n7w n7wVar;
        Shader radialGradient;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (n7wVar = this.f) == null) {
            return;
        }
        int iRound = n7wVar.g;
        if (iRound <= 0) {
            iRound = Math.round(n7wVar.i * iWidth);
        }
        n7w n7wVar2 = this.f;
        int iRound2 = n7wVar2.h;
        if (iRound2 <= 0) {
            iRound2 = Math.round(n7wVar2.j * iHeight);
        }
        n7w n7wVar3 = this.f;
        boolean z = true;
        if (!n7wVar3.f) {
            byte b = n7wVar3.c;
            if (b != 1 && b != 3) {
                z = false;
            }
            if (z) {
                iRound = 0;
            }
            if (!z) {
                iRound2 = 0;
            }
            n7w n7wVar4 = this.f;
            radialGradient = new LinearGradient(0.0f, 0.0f, iRound, iRound2, n7wVar4.b, n7wVar4.a, Shader.TileMode.CLAMP);
        } else {
            float fMax = (float) (((double) Math.max(iRound, iRound2)) / Math.sqrt(2.0d));
            n7w n7wVar5 = this.f;
            radialGradient = new RadialGradient(iRound / 2.0f, iRound2 / 2.0f, fMax, n7wVar5.b, n7wVar5.a, Shader.TileMode.CLAMP);
        }
        this.b.setShader(radialGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float fA;
        float fA2;
        if (this.f != null) {
            Paint paint = this.b;
            if (paint.getShader() == null) {
                return;
            }
            float fTan = (float) Math.tan(Math.toRadians(this.f.m));
            Rect rect = this.c;
            float fWidth = (rect.width() * fTan) + rect.height();
            float fHeight = (fTan * rect.height()) + rect.width();
            ValueAnimator valueAnimator = this.e;
            float f = 0.0f;
            float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
            byte b = this.f.c;
            if (b != 1) {
                if (b == 2) {
                    fA2 = u.a(-fHeight, fHeight, animatedFraction, fHeight);
                } else if (b != 3) {
                    float f2 = -fHeight;
                    fA2 = u.a(fHeight, f2, animatedFraction, f2);
                } else {
                    fA = u.a(-fWidth, fWidth, animatedFraction, fWidth);
                }
                f = fA2;
                fA = 0.0f;
            } else {
                float f3 = -fWidth;
                fA = u.a(fWidth, f3, animatedFraction, f3);
            }
            Matrix matrix = this.d;
            matrix.reset();
            matrix.setRotate(this.f.m, rect.width() / 2.0f, rect.height() / 2.0f);
            matrix.postTranslate(f, fA);
            paint.getShader().setLocalMatrix(matrix);
            canvas.drawRect(rect, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        n7w n7wVar = this.f;
        if (n7wVar != null) {
            return (n7wVar.n || n7wVar.p) ? -3 : -1;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.c.set(0, 0, rect.width(), rect.height());
        b();
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
