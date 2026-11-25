package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import ch.qos.logback.classic.Level;
import defpackage.a86;
import defpackage.c96;
import defpackage.ct10;
import defpackage.dwr;
import defpackage.g5w;
import defpackage.i76;
import defpackage.l86;
import defpackage.ldf;
import defpackage.o13;
import defpackage.o76;
import defpackage.q76;
import defpackage.r76;
import defpackage.s76;
import defpackage.v86;
import defpackage.w86;
import defpackage.x86;
import defpackage.xci;
import defpackage.y76;
import defpackage.z76;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static g5w q;
    public final SparseArray b;
    public final ArrayList c;
    public final x86 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public l86 k;
    public a86 l;
    public int m;
    public HashMap n;
    public final SparseArray o;
    public final s76 p;

    public ConstraintLayout(Context context) {
        super(context);
        this.b = new SparseArray();
        this.c = new ArrayList(4);
        this.d = new x86();
        this.e = 0;
        this.f = 0;
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MAX_VALUE;
        this.i = true;
        this.j = 257;
        this.k = null;
        this.l = null;
        this.m = -1;
        this.n = new HashMap();
        this.o = new SparseArray();
        this.p = new s76(this, this);
        j(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static g5w getSharedValues() {
        g5w g5wVar = q;
        if (g5wVar != null) {
            return g5wVar;
        }
        g5w g5wVar2 = new g5w();
        q = g5wVar2;
        return g5wVar2;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0171  */
    /* JADX WARN: Code duplicated, block: B:78:0x0179  */
    public final void a(boolean z, View view, w86 w86Var, r76 r76Var, SparseArray sparseArray) {
        w86 w86Var2;
        w86 w86Var3;
        w86 w86Var4;
        w86 w86Var5;
        r76 r76Var2;
        float f;
        int i;
        w86 w86Var6 = w86Var;
        r76Var.a();
        w86Var6.i0 = view.getVisibility();
        w86Var6.h0 = view;
        if (view instanceof o76) {
            ((o76) view).j(w86Var6, this.d.z0);
        }
        if (r76Var.d0) {
            ldf ldfVar = (ldf) w86Var6;
            int i2 = r76Var.m0;
            int i3 = r76Var.n0;
            float f2 = r76Var.o0;
            if (f2 != -1.0f) {
                if (f2 > -1.0f) {
                    ldfVar.u0 = f2;
                    ldfVar.v0 = -1;
                    ldfVar.w0 = -1;
                    return;
                }
                return;
            }
            if (i2 != -1) {
                if (i2 > -1) {
                    ldfVar.u0 = -1.0f;
                    ldfVar.v0 = i2;
                    ldfVar.w0 = -1;
                    return;
                }
                return;
            }
            if (i3 == -1 || i3 <= -1) {
                return;
            }
            ldfVar.u0 = -1.0f;
            ldfVar.v0 = -1;
            ldfVar.w0 = i3;
            return;
        }
        int i4 = r76Var.f0;
        int i5 = r76Var.g0;
        int i6 = r76Var.h0;
        int i7 = r76Var.i0;
        int i8 = r76Var.j0;
        int i9 = r76Var.k0;
        float f3 = r76Var.l0;
        int i10 = r76Var.p;
        if (i10 != -1) {
            w86 w86Var7 = (w86) sparseArray.get(i10);
            if (w86Var7 != null) {
                float f4 = r76Var.r;
                int i11 = r76Var.q;
                i76 i76Var = i76.CENTER;
                w86Var6.x(i76Var, w86Var7, i76Var, i11, 0);
                w86Var6.E = f4;
            }
            r76Var2 = r76Var;
        } else {
            if (i4 != -1) {
                w86 w86Var8 = (w86) sparseArray.get(i4);
                if (w86Var8 != null) {
                    i76 i76Var2 = i76.LEFT;
                    w86Var6.x(i76Var2, w86Var8, i76Var2, ((ViewGroup.MarginLayoutParams) r76Var).leftMargin, i8);
                }
            } else if (i5 != -1 && (w86Var2 = (w86) sparseArray.get(i5)) != null) {
                w86Var.x(i76.LEFT, w86Var2, i76.RIGHT, ((ViewGroup.MarginLayoutParams) r76Var).leftMargin, i8);
            }
            if (i6 != -1) {
                w86 w86Var9 = (w86) sparseArray.get(i6);
                if (w86Var9 != null) {
                    w86Var.x(i76.RIGHT, w86Var9, i76.LEFT, ((ViewGroup.MarginLayoutParams) r76Var).rightMargin, i9);
                }
            } else if (i7 != -1 && (w86Var3 = (w86) sparseArray.get(i7)) != null) {
                i76 i76Var3 = i76.RIGHT;
                w86Var.x(i76Var3, w86Var3, i76Var3, ((ViewGroup.MarginLayoutParams) r76Var).rightMargin, i9);
            }
            int i12 = r76Var.i;
            if (i12 != -1) {
                w86 w86Var10 = (w86) sparseArray.get(i12);
                if (w86Var10 != null) {
                    i76 i76Var4 = i76.TOP;
                    w86Var.x(i76Var4, w86Var10, i76Var4, ((ViewGroup.MarginLayoutParams) r76Var).topMargin, r76Var.x);
                }
            } else {
                int i13 = r76Var.j;
                if (i13 != -1 && (w86Var4 = (w86) sparseArray.get(i13)) != null) {
                    w86Var.x(i76.TOP, w86Var4, i76.BOTTOM, ((ViewGroup.MarginLayoutParams) r76Var).topMargin, r76Var.x);
                }
            }
            int i14 = r76Var.k;
            if (i14 != -1) {
                w86 w86Var11 = (w86) sparseArray.get(i14);
                if (w86Var11 != null) {
                    w86Var.x(i76.BOTTOM, w86Var11, i76.TOP, ((ViewGroup.MarginLayoutParams) r76Var).bottomMargin, r76Var.z);
                }
            } else {
                int i15 = r76Var.l;
                if (i15 != -1 && (w86Var5 = (w86) sparseArray.get(i15)) != null) {
                    i76 i76Var5 = i76.BOTTOM;
                    w86Var.x(i76Var5, w86Var5, i76Var5, ((ViewGroup.MarginLayoutParams) r76Var).bottomMargin, r76Var.z);
                }
            }
            int i16 = r76Var.m;
            if (i16 != -1) {
                r76Var2 = r76Var;
                o(w86Var, r76Var2, sparseArray, i16, i76.BASELINE);
            } else {
                r76Var2 = r76Var;
                int i17 = r76Var2.n;
                if (i17 != -1) {
                    o(w86Var, r76Var2, sparseArray, i17, i76.TOP);
                } else {
                    int i18 = r76Var2.o;
                    if (i18 != -1) {
                        o(w86Var, r76Var2, sparseArray, i18, i76.BOTTOM);
                        w86Var6 = w86Var;
                    }
                    if (f3 >= 0.0f) {
                        w86Var6.f0 = f3;
                    }
                    f = r76Var2.F;
                    if (f >= 0.0f) {
                        w86Var6.g0 = f;
                    }
                }
            }
            w86Var6 = w86Var;
            if (f3 >= 0.0f) {
                w86Var6.f0 = f3;
            }
            f = r76Var2.F;
            if (f >= 0.0f) {
                w86Var6.g0 = f;
            }
        }
        if (z && ((i = r76Var2.T) != -1 || r76Var2.U != -1)) {
            int i19 = r76Var2.U;
            w86Var6.a0 = i;
            w86Var6.b0 = i19;
        }
        if (r76Var2.a0) {
            w86Var6.P(v86.FIXED);
            w86Var6.T(((ViewGroup.MarginLayoutParams) r76Var2).width);
            if (((ViewGroup.MarginLayoutParams) r76Var2).width == -2) {
                w86Var6.P(v86.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) r76Var2).width == -1) {
            if (r76Var2.W) {
                w86Var6.P(v86.MATCH_CONSTRAINT);
            } else {
                w86Var6.P(v86.MATCH_PARENT);
            }
            w86Var6.k(i76.LEFT).g = ((ViewGroup.MarginLayoutParams) r76Var2).leftMargin;
            w86Var6.k(i76.RIGHT).g = ((ViewGroup.MarginLayoutParams) r76Var2).rightMargin;
        } else {
            w86Var6.P(v86.MATCH_CONSTRAINT);
            w86Var6.T(0);
        }
        if (r76Var2.b0) {
            w86Var6.R(v86.FIXED);
            w86Var6.O(((ViewGroup.MarginLayoutParams) r76Var2).height);
            if (((ViewGroup.MarginLayoutParams) r76Var2).height == -2) {
                w86Var6.R(v86.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) r76Var2).height == -1) {
            if (r76Var2.X) {
                w86Var6.R(v86.MATCH_CONSTRAINT);
            } else {
                w86Var6.R(v86.MATCH_PARENT);
            }
            w86Var6.k(i76.TOP).g = ((ViewGroup.MarginLayoutParams) r76Var2).topMargin;
            w86Var6.k(i76.BOTTOM).g = ((ViewGroup.MarginLayoutParams) r76Var2).bottomMargin;
        } else {
            w86Var6.R(v86.MATCH_CONSTRAINT);
            w86Var6.O(0);
        }
        w86Var6.L(r76Var2.G);
        float f5 = r76Var2.H;
        float[] fArr = w86Var6.n0;
        fArr[0] = f5;
        fArr[1] = r76Var2.I;
        w86Var6.l0 = r76Var2.J;
        w86Var6.m0 = r76Var2.K;
        int i20 = r76Var2.Z;
        if (i20 >= 0 && i20 <= 3) {
            w86Var6.r = i20;
        }
        w86Var6.Q(r76Var2.L, r76Var2.N, r76Var2.P, r76Var2.R);
        w86Var6.S(r76Var2.M, r76Var2.O, r76Var2.Q, r76Var2.S);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof r76;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.c;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((o76) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public final w86 f(View view) {
        if (view == this) {
            return this.d;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof r76) {
            return ((r76) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof r76) {
            return ((r76) view.getLayoutParams()).p0;
        }
        return null;
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.i = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new r76();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        r76 r76Var = new r76(context, attributeSet);
        r76Var.a = -1;
        r76Var.b = -1;
        r76Var.c = -1.0f;
        r76Var.d = true;
        r76Var.e = -1;
        r76Var.f = -1;
        r76Var.g = -1;
        r76Var.h = -1;
        r76Var.i = -1;
        r76Var.j = -1;
        r76Var.k = -1;
        r76Var.l = -1;
        r76Var.m = -1;
        r76Var.n = -1;
        r76Var.o = -1;
        r76Var.p = -1;
        r76Var.q = 0;
        r76Var.r = 0.0f;
        r76Var.s = -1;
        r76Var.t = -1;
        r76Var.u = -1;
        r76Var.v = -1;
        r76Var.w = Level.ALL_INT;
        r76Var.x = Level.ALL_INT;
        r76Var.y = Level.ALL_INT;
        r76Var.z = Level.ALL_INT;
        r76Var.A = Level.ALL_INT;
        r76Var.B = Level.ALL_INT;
        r76Var.C = Level.ALL_INT;
        r76Var.D = 0;
        r76Var.E = 0.5f;
        r76Var.F = 0.5f;
        r76Var.G = null;
        r76Var.H = -1.0f;
        r76Var.I = -1.0f;
        r76Var.J = 0;
        r76Var.K = 0;
        r76Var.L = 0;
        r76Var.M = 0;
        r76Var.N = 0;
        r76Var.O = 0;
        r76Var.P = 0;
        r76Var.Q = 0;
        r76Var.R = 1.0f;
        r76Var.S = 1.0f;
        r76Var.T = -1;
        r76Var.U = -1;
        r76Var.V = -1;
        r76Var.W = false;
        r76Var.X = false;
        r76Var.Y = null;
        r76Var.Z = 0;
        r76Var.a0 = true;
        r76Var.b0 = true;
        r76Var.c0 = false;
        r76Var.d0 = false;
        r76Var.e0 = false;
        r76Var.f0 = -1;
        r76Var.g0 = -1;
        r76Var.h0 = -1;
        r76Var.i0 = -1;
        r76Var.j0 = Level.ALL_INT;
        r76Var.k0 = Level.ALL_INT;
        r76Var.l0 = 0.5f;
        r76Var.p0 = new w86();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dwr.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = q76.a.get(index);
            switch (i2) {
                case 1:
                    r76Var.V = typedArrayObtainStyledAttributes.getInt(index, r76Var.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.p);
                    r76Var.p = resourceId;
                    if (resourceId == -1) {
                        r76Var.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    r76Var.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.q);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, r76Var.r) % 360.0f;
                    r76Var.r = f;
                    if (f < 0.0f) {
                        r76Var.r = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    r76Var.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r76Var.a);
                    break;
                case 6:
                    r76Var.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r76Var.b);
                    break;
                case 7:
                    r76Var.c = typedArrayObtainStyledAttributes.getFloat(index, r76Var.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.e);
                    r76Var.e = resourceId2;
                    if (resourceId2 == -1) {
                        r76Var.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.f);
                    r76Var.f = resourceId3;
                    if (resourceId3 == -1) {
                        r76Var.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.g);
                    r76Var.g = resourceId4;
                    if (resourceId4 == -1) {
                        r76Var.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.h);
                    r76Var.h = resourceId5;
                    if (resourceId5 == -1) {
                        r76Var.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.i);
                    r76Var.i = resourceId6;
                    if (resourceId6 == -1) {
                        r76Var.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.j);
                    r76Var.j = resourceId7;
                    if (resourceId7 == -1) {
                        r76Var.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.k);
                    r76Var.k = resourceId8;
                    if (resourceId8 == -1) {
                        r76Var.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.l);
                    r76Var.l = resourceId9;
                    if (resourceId9 == -1) {
                        r76Var.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.m);
                    r76Var.m = resourceId10;
                    if (resourceId10 == -1) {
                        r76Var.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.s);
                    r76Var.s = resourceId11;
                    if (resourceId11 == -1) {
                        r76Var.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.t);
                    r76Var.t = resourceId12;
                    if (resourceId12 == -1) {
                        r76Var.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.u);
                    r76Var.u = resourceId13;
                    if (resourceId13 == -1) {
                        r76Var.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.v);
                    r76Var.v = resourceId14;
                    if (resourceId14 == -1) {
                        r76Var.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    r76Var.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.w);
                    break;
                case 22:
                    r76Var.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.x);
                    break;
                case 23:
                    r76Var.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.y);
                    break;
                case 24:
                    r76Var.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.z);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    r76Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.A);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    r76Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.B);
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    r76Var.W = typedArrayObtainStyledAttributes.getBoolean(index, r76Var.W);
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    r76Var.X = typedArrayObtainStyledAttributes.getBoolean(index, r76Var.X);
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    r76Var.E = typedArrayObtainStyledAttributes.getFloat(index, r76Var.E);
                    break;
                case 30:
                    r76Var.F = typedArrayObtainStyledAttributes.getFloat(index, r76Var.F);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    r76Var.L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    r76Var.M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    try {
                        r76Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r76Var.N) == -2) {
                            r76Var.N = -2;
                        }
                    }
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    try {
                        r76Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r76Var.P) == -2) {
                            r76Var.P = -2;
                        }
                    }
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    r76Var.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, r76Var.R));
                    r76Var.L = 2;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    try {
                        r76Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r76Var.O) == -2) {
                            r76Var.O = -2;
                        }
                    }
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    try {
                        r76Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r76Var.Q) == -2) {
                            r76Var.Q = -2;
                        }
                    }
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    r76Var.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, r76Var.S));
                    r76Var.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            l86.o(r76Var, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            r76Var.H = typedArrayObtainStyledAttributes.getFloat(index, r76Var.H);
                            break;
                        case 46:
                            r76Var.I = typedArrayObtainStyledAttributes.getFloat(index, r76Var.I);
                            break;
                        case 47:
                            r76Var.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            r76Var.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            r76Var.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r76Var.T);
                            break;
                        case 50:
                            r76Var.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r76Var.U);
                            break;
                        case 51:
                            r76Var.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.n);
                            r76Var.n = resourceId15;
                            if (resourceId15 == -1) {
                                r76Var.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, r76Var.o);
                            r76Var.o = resourceId16;
                            if (resourceId16 == -1) {
                                r76Var.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            r76Var.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.D);
                            break;
                        case 55:
                            r76Var.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r76Var.C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    l86.n(r76Var, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    l86.n(r76Var, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    r76Var.Z = typedArrayObtainStyledAttributes.getInt(index, r76Var.Z);
                                    break;
                                case 67:
                                    r76Var.d = typedArrayObtainStyledAttributes.getBoolean(index, r76Var.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        r76Var.a();
        return r76Var;
    }

    public int getMaxHeight() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.g;
    }

    public int getMinHeight() {
        return this.f;
    }

    public int getMinWidth() {
        return this.e;
    }

    public int getOptimizationLevel() {
        return this.d.H0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        x86 x86Var = this.d;
        if (x86Var.k == null) {
            int id2 = getId();
            if (id2 != -1) {
                x86Var.k = getContext().getResources().getResourceEntryName(id2);
            } else {
                x86Var.k = "parent";
            }
        }
        if (x86Var.k0 == null) {
            x86Var.k0 = x86Var.k;
            Log.v("ConstraintLayout", " setDebugName " + x86Var.k0);
        }
        for (w86 w86Var : x86Var.u0) {
            View view = (View) w86Var.h0;
            if (view != null) {
                if (w86Var.k == null && (id = view.getId()) != -1) {
                    w86Var.k = getContext().getResources().getResourceEntryName(id);
                }
                if (w86Var.k0 == null) {
                    w86Var.k0 = w86Var.k;
                    Log.v("ConstraintLayout", " setDebugName " + w86Var.k0);
                }
            }
        }
        x86Var.p(sb);
        return sb.toString();
    }

    public final void j(AttributeSet attributeSet, int i) {
        x86 x86Var = this.d;
        x86Var.h0 = this;
        s76 s76Var = this.p;
        x86Var.y0 = s76Var;
        x86Var.w0.g = s76Var;
        this.b.put(getId(), this);
        this.k = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, dwr.b, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                } else if (index == 17) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == 14) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 15) {
                    this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.h);
                } else if (index == 113) {
                    this.j = typedArrayObtainStyledAttributes.getInt(index, this.j);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            l(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.l = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        l86 l86Var = new l86();
                        this.k = l86Var;
                        l86Var.k(resourceId2, getContext());
                    } catch (Resources.NotFoundException unused2) {
                        this.k = null;
                    }
                    this.m = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        x86Var.H0 = this.j;
        xci.q = x86Var.d0(512);
    }

    public final boolean k() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void l(int i) {
        String str;
        Context context = getContext();
        a86 a86Var = new a86();
        a86Var.a = -1;
        a86Var.b = -1;
        a86Var.d = new SparseArray();
        a86Var.e = new SparseArray();
        a86Var.c = this;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            y76 y76Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                a86Var.b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                y76 y76Var2 = new y76(context, xml);
                                ((SparseArray) a86Var.d).put(y76Var2.a, y76Var2);
                                y76Var = y76Var2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                z76 z76Var = new z76(context, xml);
                                if (y76Var != null) {
                                    y76Var.a(z76Var);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        this.l = a86Var;
    }

    public final void m(int i, int i2, int i3, boolean z, int i4, boolean z2) {
        s76 s76Var = this.p;
        int i5 = s76Var.e;
        int iResolveSizeAndState = View.resolveSizeAndState(i3 + s76Var.d, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int iMin = Math.min(this.g, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.h, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab A[PHI: r11
  0x00ab: PHI (r11v5 v86) = (r11v4 v86), (r11v1 v86) binds: [B:33:0x00b7, B:29:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    public final void n(x86 x86Var, int i, int i2, int i3) {
        v86 v86Var;
        v86 v86Var2;
        int iMin;
        int iMax;
        int iMax2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i4 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        s76 s76Var = this.p;
        s76Var.b = iMax3;
        s76Var.c = iMax4;
        s76Var.d = paddingWidth;
        s76Var.e = i4;
        s76Var.f = i2;
        s76Var.g = i3;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if (k()) {
            iMax5 = iMax6;
        }
        int i5 = size - paddingWidth;
        int i6 = size2 - i4;
        int i7 = s76Var.e;
        int i8 = s76Var.d;
        v86 v86Var3 = v86.FIXED;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            v86Var = v86.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.e);
                v86 v86Var4 = v86Var;
                iMin = iMax;
                v86Var2 = v86Var4;
            } else {
                v86Var2 = v86Var;
                iMin = i5;
            }
        } else if (mode != 0) {
            iMin = mode != 1073741824 ? 0 : Math.min(this.g - i8, i5);
            v86Var2 = v86Var3;
        } else {
            v86Var = v86.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.e);
                v86 v86Var5 = v86Var;
                iMin = iMax;
                v86Var2 = v86Var5;
            } else {
                v86Var2 = v86Var;
                iMin = 0;
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            v86Var3 = v86.WRAP_CONTENT;
            iMax2 = childCount == 0 ? Math.max(0, this.f) : i6;
        } else if (mode2 == 0) {
            v86Var3 = v86.WRAP_CONTENT;
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f);
            } else {
                iMax2 = 0;
            }
        } else if (mode2 != 1073741824) {
            iMax2 = 0;
        } else {
            iMax2 = Math.min(this.h - i7, i6);
        }
        if (iMin != x86Var.s() || iMax2 != x86Var.m()) {
            x86Var.w0.c = true;
        }
        x86Var.a0 = 0;
        x86Var.b0 = 0;
        int i9 = this.g - i8;
        int[] iArr = x86Var.D;
        iArr[0] = i9;
        iArr[1] = this.h - i7;
        x86Var.d0 = 0;
        x86Var.e0 = 0;
        x86Var.P(v86Var2);
        x86Var.T(iMin);
        x86Var.R(v86Var3);
        x86Var.O(iMax2);
        int i10 = this.e - i8;
        if (i10 < 0) {
            x86Var.d0 = 0;
        } else {
            x86Var.d0 = i10;
        }
        int i11 = this.f - i7;
        if (i11 < 0) {
            x86Var.e0 = 0;
        } else {
            x86Var.e0 = i11;
        }
        x86Var.b0(i, mode, i5, mode2, i6, iMax5, iMax3);
    }

    public final void o(w86 w86Var, r76 r76Var, SparseArray sparseArray, int i, i76 i76Var) {
        View view = (View) this.b.get(i);
        w86 w86Var2 = (w86) sparseArray.get(i);
        if (w86Var2 == null || view == null || !(view.getLayoutParams() instanceof r76)) {
            return;
        }
        r76Var.c0 = true;
        i76 i76Var2 = i76.BASELINE;
        if (i76Var == i76Var2) {
            r76 r76Var2 = (r76) view.getLayoutParams();
            r76Var2.c0 = true;
            r76Var2.p0.F = true;
        }
        w86Var.k(i76Var2).b(w86Var2.k(i76Var), r76Var.D, r76Var.C, true);
        w86Var.F = true;
        w86Var.k(i76.TOP).j();
        w86Var.k(i76.BOTTOM).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            r76 r76Var = (r76) childAt.getLayoutParams();
            w86 w86Var = r76Var.p0;
            if (childAt.getVisibility() != 8 || r76Var.d0 || r76Var.e0 || zIsInEditMode) {
                int iT = w86Var.t();
                int iU = w86Var.u();
                childAt.layout(iT, iU, w86Var.s() + iT, w86Var.m() + iU);
            }
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((o76) arrayList.get(i6)).k();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        String str;
        int iF;
        w86 w86Var;
        boolean z2 = this.i;
        this.i = z2;
        if (!z2) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (getChildAt(i3).isLayoutRequested()) {
                    this.i = true;
                    break;
                }
            }
        }
        boolean zK = k();
        x86 x86Var = this.d;
        x86Var.z0 = zK;
        if (this.i) {
            this.i = false;
            int childCount2 = getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (getChildAt(i4).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i4++;
                }
            }
            if (z) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i5 = 0; i5 < childCount3; i5++) {
                    w86 w86VarF = f(getChildAt(i5));
                    if (w86VarF != null) {
                        w86VarF.E();
                    }
                }
                Object obj = null;
                SparseArray sparseArray = this.b;
                if (zIsInEditMode) {
                    for (int i6 = 0; i6 < childCount3; i6++) {
                        View childAt = getChildAt(i6);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (this.n == null) {
                                    this.n = new HashMap();
                                }
                                int iIndexOf = resourceName.indexOf("/");
                                this.n.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = (View) sparseArray.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                w86Var = viewFindViewById == this ? x86Var : viewFindViewById == null ? null : ((r76) viewFindViewById.getLayoutParams()).p0;
                            }
                            w86Var.k0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.m != -1) {
                    for (int i7 = 0; i7 < childCount3; i7++) {
                        getChildAt(i7).getId();
                    }
                }
                l86 l86Var = this.k;
                if (l86Var != null) {
                    l86Var.c(this);
                }
                x86Var.u0.clear();
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                if (size > 0) {
                    int i8 = 0;
                    while (i8 < size) {
                        o76 o76Var = (o76) arrayList.get(i8);
                        HashMap map = o76Var.h;
                        if (o76Var.isInEditMode()) {
                            o76Var.setIds(o76Var.f);
                        }
                        o13 o13Var = o76Var.e;
                        if (o13Var != null) {
                            o13Var.v0 = 0;
                            Arrays.fill(o13Var.u0, obj);
                            for (int i9 = 0; i9 < o76Var.c; i9++) {
                                int i10 = o76Var.b[i9];
                                View view = (View) sparseArray.get(i10);
                                if (view == null && (iF = o76Var.f(this, (str = (String) map.get(Integer.valueOf(i10))))) != 0) {
                                    o76Var.b[i9] = iF;
                                    map.put(Integer.valueOf(iF), str);
                                    view = (View) sparseArray.get(iF);
                                }
                                if (view != null) {
                                    o76Var.e.W(f(view));
                                }
                            }
                            o76Var.e.getClass();
                        }
                        i8++;
                        obj = null;
                    }
                }
                for (int i11 = 0; i11 < childCount3; i11++) {
                    getChildAt(i11);
                }
                SparseArray sparseArray2 = this.o;
                sparseArray2.clear();
                sparseArray2.put(0, x86Var);
                sparseArray2.put(getId(), x86Var);
                for (int i12 = 0; i12 < childCount3; i12++) {
                    View childAt2 = getChildAt(i12);
                    sparseArray2.put(childAt2.getId(), f(childAt2));
                }
                for (int i13 = 0; i13 < childCount3; i13++) {
                    View childAt3 = getChildAt(i13);
                    w86 w86VarF2 = f(childAt3);
                    if (w86VarF2 != null) {
                        r76 r76Var = (r76) childAt3.getLayoutParams();
                        x86Var.W(w86VarF2);
                        a(zIsInEditMode, childAt3, w86VarF2, r76Var, sparseArray2);
                    }
                }
            }
            if (z) {
                x86Var.v0.O(x86Var);
            }
        }
        x86Var.A0.getClass();
        n(x86Var, this.j, i, i2);
        m(i, i2, x86Var.s(), x86Var.I0, x86Var.m(), x86Var.J0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        w86 w86VarF = f(view);
        if ((view instanceof Guideline) && !(w86VarF instanceof ldf)) {
            r76 r76Var = (r76) view.getLayoutParams();
            ldf ldfVar = new ldf();
            r76Var.p0 = ldfVar;
            r76Var.d0 = true;
            ldfVar.X(r76Var.V);
        }
        if (view instanceof o76) {
            o76 o76Var = (o76) view;
            o76Var.l();
            ((r76) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.c;
            if (!arrayList.contains(o76Var)) {
                arrayList.add(o76Var);
            }
        }
        this.b.put(view.getId(), view);
        this.i = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.b.remove(view.getId());
        w86 w86VarF = f(view);
        this.d.u0.remove(w86VarF);
        w86VarF.E();
        this.c.remove(view);
        this.i = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.i = true;
        super.requestLayout();
    }

    public void setConstraintSet(l86 l86Var) {
        this.k = l86Var;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.b;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.e) {
            return;
        }
        this.e = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(c96 c96Var) {
        a86 a86Var = this.l;
        if (a86Var != null) {
            a86Var.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.j = i;
        x86 x86Var = this.d;
        x86Var.H0 = i;
        xci.q = x86Var.d0(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new SparseArray();
        this.c = new ArrayList(4);
        this.d = new x86();
        this.e = 0;
        this.f = 0;
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MAX_VALUE;
        this.i = true;
        this.j = 257;
        this.k = null;
        this.l = null;
        this.m = -1;
        this.n = new HashMap();
        this.o = new SparseArray();
        this.p = new s76(this, this);
        j(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new SparseArray();
        this.c = new ArrayList(4);
        this.d = new x86();
        this.e = 0;
        this.f = 0;
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MAX_VALUE;
        this.i = true;
        this.j = 257;
        this.k = null;
        this.l = null;
        this.m = -1;
        this.n = new HashMap();
        this.o = new SparseArray();
        this.p = new s76(this, this);
        j(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        r76 r76Var = new r76(layoutParams);
        r76Var.a = -1;
        r76Var.b = -1;
        r76Var.c = -1.0f;
        r76Var.d = true;
        r76Var.e = -1;
        r76Var.f = -1;
        r76Var.g = -1;
        r76Var.h = -1;
        r76Var.i = -1;
        r76Var.j = -1;
        r76Var.k = -1;
        r76Var.l = -1;
        r76Var.m = -1;
        r76Var.n = -1;
        r76Var.o = -1;
        r76Var.p = -1;
        r76Var.q = 0;
        r76Var.r = 0.0f;
        r76Var.s = -1;
        r76Var.t = -1;
        r76Var.u = -1;
        r76Var.v = -1;
        r76Var.w = Level.ALL_INT;
        r76Var.x = Level.ALL_INT;
        r76Var.y = Level.ALL_INT;
        r76Var.z = Level.ALL_INT;
        r76Var.A = Level.ALL_INT;
        r76Var.B = Level.ALL_INT;
        r76Var.C = Level.ALL_INT;
        r76Var.D = 0;
        r76Var.E = 0.5f;
        r76Var.F = 0.5f;
        r76Var.G = null;
        r76Var.H = -1.0f;
        r76Var.I = -1.0f;
        r76Var.J = 0;
        r76Var.K = 0;
        r76Var.L = 0;
        r76Var.M = 0;
        r76Var.N = 0;
        r76Var.O = 0;
        r76Var.P = 0;
        r76Var.Q = 0;
        r76Var.R = 1.0f;
        r76Var.S = 1.0f;
        r76Var.T = -1;
        r76Var.U = -1;
        r76Var.V = -1;
        r76Var.W = false;
        r76Var.X = false;
        r76Var.Y = null;
        r76Var.Z = 0;
        r76Var.a0 = true;
        r76Var.b0 = true;
        r76Var.c0 = false;
        r76Var.d0 = false;
        r76Var.e0 = false;
        r76Var.f0 = -1;
        r76Var.g0 = -1;
        r76Var.h0 = -1;
        r76Var.i0 = -1;
        r76Var.j0 = Level.ALL_INT;
        r76Var.k0 = Level.ALL_INT;
        r76Var.l0 = 0.5f;
        r76Var.p0 = new w86();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) r76Var).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) r76Var).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) r76Var).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) r76Var).bottomMargin = marginLayoutParams.bottomMargin;
            r76Var.setMarginStart(marginLayoutParams.getMarginStart());
            r76Var.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof r76)) {
            return r76Var;
        }
        r76 r76Var2 = (r76) layoutParams;
        r76Var.a = r76Var2.a;
        r76Var.b = r76Var2.b;
        r76Var.c = r76Var2.c;
        r76Var.d = r76Var2.d;
        r76Var.e = r76Var2.e;
        r76Var.f = r76Var2.f;
        r76Var.g = r76Var2.g;
        r76Var.h = r76Var2.h;
        r76Var.i = r76Var2.i;
        r76Var.j = r76Var2.j;
        r76Var.k = r76Var2.k;
        r76Var.l = r76Var2.l;
        r76Var.m = r76Var2.m;
        r76Var.n = r76Var2.n;
        r76Var.o = r76Var2.o;
        r76Var.p = r76Var2.p;
        r76Var.q = r76Var2.q;
        r76Var.r = r76Var2.r;
        r76Var.s = r76Var2.s;
        r76Var.t = r76Var2.t;
        r76Var.u = r76Var2.u;
        r76Var.v = r76Var2.v;
        r76Var.w = r76Var2.w;
        r76Var.x = r76Var2.x;
        r76Var.y = r76Var2.y;
        r76Var.z = r76Var2.z;
        r76Var.A = r76Var2.A;
        r76Var.B = r76Var2.B;
        r76Var.C = r76Var2.C;
        r76Var.D = r76Var2.D;
        r76Var.E = r76Var2.E;
        r76Var.F = r76Var2.F;
        r76Var.G = r76Var2.G;
        r76Var.H = r76Var2.H;
        r76Var.I = r76Var2.I;
        r76Var.J = r76Var2.J;
        r76Var.K = r76Var2.K;
        r76Var.W = r76Var2.W;
        r76Var.X = r76Var2.X;
        r76Var.L = r76Var2.L;
        r76Var.M = r76Var2.M;
        r76Var.N = r76Var2.N;
        r76Var.P = r76Var2.P;
        r76Var.O = r76Var2.O;
        r76Var.Q = r76Var2.Q;
        r76Var.R = r76Var2.R;
        r76Var.S = r76Var2.S;
        r76Var.T = r76Var2.T;
        r76Var.U = r76Var2.U;
        r76Var.V = r76Var2.V;
        r76Var.a0 = r76Var2.a0;
        r76Var.b0 = r76Var2.b0;
        r76Var.c0 = r76Var2.c0;
        r76Var.d0 = r76Var2.d0;
        r76Var.f0 = r76Var2.f0;
        r76Var.g0 = r76Var2.g0;
        r76Var.h0 = r76Var2.h0;
        r76Var.i0 = r76Var2.i0;
        r76Var.j0 = r76Var2.j0;
        r76Var.k0 = r76Var2.k0;
        r76Var.l0 = r76Var2.l0;
        r76Var.Y = r76Var2.Y;
        r76Var.Z = r76Var2.Z;
        r76Var.p0 = r76Var2.p0;
        return r76Var;
    }
}
