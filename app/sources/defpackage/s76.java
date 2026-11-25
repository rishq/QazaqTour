package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s76 implements e83 {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ ConstraintLayout h;

    public s76(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.a = constraintLayout2;
    }

    public static boolean c(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    @Override // defpackage.e83
    public final void a() {
        ConstraintLayout constraintLayout = this.a;
        ArrayList arrayList = constraintLayout.c;
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            constraintLayout.getChildAt(i);
        }
        int size = arrayList.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                ((o76) arrayList.get(i2)).getClass();
            }
        }
    }

    @Override // defpackage.e83
    public final void b(w86 w86Var, d83 d83Var) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int baseline;
        int iMax;
        int iMax2;
        boolean z;
        int i;
        int childMeasureSpec;
        if (w86Var == null) {
            return;
        }
        j76 j76Var = w86Var.L;
        j76 j76Var2 = w86Var.J;
        if (w86Var.i0 == 8) {
            d83Var.e = 0;
            d83Var.f = 0;
            d83Var.g = 0;
            return;
        }
        if (w86Var.V == null) {
            return;
        }
        g5w g5wVar = ConstraintLayout.q;
        v86 v86Var = d83Var.a;
        v86 v86Var2 = d83Var.b;
        int i2 = d83Var.c;
        int i3 = d83Var.d;
        int i4 = this.b + this.c;
        int i5 = this.d;
        View view = (View) w86Var.h0;
        int[] iArr = p76.a;
        int i6 = iArr[v86Var.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5, -2);
            } else if (i6 == 3) {
                int i7 = this.f;
                int i8 = j76Var2 != null ? j76Var2.g : 0;
                if (j76Var != null) {
                    i8 += j76Var.g;
                }
                childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, i5 + i8, -1);
            } else if (i6 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5, -2);
                boolean z2 = w86Var.s == 1;
                int i9 = d83Var.j;
                if (i9 == 1 || i9 == 2) {
                    boolean z3 = view.getMeasuredHeight() == w86Var.m();
                    if (d83Var.j == 2 || !z2 || ((z2 && z3) || w86Var.C())) {
                        childMeasureSpec = View.MeasureSpec.makeMeasureSpec(w86Var.s(), Pow2.MAX_POW2);
                    }
                }
            }
            iMakeMeasureSpec = childMeasureSpec;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Pow2.MAX_POW2);
        }
        int i10 = iArr[v86Var2.ordinal()];
        if (i10 == 1) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, Pow2.MAX_POW2);
        } else if (i10 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
        } else if (i10 == 3) {
            int i11 = this.g;
            int i12 = j76Var2 != null ? w86Var.K.g : 0;
            if (j76Var != null) {
                i12 += w86Var.M.g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, i4 + i12, -1);
        } else if (i10 != 4) {
            iMakeMeasureSpec2 = 0;
        } else {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
            boolean z4 = w86Var.t == 1;
            int i13 = d83Var.j;
            if (i13 == 1 || i13 == 2) {
                boolean z5 = view.getMeasuredWidth() == w86Var.s();
                if (d83Var.j == 2 || !z4 || ((z4 && z5) || w86Var.D())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(w86Var.m(), Pow2.MAX_POW2);
                }
            }
        }
        x86 x86Var = (x86) w86Var.V;
        ConstraintLayout constraintLayout = this.h;
        if (x86Var != null && oo3.H(constraintLayout.j, 256) && view.getMeasuredWidth() == w86Var.s() && view.getMeasuredWidth() < x86Var.s() && view.getMeasuredHeight() == w86Var.m() && view.getMeasuredHeight() < x86Var.m() && view.getBaseline() == w86Var.c0 && !w86Var.B() && c(w86Var.H, iMakeMeasureSpec, w86Var.s()) && c(w86Var.I, iMakeMeasureSpec2, w86Var.m())) {
            d83Var.e = w86Var.s();
            d83Var.f = w86Var.m();
            d83Var.g = w86Var.c0;
            return;
        }
        v86 v86Var3 = v86.MATCH_CONSTRAINT;
        boolean z6 = v86Var == v86Var3;
        boolean z7 = v86Var2 == v86Var3;
        v86 v86Var4 = v86.MATCH_PARENT;
        boolean z8 = v86Var2 == v86Var4 || v86Var2 == v86.FIXED;
        boolean z9 = v86Var == v86Var4 || v86Var == v86.FIXED;
        boolean z10 = z6 && w86Var.Y > 0.0f;
        boolean z11 = z7 && w86Var.Y > 0.0f;
        if (view == null) {
            return;
        }
        r76 r76Var = (r76) view.getLayoutParams();
        int i14 = d83Var.j;
        if (i14 != 1 && i14 != 2 && z6 && w86Var.s == 0 && z7 && w86Var.t == 0) {
            i = -1;
            z = false;
            baseline = 0;
            iMax = 0;
            iMax2 = 0;
        } else {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            w86Var.H = iMakeMeasureSpec;
            w86Var.I = iMakeMeasureSpec2;
            w86Var.g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            int i15 = w86Var.v;
            iMax = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
            int i16 = w86Var.w;
            if (i16 > 0) {
                iMax = Math.min(i16, iMax);
            }
            int i17 = w86Var.y;
            iMax2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
            int i18 = iMakeMeasureSpec2;
            int i19 = w86Var.z;
            if (i19 > 0) {
                iMax2 = Math.min(i19, iMax2);
            }
            if (!oo3.H(constraintLayout.j, 1)) {
                if (z10 && z8) {
                    iMax = (int) ((iMax2 * w86Var.Y) + 0.5f);
                } else if (z11 && z9) {
                    iMax2 = (int) ((iMax / w86Var.Y) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                i = -1;
                z = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, Pow2.MAX_POW2);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, Pow2.MAX_POW2) : i18;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                w86Var.H = iMakeMeasureSpec;
                w86Var.I = iMakeMeasureSpec3;
                z = false;
                w86Var.g = false;
                iMax = view.getMeasuredWidth();
                iMax2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                i = -1;
            }
        }
        boolean z12 = baseline != i ? true : z;
        d83Var.i = (iMax == d83Var.c && iMax2 == d83Var.d) ? z : true;
        if (r76Var.c0) {
            z12 = true;
        }
        if (z12 && baseline != -1 && w86Var.c0 != baseline) {
            d83Var.i = true;
        }
        d83Var.e = iMax;
        d83Var.f = iMax2;
        d83Var.h = z12;
        d83Var.g = baseline;
    }
}
