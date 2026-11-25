package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hbl {
    public x86 a = new x86();
    public x86 b = new x86();
    public l86 c = null;
    public l86 d = null;
    public int e;
    public int f;
    public final /* synthetic */ MotionLayout g;

    public hbl(MotionLayout motionLayout) {
        this.g = motionLayout;
    }

    public static void c(x86 x86Var, x86 x86Var2) {
        w86 knfVar;
        ArrayList<w86> arrayList = x86Var.u0;
        HashMap map = new HashMap();
        map.put(x86Var, x86Var2);
        x86Var2.u0.clear();
        x86Var2.h(x86Var, map);
        for (w86 w86Var : arrayList) {
            if (w86Var instanceof o13) {
                knfVar = new o13();
            } else if (w86Var instanceof ldf) {
                knfVar = new ldf();
            } else if (w86Var instanceof zcd) {
                knfVar = new zcd();
            } else if (w86Var instanceof mdq) {
                knfVar = new mdq();
            } else {
                knfVar = w86Var instanceof knf ? new knf() : new w86();
            }
            x86Var2.W(knfVar);
            map.put(w86Var, knfVar);
        }
        for (w86 w86Var2 : arrayList) {
            ((w86) map.get(w86Var2)).h(w86Var2, map);
        }
    }

    public static w86 d(x86 x86Var, View view) {
        if (x86Var.h0 == view) {
            return x86Var;
        }
        ArrayList arrayList = x86Var.u0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w86 w86Var = (w86) arrayList.get(i);
            if (w86Var.h0 == view) {
                return w86Var;
            }
        }
        return null;
    }

    public final void a() {
        int i;
        HashMap map;
        SparseArray sparseArray;
        int[] iArr;
        int i2;
        Rect rect;
        Rect rect2;
        Interpolator interpolatorLoadInterpolator;
        MotionLayout motionLayout = this.g;
        int childCount = motionLayout.getChildCount();
        HashMap map2 = motionLayout.B;
        map2.clear();
        SparseArray sparseArray2 = new SparseArray();
        int[] iArr2 = new int[childCount];
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = motionLayout.getChildAt(i3);
            yal yalVar = new yal(childAt);
            int id = childAt.getId();
            iArr2[i3] = id;
            sparseArray2.put(id, yalVar);
            map2.put(childAt, yalVar);
        }
        int i4 = 0;
        while (i4 < childCount) {
            View childAt2 = motionLayout.getChildAt(i4);
            yal yalVar2 = (yal) map2.get(childAt2);
            if (yalVar2 == null) {
                i = childCount;
                map = map2;
                sparseArray = sparseArray2;
                iArr = iArr2;
                i2 = i4;
            } else {
                Rect rect3 = yalVar2.a;
                lbl lblVar = yalVar2.f;
                if (this.c != null) {
                    w86 w86VarD = d(this.a, childAt2);
                    if (w86VarD != null) {
                        Rect rectZ = motionLayout.z(w86VarD);
                        map = map2;
                        l86 l86Var = this.c;
                        iArr = iArr2;
                        int width = motionLayout.getWidth();
                        i2 = i4;
                        int height = motionLayout.getHeight();
                        sparseArray = sparseArray2;
                        int i5 = l86Var.d;
                        if (i5 != 0) {
                            yal.f(rectZ, rect3, i5, width, height);
                        }
                        lblVar.d = 0.0f;
                        lblVar.e = 0.0f;
                        yalVar2.e(lblVar);
                        i = childCount;
                        rect = rect3;
                        lblVar.d(rectZ.left, rectZ.top, rectZ.width(), rectZ.height());
                        g86 g86VarI = l86Var.i(yalVar2.c);
                        lblVar.a(g86VarI);
                        i86 i86Var = g86VarI.d;
                        yalVar2.l = i86Var.g;
                        yalVar2.h.c(rectZ, l86Var, i5, yalVar2.c);
                        yalVar2.C = g86VarI.f.i;
                        yalVar2.E = i86Var.j;
                        yalVar2.F = i86Var.i;
                        Context context = yalVar2.b.getContext();
                        int i6 = i86Var.l;
                        String str = i86Var.k;
                        int i7 = i86Var.m;
                        if (i6 == -2) {
                            interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i7);
                        } else if (i6 == -1) {
                            interpolatorLoadInterpolator = new xal(tx9.e(str), (byte) 0);
                        } else if (i6 == 0) {
                            interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                        } else if (i6 == 1) {
                            interpolatorLoadInterpolator = new AccelerateInterpolator();
                        } else if (i6 == 2) {
                            interpolatorLoadInterpolator = new DecelerateInterpolator();
                        } else if (i6 != 4) {
                            interpolatorLoadInterpolator = i6 != 5 ? null : new OvershootInterpolator();
                        } else {
                            interpolatorLoadInterpolator = new BounceInterpolator();
                        }
                        yalVar2.G = interpolatorLoadInterpolator;
                    } else {
                        i = childCount;
                        map = map2;
                        sparseArray = sparseArray2;
                        iArr = iArr2;
                        i2 = i4;
                        rect = rect3;
                        if (motionLayout.K != 0) {
                            Log.e("MotionLayout", cvt.x() + "no widget for  " + cvt.z(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                } else {
                    i = childCount;
                    map = map2;
                    sparseArray = sparseArray2;
                    iArr = iArr2;
                    i2 = i4;
                    rect = rect3;
                }
                if (this.d != null) {
                    w86 w86VarD2 = d(this.b, childAt2);
                    if (w86VarD2 != null) {
                        Rect rectZ2 = motionLayout.z(w86VarD2);
                        l86 l86Var2 = this.d;
                        int width2 = motionLayout.getWidth();
                        int height2 = motionLayout.getHeight();
                        lbl lblVar2 = yalVar2.g;
                        int i8 = l86Var2.d;
                        if (i8 != 0) {
                            Rect rect4 = rect;
                            yal.f(rectZ2, rect4, i8, width2, height2);
                            rect2 = rect4;
                        } else {
                            rect2 = rectZ2;
                        }
                        lblVar2.d = 1.0f;
                        lblVar2.e = 1.0f;
                        yalVar2.e(lblVar2);
                        lblVar2.d(rect2.left, rect2.top, rect2.width(), rect2.height());
                        lblVar2.a(l86Var2.i(yalVar2.c));
                        yalVar2.i.c(rect2, l86Var2, i8, yalVar2.c);
                    } else if (motionLayout.K != 0) {
                        Log.e("MotionLayout", cvt.x() + "no widget for  " + cvt.z(childAt2) + " (" + childAt2.getClass().getName() + ")");
                    }
                }
            }
            i4 = i2 + 1;
            map2 = map;
            iArr2 = iArr;
            sparseArray2 = sparseArray;
            childCount = i;
        }
        SparseArray sparseArray3 = sparseArray2;
        int[] iArr3 = iArr2;
        int i9 = childCount;
        int i10 = 0;
        while (i10 < i9) {
            SparseArray sparseArray4 = sparseArray3;
            yal yalVar3 = (yal) sparseArray4.get(iArr3[i10]);
            int i11 = yalVar3.f.l;
            if (i11 != -1) {
                yal yalVar4 = (yal) sparseArray4.get(i11);
                yalVar3.f.f(yalVar4, yalVar4.f);
                yalVar3.g.f(yalVar4, yalVar4.g);
            }
            i10++;
            sparseArray3 = sparseArray4;
        }
    }

    public final void b(int i, int i2) {
        MotionLayout motionLayout = this.g;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.w == motionLayout.getStartState()) {
            x86 x86Var = this.b;
            l86 l86Var = this.d;
            motionLayout.n(x86Var, optimizationLevel, (l86Var == null || l86Var.d == 0) ? i : i2, (l86Var == null || l86Var.d == 0) ? i2 : i);
            l86 l86Var2 = this.c;
            if (l86Var2 != null) {
                x86 x86Var2 = this.a;
                int i3 = l86Var2.d;
                int i4 = i3 == 0 ? i : i2;
                if (i3 == 0) {
                    i = i2;
                }
                motionLayout.n(x86Var2, optimizationLevel, i4, i);
                return;
            }
            return;
        }
        l86 l86Var3 = this.c;
        if (l86Var3 != null) {
            x86 x86Var3 = this.a;
            int i5 = l86Var3.d;
            motionLayout.n(x86Var3, optimizationLevel, i5 == 0 ? i : i2, i5 == 0 ? i2 : i);
        }
        x86 x86Var4 = this.b;
        l86 l86Var4 = this.d;
        int i6 = (l86Var4 == null || l86Var4.d == 0) ? i : i2;
        if (l86Var4 == null || l86Var4.d == 0) {
            i = i2;
        }
        motionLayout.n(x86Var4, optimizationLevel, i6, i);
    }

    public final void e(l86 l86Var, l86 l86Var2) {
        this.c = l86Var;
        this.d = l86Var2;
        this.a = new x86();
        x86 x86Var = new x86();
        this.b = x86Var;
        x86 x86Var2 = this.a;
        boolean z = MotionLayout.V1;
        MotionLayout motionLayout = this.g;
        x86 x86Var3 = motionLayout.d;
        e83 e83Var = x86Var3.y0;
        x86Var2.y0 = e83Var;
        x86Var2.w0.g = e83Var;
        e83 e83Var2 = x86Var3.y0;
        x86Var.y0 = e83Var2;
        x86Var.w0.g = e83Var2;
        x86Var2.u0.clear();
        this.b.u0.clear();
        c(x86Var3, this.a);
        c(x86Var3, this.b);
        if (motionLayout.F > 0.5d) {
            if (l86Var != null) {
                g(this.a, l86Var);
            }
            g(this.b, l86Var2);
        } else {
            g(this.b, l86Var2);
            if (l86Var != null) {
                g(this.a, l86Var);
            }
        }
        this.a.z0 = motionLayout.k();
        x86 x86Var4 = this.a;
        x86Var4.v0.O(x86Var4);
        this.b.z0 = motionLayout.k();
        x86 x86Var5 = this.b;
        x86Var5.v0.O(x86Var5);
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams.width == -2) {
                x86 x86Var6 = this.a;
                v86 v86Var = v86.WRAP_CONTENT;
                x86Var6.P(v86Var);
                this.b.P(v86Var);
            }
            if (layoutParams.height == -2) {
                x86 x86Var7 = this.a;
                v86 v86Var2 = v86.WRAP_CONTENT;
                x86Var7.R(v86Var2);
                this.b.R(v86Var2);
            }
        }
    }

    public final void f() {
        MotionLayout motionLayout = this.g;
        int i = motionLayout.y;
        int i2 = motionLayout.z;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        motionLayout.G1 = mode;
        motionLayout.H1 = mode2;
        b(i, i2);
        int i3 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            b(i, i2);
            motionLayout.C1 = this.a.s();
            motionLayout.D1 = this.a.m();
            motionLayout.E1 = this.b.s();
            int iM = this.b.m();
            motionLayout.F1 = iM;
            motionLayout.B1 = (motionLayout.C1 == motionLayout.E1 && motionLayout.D1 == iM) ? false : true;
        }
        int i4 = motionLayout.C1;
        int i5 = motionLayout.D1;
        int i6 = motionLayout.G1;
        if (i6 == Integer.MIN_VALUE || i6 == 0) {
            i4 = (int) ((motionLayout.I1 * (motionLayout.E1 - i4)) + i4);
        }
        int i7 = motionLayout.H1;
        if (i7 == Integer.MIN_VALUE || i7 == 0) {
            i5 = (int) ((motionLayout.I1 * (motionLayout.F1 - i5)) + i5);
        }
        int i8 = i5;
        x86 x86Var = this.a;
        motionLayout.m(i, i2, i4, x86Var.I0 || this.b.I0, i8, x86Var.J0 || this.b.J0);
        HashMap map = motionLayout.B;
        int childCount = motionLayout.getChildCount();
        motionLayout.Q1.a();
        motionLayout.J = true;
        SparseArray sparseArray = new SparseArray();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = motionLayout.getChildAt(i9);
            sparseArray.put(childAt.getId(), (yal) map.get(childAt));
        }
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        qbl qblVar = motionLayout.r.c;
        int i10 = qblVar != null ? qblVar.p : -1;
        if (i10 != -1) {
            for (int i11 = 0; i11 < childCount; i11++) {
                yal yalVar = (yal) map.get(motionLayout.getChildAt(i11));
                if (yalVar != null) {
                    yalVar.B = i10;
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[map.size()];
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            yal yalVar2 = (yal) map.get(motionLayout.getChildAt(i13));
            int i14 = yalVar2.f.l;
            if (i14 != -1) {
                sparseBooleanArray.put(i14, true);
                iArr[i12] = yalVar2.f.l;
                i12++;
            }
        }
        for (int i15 = 0; i15 < i12; i15++) {
            yal yalVar3 = (yal) map.get(motionLayout.findViewById(iArr[i15]));
            if (yalVar3 != null) {
                motionLayout.r.e(yalVar3);
                yalVar3.g(width, height, motionLayout.getNanoTime());
            }
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt2 = motionLayout.getChildAt(i16);
            yal yalVar4 = (yal) map.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && yalVar4 != null) {
                motionLayout.r.e(yalVar4);
                yalVar4.g(width, height, motionLayout.getNanoTime());
            }
        }
        qbl qblVar2 = motionLayout.r.c;
        float f = qblVar2 != null ? qblVar2.i : 0.0f;
        if (f != 0.0f) {
            boolean z = ((double) f) < 0.0d;
            float fAbs = Math.abs(f);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i17 = 0; i17 < childCount; i17++) {
                yal yalVar5 = (yal) map.get(motionLayout.getChildAt(i17));
                if (!Float.isNaN(yalVar5.l)) {
                    for (int i18 = 0; i18 < childCount; i18++) {
                        yal yalVar6 = (yal) map.get(motionLayout.getChildAt(i18));
                        if (!Float.isNaN(yalVar6.l)) {
                            fMin = Math.min(fMin, yalVar6.l);
                            fMax = Math.max(fMax, yalVar6.l);
                        }
                    }
                    while (i3 < childCount) {
                        yal yalVar7 = (yal) map.get(motionLayout.getChildAt(i3));
                        if (!Float.isNaN(yalVar7.l)) {
                            yalVar7.n = 1.0f / (1.0f - fAbs);
                            float f2 = yalVar7.l;
                            if (z) {
                                yalVar7.m = fAbs - (((fMax - f2) / (fMax - fMin)) * fAbs);
                            } else {
                                yalVar7.m = fAbs - (((f2 - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i3++;
                    }
                    return;
                }
                lbl lblVar = yalVar5.g;
                float f3 = lblVar.f;
                float f4 = lblVar.g;
                float f5 = z ? f4 - f3 : f4 + f3;
                fMin2 = Math.min(fMin2, f5);
                fMax2 = Math.max(fMax2, f5);
            }
            while (i3 < childCount) {
                yal yalVar8 = (yal) map.get(motionLayout.getChildAt(i3));
                lbl lblVar2 = yalVar8.g;
                float f6 = lblVar2.f;
                float f7 = lblVar2.g;
                float f8 = z ? f7 - f6 : f7 + f6;
                yalVar8.n = 1.0f / (1.0f - fAbs);
                yalVar8.m = fAbs - (((f8 - fMin2) * fAbs) / (fMax2 - fMin2));
                i3++;
            }
        }
    }

    public final void g(x86 x86Var, l86 l86Var) {
        g86 g86Var;
        g86 g86Var2;
        SparseArray sparseArray = new SparseArray();
        z86 z86Var = new z86();
        sparseArray.clear();
        sparseArray.put(0, x86Var);
        MotionLayout motionLayout = this.g;
        sparseArray.put(motionLayout.getId(), x86Var);
        if (l86Var != null && l86Var.d != 0) {
            x86 x86Var2 = this.b;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), Pow2.MAX_POW2);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), Pow2.MAX_POW2);
            boolean z = MotionLayout.V1;
            motionLayout.n(x86Var2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        for (w86 w86Var : x86Var.u0) {
            w86Var.j0 = true;
            sparseArray.put(((View) w86Var.h0).getId(), w86Var);
        }
        for (w86 w86Var2 : x86Var.u0) {
            View view = (View) w86Var2.h0;
            int id = view.getId();
            HashMap map = l86Var.g;
            if (map.containsKey(Integer.valueOf(id)) && (g86Var2 = (g86) map.get(Integer.valueOf(id))) != null) {
                g86Var2.b(z86Var);
            }
            w86Var2.T(l86Var.i(view.getId()).e.c);
            w86Var2.O(l86Var.i(view.getId()).e.d);
            if (view instanceof o76) {
                o76 o76Var = (o76) view;
                int id2 = o76Var.getId();
                HashMap map2 = l86Var.g;
                if (map2.containsKey(Integer.valueOf(id2)) && (g86Var = (g86) map2.get(Integer.valueOf(id2))) != null && (w86Var2 instanceof knf)) {
                    o76Var.i(g86Var, (knf) w86Var2, z86Var, sparseArray);
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).l();
                }
            }
            z86Var.resolveLayoutDirection(motionLayout.getLayoutDirection());
            boolean z2 = MotionLayout.V1;
            motionLayout.a(false, view, w86Var2, z86Var, sparseArray);
            if (l86Var.i(view.getId()).c.c == 1) {
                w86Var2.i0 = view.getVisibility();
            } else {
                w86Var2.i0 = l86Var.i(view.getId()).c.b;
            }
        }
        for (w86 w86Var3 : x86Var.u0) {
            if (w86Var3 instanceof po20) {
                o76 o76Var2 = (o76) w86Var3.h0;
                knf knfVar = (knf) w86Var3;
                o76Var2.getClass();
                knfVar.v0 = 0;
                Arrays.fill(knfVar.u0, (Object) null);
                for (int i = 0; i < o76Var2.c; i++) {
                    knfVar.W((w86) sparseArray.get(o76Var2.b[i]));
                }
                po20 po20Var = (po20) knfVar;
                for (int i2 = 0; i2 < po20Var.v0; i2++) {
                    w86 w86Var4 = po20Var.u0[i2];
                    if (w86Var4 != null) {
                        w86Var4.G = true;
                    }
                }
            }
        }
    }
}
