package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cl4 extends bmk implements Drawable.Callback, bky {
    public static final int[] d2 = {R.attr.state_enabled};
    public static final ShapeDrawable e2 = new ShapeDrawable(new OvalShape());
    public float A;
    public float A1;
    public float B;
    public float B1;
    public ColorStateList C;
    public final Context C1;
    public float D;
    public final Paint D1;
    public ColorStateList E;
    public final Paint.FontMetrics E1;
    public CharSequence F;
    public final RectF F1;
    public boolean G;
    public final PointF G1;
    public Drawable H;
    public final Path H1;
    public ColorStateList I;
    public final cky I1;
    public float J;
    public int J1;
    public boolean K;
    public int K1;
    public boolean L;
    public int L1;
    public Drawable M;
    public int M1;
    public RippleDrawable N;
    public int N1;
    public ColorStateList O;
    public int O1;
    public float P;
    public boolean P1;
    public SpannableStringBuilder Q;
    public int Q1;
    public boolean R;
    public int R1;
    public boolean S;
    public ColorFilter S1;
    public Drawable T;
    public PorterDuffColorFilter T1;
    public ColorStateList U;
    public ColorStateList U1;
    public sbl V;
    public PorterDuff.Mode V1;
    public sbl W;
    public int[] W1;
    public float X;
    public ColorStateList X1;
    public float Y;
    public WeakReference Y1;
    public float Z;
    public TextUtils.TruncateAt Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public float i1;
    public ColorStateList y;
    public float y1;
    public ColorStateList z;
    public float z1;

    public cl4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action);
        this.B = -1.0f;
        this.D1 = new Paint(1);
        this.E1 = new Paint.FontMetrics();
        this.F1 = new RectF();
        this.G1 = new PointF();
        this.H1 = new Path();
        this.R1 = 255;
        this.V1 = PorterDuff.Mode.SRC_IN;
        this.Y1 = new WeakReference(null);
        j(context);
        this.C1 = context;
        cky ckyVar = new cky(this);
        this.I1 = ckyVar;
        this.F = "";
        ckyVar.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = d2;
        setState(iArr);
        if (!Arrays.equals(this.W1, iArr)) {
            this.W1 = iArr;
            if (X()) {
                A(getState(), iArr);
            }
        }
        this.a2 = true;
        e2.setTint(-1);
    }

    public static void Y(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean x(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean y(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final boolean A(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.y;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.J1) : 0);
        boolean state = true;
        if (this.J1 != iC) {
            this.J1 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.z;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.K1) : 0);
        if (this.K1 != iC2) {
            this.K1 = iC2;
            zOnStateChange = true;
        }
        int iB = r05.b(iC2, iC);
        if ((this.L1 != iB) | (this.b.c == null)) {
            this.L1 = iB;
            m(ColorStateList.valueOf(iB));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.C;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.M1) : 0;
        if (this.M1 != colorForState) {
            this.M1 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.X1 == null || !j740.U(iArr)) ? 0 : this.X1.getColorForState(iArr, this.N1);
        if (this.N1 != colorForState2) {
            this.N1 = colorForState2;
        }
        hiy hiyVar = this.I1.f;
        int colorForState3 = (hiyVar == null || (colorStateList = hiyVar.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.O1);
        if (this.O1 != colorForState3) {
            this.O1 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (state2[i] != 16842912) {
                        i++;
                    } else if (this.R) {
                        z = true;
                        break;
                    }
                }
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        if (this.P1 == z || this.T == null) {
            z2 = false;
        } else {
            float fU = u();
            this.P1 = z;
            if (fU != u()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.U1;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.Q1) : 0;
        if (this.Q1 != colorForState4) {
            this.Q1 = colorForState4;
            ColorStateList colorStateList6 = this.U1;
            PorterDuff.Mode mode = this.V1;
            this.T1 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (y(this.H)) {
            state |= this.H.setState(iArr);
        }
        if (y(this.T)) {
            state |= this.T.setState(iArr);
        }
        if (y(this.M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.M.setState(iArr3);
        }
        if (y(this.N)) {
            state |= this.N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            z();
        }
        return state;
    }

    public final void B(boolean z) {
        if (this.R != z) {
            this.R = z;
            float fU = u();
            if (!z && this.P1) {
                this.P1 = false;
            }
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void C(Drawable drawable) {
        if (this.T != drawable) {
            float fU = u();
            this.T = drawable;
            float fU2 = u();
            Y(this.T);
            s(this.T);
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void D(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (this.S && (drawable = this.T) != null && this.R) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void E(boolean z) {
        if (this.S != z) {
            boolean zV = V();
            this.S = z;
            boolean zV2 = V();
            if (zV != zV2) {
                Drawable drawable = this.T;
                if (zV2) {
                    s(drawable);
                } else {
                    Y(drawable);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void F(float f) {
        if (this.B != f) {
            this.B = f;
            q6s q6sVarG = this.b.a.g();
            q6sVarG.e = new v0(f);
            q6sVarG.f = new v0(f);
            q6sVarG.g = new v0(f);
            q6sVarG.h = new v0(f);
            setShapeAppearanceModel(q6sVarG.a());
        }
    }

    public final void G(Drawable drawable) {
        Drawable drawable2 = this.H;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fU = u();
            this.H = drawable != null ? drawable.mutate() : null;
            float fU2 = u();
            Y(drawable2);
            if (W()) {
                s(this.H);
            }
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void H(float f) {
        if (this.J != f) {
            float fU = u();
            this.J = f;
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void I(ColorStateList colorStateList) {
        this.K = true;
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (W()) {
                this.H.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void J(boolean z) {
        if (this.G != z) {
            boolean zW = W();
            this.G = z;
            boolean zW2 = W();
            if (zW != zW2) {
                Drawable drawable = this.H;
                if (zW2) {
                    s(drawable);
                } else {
                    Y(drawable);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void K(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (this.c2) {
                amk amkVar = this.b;
                if (amkVar.d != colorStateList) {
                    amkVar.d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void L(float f) {
        if (this.D != f) {
            this.D = f;
            this.D1.setStrokeWidth(f);
            if (this.c2) {
                this.b.j = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void M(Drawable drawable) {
        Drawable drawable2 = this.M;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fV = v();
            this.M = drawable != null ? drawable.mutate() : null;
            this.N = new RippleDrawable(j740.T(this.E), this.M, e2);
            float fV2 = v();
            Y(drawable2);
            if (X()) {
                s(this.M);
            }
            invalidateSelf();
            if (fV != fV2) {
                z();
            }
        }
    }

    public final void N(float f) {
        if (this.A1 != f) {
            this.A1 = f;
            invalidateSelf();
            if (X()) {
                z();
            }
        }
    }

    public final void O(float f) {
        if (this.P != f) {
            this.P = f;
            invalidateSelf();
            if (X()) {
                z();
            }
        }
    }

    public final void P(float f) {
        if (this.z1 != f) {
            this.z1 = f;
            invalidateSelf();
            if (X()) {
                z();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (X()) {
                this.M.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void R(boolean z) {
        if (this.L != z) {
            boolean zX = X();
            this.L = z;
            boolean zX2 = X();
            if (zX != zX2) {
                Drawable drawable = this.M;
                if (zX2) {
                    s(drawable);
                } else {
                    Y(drawable);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void S(float f) {
        if (this.Z != f) {
            float fU = u();
            this.Z = f;
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void T(float f) {
        if (this.Y != f) {
            float fU = u();
            this.Y = f;
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void U(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            this.X1 = null;
            onStateChange(getState());
        }
    }

    public final boolean V() {
        return this.S && this.T != null && this.P1;
    }

    public final boolean W() {
        return this.G && this.H != null;
    }

    public final boolean X() {
        return this.L && this.M != null;
    }

    @Override // defpackage.bky
    public final void a() {
        z();
        invalidateSelf();
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int iSaveLayerAlpha;
        int i2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.R1) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z = this.c2;
        Paint paint = this.D1;
        RectF rectF = this.F1;
        if (!z) {
            paint.setColor(this.J1);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, w(), w(), paint);
        }
        if (!this.c2) {
            paint.setColor(this.K1);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.S1;
            if (colorFilter == null) {
                colorFilter = this.T1;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, w(), w(), paint);
        }
        if (this.c2) {
            super.draw(canvas);
        }
        if (this.D > 0.0f && !this.c2) {
            paint.setColor(this.M1);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.c2) {
                ColorFilter colorFilter2 = this.S1;
                if (colorFilter2 == null) {
                    colorFilter2 = this.T1;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f = bounds.left;
            float f2 = this.D / 2.0f;
            rectF.set(f + f2, bounds.top + f2, bounds.right - f2, bounds.bottom - f2);
            float f3 = this.B - (this.D / 2.0f);
            canvas2.drawRoundRect(rectF, f3, f3, paint);
        }
        paint.setColor(this.N1);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.c2) {
            RectF rectF2 = new RectF(bounds);
            amk amkVar = this.b;
            swv swvVar = amkVar.a;
            float f4 = amkVar.i;
            c6j c6jVar = this.r;
            hag hagVar = this.s;
            Path path = this.H1;
            hagVar.a(swvVar, f4, rectF2, c6jVar, path);
            e(canvas2, paint, path, this.b.a, g());
        } else {
            canvas2.drawRoundRect(rectF, w(), w(), paint);
        }
        if (W()) {
            t(bounds, rectF);
            float f5 = rectF.left;
            float f6 = rectF.top;
            canvas2.translate(f5, f6);
            this.H.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.H.draw(canvas2);
            canvas2.translate(-f5, -f6);
        }
        if (V()) {
            t(bounds, rectF);
            float f7 = rectF.left;
            float f8 = rectF.top;
            canvas2.translate(f7, f8);
            this.T.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.T.draw(canvas2);
            canvas2.translate(-f7, -f8);
        }
        if (this.a2 && this.F != null) {
            PointF pointF = this.G1;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.F;
            cky ckyVar = this.I1;
            if (charSequence != null) {
                float fU = u() + this.X + this.i1;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fU;
                } else {
                    pointF.x = bounds.right - fU;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = ckyVar.a;
                Paint.FontMetrics fontMetrics = this.E1;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.F != null) {
                float fU2 = u() + this.X + this.i1;
                float fV = v() + this.B1 + this.y1;
                int layoutDirection = getLayoutDirection();
                int i3 = bounds.left;
                if (layoutDirection == 0) {
                    rectF.left = i3 + fU2;
                    rectF.right = bounds.right - fV;
                } else {
                    rectF.left = i3 + fV;
                    rectF.right = bounds.right - fU2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            hiy hiyVar = ckyVar.f;
            TextPaint textPaint2 = ckyVar.a;
            if (hiyVar != null) {
                textPaint2.drawableState = getState();
                ckyVar.f.e(this.C1, textPaint2, ckyVar.b);
            }
            textPaint2.setTextAlign(align);
            boolean z2 = Math.round(ckyVar.c(this.F.toString())) > Math.round(rectF.width());
            if (z2) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i2 = iSave;
            } else {
                i2 = 0;
            }
            CharSequence charSequenceEllipsize = this.F;
            if (z2 && this.Z1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.Z1);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i2);
            }
        }
        if (X()) {
            rectF.setEmpty();
            if (X()) {
                float f9 = this.B1 + this.A1;
                if (getLayoutDirection() == 0) {
                    float f10 = bounds.right - f9;
                    rectF.right = f10;
                    rectF.left = f10 - this.P;
                } else {
                    float f11 = bounds.left + f9;
                    rectF.left = f11;
                    rectF.right = f11 + this.P;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f12 = this.P;
                float f13 = fExactCenterY - (f12 / 2.0f);
                rectF.top = f13;
                rectF.bottom = f13 + f12;
            }
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas2.translate(f14, f15);
            this.M.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.N.setBounds(this.M.getBounds());
            this.N.jumpToCurrentState();
            this.N.draw(canvas2);
            canvas2.translate(-f14, -f15);
        }
        if (this.R1 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.R1;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.S1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(v() + this.I1.c(this.F.toString()) + u() + this.X + this.i1 + this.y1 + this.B1), this.b2);
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.c2) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.A, this.B);
        } else {
            outline.setRoundRect(bounds, this.B);
            outline2 = outline;
        }
        outline2.setAlpha(this.R1 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (x(this.y) || x(this.z) || x(this.C)) {
            return true;
        }
        hiy hiyVar = this.I1.f;
        if (hiyVar == null || (colorStateList = hiyVar.j) == null || !colorStateList.isStateful()) {
            return (this.S && this.T != null && this.R) || y(this.H) || y(this.T) || x(this.U1);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (W()) {
            zOnLayoutDirectionChanged |= this.H.setLayoutDirection(i);
        }
        if (V()) {
            zOnLayoutDirectionChanged |= this.T.setLayoutDirection(i);
        }
        if (X()) {
            zOnLayoutDirectionChanged |= this.M.setLayoutDirection(i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (W()) {
            zOnLevelChange |= this.H.setLevel(i);
        }
        if (V()) {
            zOnLevelChange |= this.T.setLevel(i);
        }
        if (X()) {
            zOnLevelChange |= this.M.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.c2) {
            super.onStateChange(iArr);
        }
        return A(iArr, this.W1);
    }

    public final void s(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.M) {
            if (drawable.isStateful()) {
                drawable.setState(this.W1);
            }
            drawable.setTintList(this.O);
            return;
        }
        Drawable drawable2 = this.H;
        if (drawable == drawable2 && this.K) {
            drawable2.setTintList(this.I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.R1 != i) {
            this.R1 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.S1 != colorFilter) {
            this.S1 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.U1 != colorStateList) {
            this.U1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.bmk, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.V1 != mode) {
            this.V1 = mode;
            ColorStateList colorStateList = this.U1;
            this.T1 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (W()) {
            visible |= this.H.setVisible(z, z2);
        }
        if (V()) {
            visible |= this.T.setVisible(z, z2);
        }
        if (X()) {
            visible |= this.M.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void t(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (W() || V()) {
            float f = this.X + this.Y;
            Drawable drawable = this.P1 ? this.T : this.H;
            float intrinsicWidth = this.J;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.P1 ? this.T : this.H;
            float fCeil = this.J;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(ga20.d(24, this.C1));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float u() {
        if (!W() && !V()) {
            return 0.0f;
        }
        float f = this.Y;
        Drawable drawable = this.P1 ? this.T : this.H;
        float intrinsicWidth = this.J;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.Z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final float v() {
        if (X()) {
            return this.z1 + this.P + this.A1;
        }
        return 0.0f;
    }

    public final float w() {
        return this.c2 ? h() : this.B;
    }

    public final void z() {
        Chip chip = (Chip) this.Y1.get();
        if (chip != null) {
            chip.b(chip.q);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }
}
