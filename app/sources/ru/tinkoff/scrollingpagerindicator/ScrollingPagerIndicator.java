package ru.tinkoff.scrollingpagerindicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import com.alltrails.alltrails.R;
import defpackage.bwr;
import defpackage.c86;
import defpackage.il8;
import defpackage.k530;
import defpackage.lks;
import defpackage.mks;
import defpackage.wg3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ScrollingPagerIndicator extends View {
    public int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public SparseArray m;
    public int n;
    public final Paint o;
    public final ArgbEvaluator p;
    public int q;
    public int r;
    public final Drawable s;
    public final Drawable t;
    public boolean u;
    public c86 v;
    public il8 w;
    public boolean x;
    public boolean y;

    public ScrollingPagerIndicator(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, R.attr.scrollingPagerIndicatorStyle);
        this.p = new ArgbEvaluator();
        this.x = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bwr.a, R.attr.scrollingPagerIndicatorStyle, R.style.ScrollingPagerIndicator);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.q = color;
        this.r = typedArrayObtainStyledAttributes.getColor(2, color);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.d = dimensionPixelSize;
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        this.c = dimensionPixelSize2 <= dimensionPixelSize ? dimensionPixelSize2 : -1;
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0) + dimensionPixelSize;
        this.u = typedArrayObtainStyledAttributes.getBoolean(8, false);
        int i = typedArrayObtainStyledAttributes.getInt(10, 0);
        setVisibleDotCount(i);
        this.h = typedArrayObtainStyledAttributes.getInt(11, 2);
        this.i = typedArrayObtainStyledAttributes.getInt(9, 0);
        this.s = typedArrayObtainStyledAttributes.getDrawable(6);
        this.t = typedArrayObtainStyledAttributes.getDrawable(7);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.o = paint;
        paint.setAntiAlias(true);
        if (isInEditMode()) {
            setDotCount(i);
            d(i / 2, 0.0f);
        }
    }

    private int getDotCount() {
        return (!this.u || this.n <= this.g) ? this.n : this.b;
    }

    public final void a(int i, float f) {
        int i2 = this.n;
        int i3 = this.g;
        if (i2 <= i3) {
            this.j = 0.0f;
            return;
        }
        boolean z = this.u;
        int i4 = this.f;
        if (z || i2 <= i3) {
            this.j = ((i4 * f) + c(this.b / 2)) - (this.k / 2.0f);
            return;
        }
        this.j = ((i4 * f) + c(i)) - (this.k / 2.0f);
        int i5 = this.g / 2;
        float fC = c((getDotCount() - 1) - i5);
        if ((this.k / 2.0f) + this.j < c(i5)) {
            this.j = c(i5) - (this.k / 2.0f);
            return;
        }
        float f2 = this.j;
        float f3 = this.k;
        if ((f3 / 2.0f) + f2 > fC) {
            this.j = fC - (f3 / 2.0f);
        }
    }

    public final void b(Object obj, il8 il8Var) {
        il8 il8Var2 = this.w;
        if (il8Var2 != null) {
            ((c) il8Var2.f).unregisterAdapterDataObserver((lks) il8Var2.h);
            ((RecyclerView) il8Var2.d).h0((mks) il8Var2.g);
            il8Var2.a = 0;
            this.w = null;
            this.v = null;
            this.x = true;
        }
        this.y = false;
        RecyclerView recyclerView = (RecyclerView) obj;
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            k530.f("Only LinearLayoutManager is supported");
            return;
        }
        if (recyclerView.getAdapter() == null) {
            k530.f("RecyclerView has not Adapter attached");
            return;
        }
        il8Var.e = (LinearLayoutManager) recyclerView.getLayoutManager();
        il8Var.d = recyclerView;
        c adapter = recyclerView.getAdapter();
        il8Var.f = adapter;
        il8Var.c = this;
        lks lksVar = new lks(il8Var, this);
        il8Var.h = lksVar;
        adapter.registerAdapterDataObserver(lksVar);
        setDotCount(((c) il8Var.f).getItemCount());
        il8Var.g();
        mks mksVar = new mks(il8Var, this);
        il8Var.g = mksVar;
        ((RecyclerView) il8Var.d).j(mksVar);
        this.w = il8Var;
        this.v = new c86(this, obj, il8Var, false, (byte) 6);
    }

    public final float c(int i) {
        return this.l + (i * this.f);
    }

    public final void d(int i, float f) {
        int i2;
        if (f < 0.0f || f > 1.0f) {
            k530.l("Offset must be [0, 1]");
            return;
        }
        if (i < 0 || (i != 0 && i >= this.n)) {
            wg3.m("page must be [0, adapter.getItemCount())");
            return;
        }
        if (!this.u || ((i2 = this.n) <= this.g && i2 > 1)) {
            this.m.clear();
            if (this.i == 0) {
                e(i, f);
                int i3 = this.n;
                if (i < i3 - 1) {
                    e(i + 1, 1.0f - f);
                } else if (i3 > 1) {
                    e(0, 1.0f - f);
                }
            } else {
                e(i - 1, f);
                e(i, 1.0f - f);
            }
            invalidate();
        }
        if (this.i == 0) {
            a(i, f);
        } else {
            a(i - 1, f);
        }
        invalidate();
    }

    public final void e(int i, float f) {
        if (this.m == null || getDotCount() == 0) {
            return;
        }
        float fAbs = 1.0f - Math.abs(f);
        SparseArray sparseArray = this.m;
        if (fAbs == 0.0f) {
            sparseArray.remove(i);
        } else {
            sparseArray.put(i, Float.valueOf(fAbs));
        }
    }

    public int getDotColor() {
        return this.q;
    }

    public int getOrientation() {
        return this.i;
    }

    public int getSelectedDotColor() {
        return this.r;
    }

    public int getVisibleDotCount() {
        return this.g;
    }

    public int getVisibleDotThreshold() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6 A[PHI: r3
  0x00f6: PHI (r3v15 float) = (r3v14 float), (r3v18 float) binds: [B:60:0x00f4, B:52:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        float fFloatValue;
        Drawable drawable;
        float f;
        int dotCount = getDotCount();
        if (dotCount < this.h) {
            return;
        }
        int i3 = this.e;
        int i4 = this.d;
        int i5 = this.f;
        float f2 = (((i3 - i4) / 2) + i5) * 0.7f;
        float f3 = i3 / 2;
        float f4 = i5 * 0.85714287f;
        float f5 = this.j;
        int i6 = ((int) (f5 - this.l)) / i5;
        int iC = (((int) ((f5 + this.k) - c(i6))) / i5) + i6;
        if (i6 == 0 && iC + 1 > dotCount) {
            iC = dotCount - 1;
        }
        int i7 = i6;
        while (i7 <= iC) {
            float fC = c(i7);
            float f6 = this.j;
            if (fC >= f6) {
                float f7 = this.k;
                if (fC < f6 + f7) {
                    if (!this.u || this.n <= this.g) {
                        Float f8 = (Float) this.m.get(i7);
                        if (f8 != null) {
                            fFloatValue = f8.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                    } else {
                        float f9 = (f7 / 2.0f) + f6;
                        if (fC >= f9 - f4 && fC <= f9) {
                            fFloatValue = ((fC - f9) + f4) / f4;
                        } else if (fC <= f9 || fC >= f9 + f4) {
                            fFloatValue = 0.0f;
                        } else {
                            fFloatValue = 1.0f - ((fC - f9) / f4);
                        }
                    }
                    float f10 = ((i3 - i4) * fFloatValue) + i4;
                    i = dotCount;
                    if (this.n > this.g) {
                        float f11 = (this.u || !(i7 == 0 || i7 == i + (-1))) ? f2 : f3;
                        int width = getWidth();
                        i2 = i3;
                        if (this.i == 1) {
                            width = getHeight();
                        }
                        float f12 = this.j;
                        float f13 = fC - f12;
                        int i8 = this.c;
                        if (f13 < f11) {
                            f = ((fC - f12) * f10) / f11;
                            if (f <= i8) {
                                f10 = i8;
                            } else if (f < f10) {
                                f10 = f;
                            }
                        } else {
                            float f14 = width;
                            if (fC - f12 > f14 - f11) {
                                f = ((((-fC) + f12) + f14) * f10) / f11;
                                if (f <= i8) {
                                    f10 = i8;
                                } else if (f < f10) {
                                    f10 = f;
                                }
                            }
                        }
                    } else {
                        i2 = i3;
                    }
                    int iIntValue = ((Integer) this.p.evaluate(fFloatValue, Integer.valueOf(this.q), Integer.valueOf(this.r))).intValue();
                    Paint paint = this.o;
                    paint.setColor(iIntValue);
                    if (i7 == i6) {
                        drawable = this.s;
                    } else {
                        drawable = i7 == iC ? this.t : null;
                    }
                    int i9 = this.i;
                    if (drawable != null) {
                        if (i9 == 0) {
                            drawable.setBounds((int) ((fC - this.j) - (i2 / 2)), (getMeasuredHeight() / 2) - (i2 / 2), (int) ((fC - this.j) + (i2 / 2)), (i2 / 2) + (getMeasuredHeight() / 2));
                        } else {
                            drawable.setBounds((getMeasuredWidth() / 2) - (i2 / 2), (int) ((fC - this.j) - (i2 / 2)), (i2 / 2) + (getMeasuredWidth() / 2), (int) ((fC - this.j) + (i2 / 2)));
                        }
                        drawable.setTint(paint.getColor());
                        drawable.draw(canvas);
                    } else if (i9 == 0) {
                        float width2 = fC - this.j;
                        if (this.x && getLayoutDirection() == 1) {
                            width2 = getWidth() - width2;
                        }
                        canvas.drawCircle(width2, getMeasuredHeight() / 2, f10 / 2.0f, paint);
                    } else {
                        canvas.drawCircle(getMeasuredWidth() / 2, fC - this.j, f10 / 2.0f, paint);
                    }
                } else {
                    i = dotCount;
                    i2 = i3;
                }
            } else {
                i = dotCount;
                i2 = i3;
            }
            i7++;
            dotCount = i;
            i3 = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int mode;
        int size;
        int i5;
        int mode2;
        int size2;
        int i6 = this.i;
        int i7 = this.f;
        int iMin = this.e;
        if (i6 != 0) {
            if (!isInEditMode()) {
                i3 = this.n;
                if (i3 >= this.g) {
                    i4 = (int) this.k;
                }
                mode = View.MeasureSpec.getMode(i);
                size = View.MeasureSpec.getSize(i);
                if (mode != Integer.MIN_VALUE) {
                    iMin = Math.min(iMin, size);
                } else if (mode == 1073741824) {
                }
                setMeasuredDimension(iMin, i4);
            }
            i3 = this.g;
            i4 = ((i3 - 1) * i7) + iMin;
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                iMin = Math.min(iMin, size);
            } else if (mode == 1073741824) {
            }
            setMeasuredDimension(iMin, i4);
        }
        if (isInEditMode()) {
            i5 = this.g;
        } else {
            i5 = this.n;
            if (i5 >= this.g) {
                size = (int) this.k;
            }
            mode2 = View.MeasureSpec.getMode(i2);
            size2 = View.MeasureSpec.getSize(i2);
            if (mode2 != Integer.MIN_VALUE) {
                iMin = Math.min(iMin, size2);
            } else if (mode2 == 1073741824) {
                iMin = size2;
            }
            i4 = iMin;
        }
        size = ((i5 - 1) * i7) + iMin;
        mode2 = View.MeasureSpec.getMode(i2);
        size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            iMin = Math.min(iMin, size2);
        } else if (mode2 == 1073741824) {
            iMin = size2;
        }
        i4 = iMin;
        iMin = size;
        setMeasuredDimension(iMin, i4);
    }

    public void setAutoRtl(boolean z) {
        this.x = z;
        invalidate();
    }

    public void setCurrentPosition(int i) {
        if (i != 0 && (i < 0 || i >= this.n)) {
            wg3.m("Position must be [0, adapter.getItemCount()]");
            return;
        }
        if (this.n == 0) {
            return;
        }
        a(i, 0.0f);
        if (!this.u || this.n < this.g) {
            this.m.clear();
            this.m.put(i, Float.valueOf(1.0f));
            invalidate();
        }
    }

    public void setDotColor(int i) {
        this.q = i;
        invalidate();
    }

    public void setDotCount(int i) {
        if (this.n == i && this.y) {
            return;
        }
        this.n = i;
        this.y = true;
        this.m = new SparseArray();
        if (i < this.h) {
            requestLayout();
            invalidate();
            return;
        }
        boolean z = this.u;
        int i2 = this.e;
        this.l = (!z || this.n <= this.g) ? i2 / 2 : 0.0f;
        this.k = ((this.g - 1) * this.f) + i2;
        requestLayout();
        invalidate();
    }

    public void setLooped(boolean z) throws Throwable {
        this.u = z;
        c86 c86Var = this.v;
        if (c86Var != null) {
            c86Var.run();
            invalidate();
        }
        invalidate();
    }

    public void setOrientation(int i) throws Throwable {
        this.i = i;
        c86 c86Var = this.v;
        if (c86Var == null) {
            requestLayout();
        } else if (c86Var != null) {
            c86Var.run();
            invalidate();
        }
    }

    public void setSelectedDotColor(int i) {
        this.r = i;
        invalidate();
    }

    public void setVisibleDotCount(int i) throws Throwable {
        if (i % 2 == 0) {
            k530.l("visibleDotCount must be odd");
            return;
        }
        this.g = i;
        this.b = i + 2;
        c86 c86Var = this.v;
        if (c86Var == null) {
            requestLayout();
        } else if (c86Var != null) {
            c86Var.run();
            invalidate();
        }
    }

    public void setVisibleDotThreshold(int i) throws Throwable {
        this.h = i;
        c86 c86Var = this.v;
        if (c86Var == null) {
            requestLayout();
        } else if (c86Var != null) {
            c86Var.run();
            invalidate();
        }
    }

    public ScrollingPagerIndicator(Context context) {
        this(context, null);
    }
}
