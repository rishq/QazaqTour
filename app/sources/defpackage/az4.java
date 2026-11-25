package defpackage;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewGroup;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class az4 {
    public Typeface A;
    public Typeface B;
    public Typeface C;
    public Typeface D;
    public b74 E;
    public b74 F;
    public CharSequence G;
    public CharSequence H;
    public boolean I;
    public Bitmap K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public int Q;
    public int[] R;
    public boolean S;
    public final TextPaint T;
    public final TextPaint U;
    public TimeInterpolator V;
    public TimeInterpolator W;
    public float X;
    public float Y;
    public float Z;
    public final ViewGroup a;
    public ColorStateList a0;
    public boolean b;
    public float b0;
    public float c;
    public float c0;
    public boolean d;
    public float d0;
    public float e;
    public ColorStateList e0;
    public float f;
    public float f0;
    public int g;
    public float g0;
    public final Rect h;
    public float h0;
    public final Rect i;
    public StaticLayout i0;
    public final RectF j;
    public float j0;
    public float k0;
    public float l0;
    public CharSequence m0;
    public ColorStateList o;
    public ColorStateList p;
    public int q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public Typeface x;
    public Typeface y;
    public Typeface z;
    public int k = 16;
    public int l = 16;
    public float m = 15.0f;
    public float n = 15.0f;
    public boolean J = true;
    public int n0 = 1;
    public float o0 = 0.0f;
    public float p0 = 1.0f;
    public int q0 = 1;

    public az4(ViewGroup viewGroup) {
        this.a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.T = textPaint;
        this.U = new TextPaint(textPaint);
        this.i = new Rect();
        this.h = new Rect();
        this.j = new RectF();
        float f = this.e;
        this.f = u.a(1.0f, f, 0.5f, f);
        h(viewGroup.getContext().getResources().getConfiguration());
    }

    public static int a(int i, float f, int i2) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), Math.round((Color.red(i2) * f) + (Color.red(i) * f2)), Math.round((Color.green(i2) * f) + (Color.green(i) * f2)), Math.round((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static float g(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return ve1.a(f, f2, f3);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = tj20.a;
        boolean z = this.a.getLayoutDirection() == 1;
        if (this.J) {
            return (z ? zjy.d : zjy.c).d(charSequence.length(), charSequence);
        }
        return z;
    }

    public final void c(float f, boolean z) {
        boolean z2;
        float f2;
        float f3;
        boolean z3;
        Layout.Alignment alignment;
        if (this.G == null) {
            return;
        }
        float fWidth = this.i.width();
        float fWidth2 = this.h.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f2 = this.n;
            f3 = this.f0;
            this.L = 1.0f;
            Typeface typeface = this.D;
            Typeface typeface2 = this.x;
            if (typeface != typeface2) {
                this.D = typeface2;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            float f4 = this.m;
            float f5 = this.g0;
            Typeface typeface3 = this.D;
            Typeface typeface4 = this.A;
            if (typeface3 != typeface4) {
                this.D = typeface4;
                z2 = true;
            } else {
                z2 = false;
            }
            if (Math.abs(f - 0.0f) < 1.0E-5f) {
                this.L = 1.0f;
            } else {
                this.L = g(this.m, this.n, f, this.W) / this.m;
            }
            float f6 = this.n / this.m;
            fWidth = (!z && fWidth2 * f6 > fWidth) ? Math.min(fWidth / f6, fWidth2) : fWidth2;
            f2 = f4;
            f3 = f5;
            z3 = z2;
        }
        boolean z4 = z3;
        if (fWidth > 0.0f) {
            boolean z5 = ((this.M > f2 ? 1 : (this.M == f2 ? 0 : -1)) != 0) || ((this.h0 > f3 ? 1 : (this.h0 == f3 ? 0 : -1)) != 0) || this.S || z3;
            this.M = f2;
            this.h0 = f3;
            this.S = false;
            z4 = z5;
        }
        if (this.H == null || z4) {
            float f7 = this.M;
            TextPaint textPaint = this.T;
            textPaint.setTextSize(f7);
            textPaint.setTypeface(this.D);
            textPaint.setLetterSpacing(this.h0);
            textPaint.setLinearText(this.L != 1.0f);
            boolean zB = b(this.G);
            this.I = zB;
            int i = this.n0;
            if (i <= 1 || (zB && !this.d)) {
                i = 1;
            }
            if (i == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.k, zB ? 1 : 0) & 7;
                if (absoluteGravity != 1) {
                    boolean z6 = this.I;
                    if (absoluteGravity != 5) {
                        alignment = z6 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = z6 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                    }
                } else {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                }
            }
            CharSequence charSequenceEllipsize = this.G;
            int i2 = (int) fWidth;
            int length = charSequenceEllipsize.length();
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            float f8 = this.o0;
            float f9 = this.p0;
            int i3 = this.q0;
            if (charSequenceEllipsize == null) {
                charSequenceEllipsize = "";
            }
            int iMax = Math.max(0, i2);
            if (i == 1) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, truncateAt);
            }
            int iMin = Math.min(charSequenceEllipsize.length(), length);
            if (zB && i == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
            builderObtain.setAlignment(alignment);
            builderObtain.setIncludePad(false);
            builderObtain.setTextDirection(zB ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            if (truncateAt != null) {
                builderObtain.setEllipsize(truncateAt);
            }
            builderObtain.setMaxLines(i);
            if (f8 != 0.0f || f9 != 1.0f) {
                builderObtain.setLineSpacing(f8, f9);
            }
            if (i > 1) {
                builderObtain.setHyphenationFrequency(i3);
            }
            StaticLayout staticLayoutBuild = builderObtain.build();
            staticLayoutBuild.getClass();
            this.i0 = staticLayoutBuild;
            this.H = staticLayoutBuild.getText();
        }
    }

    public final void d(Canvas canvas) {
        int iSave = canvas.save();
        if (this.H == null || !this.b) {
            return;
        }
        float f = this.M;
        TextPaint textPaint = this.T;
        textPaint.setTextSize(f);
        float f2 = this.v;
        float f3 = this.w;
        float f4 = this.L;
        if (f4 != 1.0f && !this.d) {
            canvas.scale(f4, f4, f2, f3);
        }
        if (this.n0 <= 1 || ((this.I && !this.d) || (this.d && this.c <= this.f))) {
            canvas.translate(f2, f3);
            this.i0.draw(canvas);
        } else {
            float lineStart = this.v - this.i0.getLineStart(0);
            int alpha = textPaint.getAlpha();
            canvas.translate(lineStart, f3);
            float f5 = alpha;
            textPaint.setAlpha((int) (this.l0 * f5));
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                float f6 = this.N;
                float f7 = this.O;
                float f8 = this.P;
                int i2 = this.Q;
                textPaint.setShadowLayer(f6, f7, f8, r05.d(i2, (Color.alpha(i2) * textPaint.getAlpha()) / 255));
            }
            this.i0.draw(canvas);
            textPaint.setAlpha((int) (this.k0 * f5));
            if (i >= 31) {
                float f9 = this.N;
                float f10 = this.O;
                float f11 = this.P;
                int i3 = this.Q;
                textPaint.setShadowLayer(f9, f10, f11, r05.d(i3, (Color.alpha(i3) * textPaint.getAlpha()) / 255));
            }
            int lineBaseline = this.i0.getLineBaseline(0);
            CharSequence charSequence = this.m0;
            float f12 = lineBaseline;
            canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, textPaint);
            if (i >= 31) {
                textPaint.setShadowLayer(this.N, this.O, this.P, this.Q);
            }
            if (!this.d) {
                String strTrim = this.m0.toString().trim();
                if (strTrim.endsWith("…")) {
                    strTrim = d6e.g(1, 0, strTrim);
                }
                String str = strTrim;
                textPaint.setAlpha(alpha);
                canvas.drawText(str, 0, Math.min(this.i0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) textPaint);
            }
            canvas = canvas;
        }
        canvas.restoreToCount(iSave);
    }

    public final float e() {
        float f = this.n;
        TextPaint textPaint = this.U;
        textPaint.setTextSize(f);
        textPaint.setTypeface(this.x);
        textPaint.setLetterSpacing(this.f0);
        return -textPaint.ascent();
    }

    public final int f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.R;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void h(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.z;
            if (typeface != null) {
                this.y = t41.m(configuration, typeface);
            }
            Typeface typeface2 = this.C;
            if (typeface2 != null) {
                this.B = t41.m(configuration, typeface2);
            }
            Typeface typeface3 = this.y;
            if (typeface3 == null) {
                typeface3 = this.z;
            }
            this.x = typeface3;
            Typeface typeface4 = this.B;
            if (typeface4 == null) {
                typeface4 = this.C;
            }
            this.A = typeface4;
            j(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final void i() {
        boolean z;
        Rect rect = this.i;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z = false;
        } else {
            Rect rect2 = this.h;
            if (rect2.width() <= 0 || rect2.height() <= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        this.b = z;
    }

    public final void j(boolean z) {
        float fMeasureText;
        float f;
        StaticLayout staticLayout;
        ViewGroup viewGroup = this.a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z) {
            return;
        }
        c(1.0f, z);
        CharSequence charSequence = this.H;
        TextPaint textPaint = this.T;
        if (charSequence != null && (staticLayout = this.i0) != null) {
            this.m0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.m0;
        if (charSequence2 != null) {
            this.j0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.j0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.l, this.I ? 1 : 0);
        int i = absoluteGravity & SyslogConstants.LOG_ALERT;
        Rect rect = this.i;
        if (i == 48) {
            this.s = rect.top;
        } else if (i != 80) {
            this.s = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.s = textPaint.ascent() + rect.bottom;
        }
        int i2 = absoluteGravity & 8388615;
        if (i2 == 1) {
            this.u = rect.centerX() - (this.j0 / 2.0f);
        } else if (i2 != 5) {
            this.u = rect.left;
        } else {
            this.u = rect.right - this.j0;
        }
        c(0.0f, z);
        StaticLayout staticLayout2 = this.i0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.i0;
        if (staticLayout3 == null || this.n0 <= 1) {
            CharSequence charSequence3 = this.H;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.i0;
        this.q = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.k, this.I ? 1 : 0);
        int i3 = absoluteGravity2 & SyslogConstants.LOG_ALERT;
        Rect rect2 = this.h;
        if (i3 == 48) {
            this.r = rect2.top;
        } else if (i3 != 80) {
            this.r = rect2.centerY() - (height / 2.0f);
        } else {
            this.r = textPaint.descent() + (rect2.bottom - height);
        }
        int i4 = absoluteGravity2 & 8388615;
        if (i4 == 1) {
            this.t = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i4 != 5) {
            this.t = rect2.left;
        } else {
            this.t = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.K;
        if (bitmap != null) {
            bitmap.recycle();
            this.K = null;
        }
        r(this.c);
        float f2 = this.c;
        boolean z2 = this.d;
        RectF rectF = this.j;
        if (z2) {
            if (f2 < this.f) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = g(rect2.left, rect.left, f2, this.V);
            rectF.top = g(this.r, this.s, f2, this.V);
            rectF.right = g(rect2.right, rect.right, f2, this.V);
            rectF.bottom = g(rect2.bottom, rect.bottom, f2, this.V);
        }
        if (!this.d) {
            this.v = g(this.t, this.u, f2, this.V);
            this.w = g(this.r, this.s, f2, this.V);
            r(f2);
            f = f2;
        } else if (f2 < this.f) {
            this.v = this.t;
            this.w = this.r;
            r(0.0f);
            f = 0.0f;
        } else {
            this.v = this.u;
            this.w = this.s - Math.max(0, this.g);
            r(1.0f);
            f = 1.0f;
        }
        kbc kbcVar = ve1.b;
        this.k0 = 1.0f - g(0.0f, 1.0f, 1.0f - f2, kbcVar);
        WeakHashMap weakHashMap = tj20.a;
        viewGroup.postInvalidateOnAnimation();
        this.l0 = g(1.0f, 0.0f, f2, kbcVar);
        viewGroup.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.p;
        ColorStateList colorStateList2 = this.o;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f(colorStateList2), f, f(this.p)));
        } else {
            textPaint.setColor(f(colorStateList));
        }
        float f3 = this.f0;
        float f4 = this.g0;
        if (f3 != f4) {
            textPaint.setLetterSpacing(g(f4, f3, f2, kbcVar));
        } else {
            textPaint.setLetterSpacing(f3);
        }
        this.N = ve1.a(this.b0, this.X, f2);
        this.O = ve1.a(this.c0, this.Y, f2);
        this.P = ve1.a(this.d0, this.Z, f2);
        int iA = a(f(this.e0), f2, f(this.a0));
        this.Q = iA;
        textPaint.setShadowLayer(this.N, this.O, this.P, iA);
        if (this.d) {
            int alpha = textPaint.getAlpha();
            float f5 = this.f;
            textPaint.setAlpha((int) ((f2 <= f5 ? ve1.b(1.0f, 0.0f, this.e, f5, f2) : ve1.b(0.0f, 1.0f, f5, 1.0f, f2)) * alpha));
        }
        viewGroup.postInvalidateOnAnimation();
    }

    public final void k(int i) {
        ViewGroup viewGroup = this.a;
        hiy hiyVar = new hiy(viewGroup.getContext(), i);
        ColorStateList colorStateList = hiyVar.j;
        if (colorStateList != null) {
            this.p = colorStateList;
        }
        float f = hiyVar.k;
        if (f != 0.0f) {
            this.n = f;
        }
        ColorStateList colorStateList2 = hiyVar.a;
        if (colorStateList2 != null) {
            this.a0 = colorStateList2;
        }
        this.Y = hiyVar.e;
        this.Z = hiyVar.f;
        this.X = hiyVar.g;
        this.f0 = hiyVar.i;
        b74 b74Var = this.F;
        if (b74Var != null) {
            b74Var.d = true;
        }
        pxm pxmVar = new pxm(this);
        hiyVar.a();
        this.F = new b74(pxmVar, hiyVar.n);
        hiyVar.c(viewGroup.getContext(), this.F);
        j(false);
    }

    public final void l(ColorStateList colorStateList) {
        if (this.p != colorStateList) {
            this.p = colorStateList;
            j(false);
        }
    }

    public final void m(int i) {
        if (this.l != i) {
            this.l = i;
            j(false);
        }
    }

    public final boolean n(Typeface typeface) {
        b74 b74Var = this.F;
        if (b74Var != null) {
            b74Var.d = true;
        }
        if (this.z == typeface) {
            return false;
        }
        this.z = typeface;
        Typeface typefaceM = t41.m(this.a.getContext().getResources().getConfiguration(), typeface);
        this.y = typefaceM;
        if (typefaceM == null) {
            typefaceM = this.z;
        }
        this.x = typefaceM;
        return true;
    }

    public final void o(int i) {
        ViewGroup viewGroup = this.a;
        hiy hiyVar = new hiy(viewGroup.getContext(), i);
        ColorStateList colorStateList = hiyVar.j;
        if (colorStateList != null) {
            this.o = colorStateList;
        }
        float f = hiyVar.k;
        if (f != 0.0f) {
            this.m = f;
        }
        ColorStateList colorStateList2 = hiyVar.a;
        if (colorStateList2 != null) {
            this.e0 = colorStateList2;
        }
        this.c0 = hiyVar.e;
        this.d0 = hiyVar.f;
        this.b0 = hiyVar.g;
        this.g0 = hiyVar.i;
        b74 b74Var = this.E;
        if (b74Var != null) {
            b74Var.d = true;
        }
        n030 n030Var = new n030(this);
        hiyVar.a();
        this.E = new b74(n030Var, hiyVar.n);
        hiyVar.c(viewGroup.getContext(), this.E);
        j(false);
    }

    public final boolean p(Typeface typeface) {
        b74 b74Var = this.E;
        if (b74Var != null) {
            b74Var.d = true;
        }
        if (this.C == typeface) {
            return false;
        }
        this.C = typeface;
        Typeface typefaceM = t41.m(this.a.getContext().getResources().getConfiguration(), typeface);
        this.B = typefaceM;
        if (typefaceM == null) {
            typefaceM = this.C;
        }
        this.A = typefaceM;
        return true;
    }

    public final void q(float f) {
        float f2;
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f != this.c) {
            this.c = f;
            boolean z = this.d;
            Rect rect = this.i;
            Rect rect2 = this.h;
            RectF rectF = this.j;
            if (z) {
                if (f < this.f) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = g(rect2.left, rect.left, f, this.V);
                rectF.top = g(this.r, this.s, f, this.V);
                rectF.right = g(rect2.right, rect.right, f, this.V);
                rectF.bottom = g(rect2.bottom, rect.bottom, f, this.V);
            }
            if (!this.d) {
                this.v = g(this.t, this.u, f, this.V);
                this.w = g(this.r, this.s, f, this.V);
                r(f);
                f2 = f;
            } else if (f < this.f) {
                this.v = this.t;
                this.w = this.r;
                r(0.0f);
                f2 = 0.0f;
            } else {
                this.v = this.u;
                this.w = this.s - Math.max(0, this.g);
                r(1.0f);
                f2 = 1.0f;
            }
            kbc kbcVar = ve1.b;
            this.k0 = 1.0f - g(0.0f, 1.0f, 1.0f - f, kbcVar);
            WeakHashMap weakHashMap = tj20.a;
            ViewGroup viewGroup = this.a;
            viewGroup.postInvalidateOnAnimation();
            this.l0 = g(1.0f, 0.0f, f, kbcVar);
            viewGroup.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.p;
            ColorStateList colorStateList2 = this.o;
            TextPaint textPaint = this.T;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f(colorStateList2), f2, f(this.p)));
            } else {
                textPaint.setColor(f(colorStateList));
            }
            float f3 = this.f0;
            float f4 = this.g0;
            if (f3 != f4) {
                textPaint.setLetterSpacing(g(f4, f3, f, kbcVar));
            } else {
                textPaint.setLetterSpacing(f3);
            }
            this.N = ve1.a(this.b0, this.X, f);
            this.O = ve1.a(this.c0, this.Y, f);
            this.P = ve1.a(this.d0, this.Z, f);
            int iA = a(f(this.e0), f, f(this.a0));
            this.Q = iA;
            textPaint.setShadowLayer(this.N, this.O, this.P, iA);
            if (this.d) {
                int alpha = textPaint.getAlpha();
                float f5 = this.f;
                textPaint.setAlpha((int) ((f <= f5 ? ve1.b(1.0f, 0.0f, this.e, f5, f) : ve1.b(0.0f, 1.0f, f5, 1.0f, f)) * alpha));
            }
            viewGroup.postInvalidateOnAnimation();
        }
    }

    public final void r(float f) {
        c(f, false);
        WeakHashMap weakHashMap = tj20.a;
        this.a.postInvalidateOnAnimation();
    }
}
