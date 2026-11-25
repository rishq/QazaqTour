package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import defpackage.a8;
import defpackage.b8;
import defpackage.d6e;
import defpackage.e5f;
import defpackage.f5f;
import defpackage.fbu;
import defpackage.fks;
import defpackage.g5f;
import defpackage.k530;
import defpackage.nbo;
import defpackage.sce;
import defpackage.tci;
import defpackage.tj20;
import defpackage.uci;
import defpackage.vci;
import defpackage.vjs;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean F;
    public int G;
    public int[] H;
    public View[] I;
    public final SparseIntArray J;
    public final SparseIntArray K;
    public final e5f L;
    public final Rect M;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.F = false;
        this.G = -1;
        this.J = new SparseIntArray();
        this.K = new SparseIntArray();
        this.L = new e5f();
        this.M = new Rect();
        y1(e.P(context, attributeSet, i, i2).b);
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs C() {
        return this.q == 0 ? new f5f(-2, -1) : new f5f(-1, -2);
    }

    @Override // androidx.recyclerview.widget.e
    public final void C0(Rect rect, int i, int i2) {
        int iR;
        int iR2;
        if (this.H == null) {
            super.C0(rect, i, i2);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.q == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.c;
            WeakHashMap weakHashMap = tj20.a;
            iR2 = e.r(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.H;
            iR = e.r(i, iArr[iArr.length - 1] + paddingRight, this.c.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.c;
            WeakHashMap weakHashMap2 = tj20.a;
            iR = e.r(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.H;
            iR2 = e.r(i2, iArr2[iArr2.length - 1] + paddingBottom, this.c.getMinimumHeight());
        }
        this.c.setMeasuredDimension(iR, iR2);
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs D(Context context, AttributeSet attributeSet) {
        f5f f5fVar = new f5f(context, attributeSet);
        f5fVar.f = -1;
        f5fVar.g = 0;
        return f5fVar;
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs E(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            f5f f5fVar = new f5f((ViewGroup.MarginLayoutParams) layoutParams);
            f5fVar.f = -1;
            f5fVar.g = 0;
            return f5fVar;
        }
        f5f f5fVar2 = new f5f(layoutParams);
        f5fVar2.f = -1;
        f5fVar2.g = 0;
        return f5fVar2;
    }

    @Override // androidx.recyclerview.widget.e
    public final int I(f fVar, fks fksVar) {
        if (this.q == 1) {
            return this.G;
        }
        if (fksVar.b() < 1) {
            return 0;
        }
        return u1(fksVar.b() - 1, fksVar, fVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final boolean K0() {
        return this.A == null && !this.F;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void M0(fks fksVar, vci vciVar, sce sceVar) {
        int i;
        int i2 = this.G;
        for (int i3 = 0; i3 < this.G && (i = vciVar.d) >= 0 && i < fksVar.b() && i2 > 0; i3++) {
            sceVar.b(vciVar.d, Math.max(0, vciVar.g));
            this.L.getClass();
            i2--;
            vciVar.d += vciVar.e;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int Q(f fVar, fks fksVar) {
        if (this.q == 0) {
            return this.G;
        }
        if (fksVar.b() < 1) {
            return 0;
        }
        return u1(fksVar.b() - 1, fksVar, fVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View Z0(f fVar, fks fksVar, boolean z, boolean z2) {
        int i;
        int iG;
        int iG2 = G();
        int i2 = 1;
        if (z2) {
            iG = G() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iG2;
            iG = 0;
        }
        int iB = fksVar.b();
        R0();
        int iJ = this.s.j();
        int iG3 = this.s.g();
        View view = null;
        View view2 = null;
        while (iG != i) {
            View viewF = F(iG);
            int iO = e.O(viewF);
            if (iO >= 0 && iO < iB && v1(iO, fksVar, fVar) == 0) {
                if (((vjs) viewF.getLayoutParams()).b.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewF;
                    }
                } else {
                    if (this.s.e(viewF) < iG3 && this.s.b(viewF) >= iJ) {
                        return viewF;
                    }
                    if (view == null) {
                        view = viewF;
                    }
                }
            }
            iG += i2;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View a0(android.view.View r23, int r24, androidx.recyclerview.widget.f r25, defpackage.fks r26) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.a0(android.view.View, int, androidx.recyclerview.widget.f, fks):android.view.View");
    }

    @Override // androidx.recyclerview.widget.e
    public final void c0(f fVar, fks fksVar, b8 b8Var) {
        super.c0(fVar, fksVar, b8Var);
        b8Var.h(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.e
    public final void e0(f fVar, fks fksVar, View view, b8 b8Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof f5f)) {
            d0(view, b8Var);
            return;
        }
        f5f f5fVar = (f5f) layoutParams;
        int iU1 = u1(f5fVar.b.getLayoutPosition(), fksVar, fVar);
        int i = this.q;
        int i2 = f5fVar.f;
        int i3 = f5fVar.g;
        if (i == 0) {
            b8Var.j(a8.b(i2, i3, iU1, 1, false));
        } else {
            b8Var.j(a8.b(iU1, 1, i2, i3, false));
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void f0(int i, int i2) {
        e5f e5fVar = this.L;
        e5fVar.b();
        e5fVar.b.clear();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01df  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:108:0x020e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0221  */
    /* JADX WARN: Code duplicated, block: B:114:0x0247  */
    /* JADX WARN: Code duplicated, block: B:130:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4 A[LOOP:1: B:49:0x00a2->B:50:0x00a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0110  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x013b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0142  */
    /* JADX WARN: Code duplicated, block: B:80:0x014e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0179  */
    /* JADX WARN: Code duplicated, block: B:83:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01be  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d4  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void f1(f fVar, fks fksVar, vci vciVar, uci uciVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        int paddingTop;
        int i9;
        int i10;
        int iD;
        int iD2;
        int paddingLeft;
        int i11;
        View[] viewArr;
        View view;
        f5f f5fVar;
        View view2;
        f5f f5fVar2;
        int i12;
        int i13;
        int iT1;
        int iH;
        int iH2;
        int i14;
        int iC;
        View view3;
        boolean z;
        int iC2;
        float fD;
        int i15;
        View viewB;
        nbo nboVar = this.s;
        switch (nboVar.d) {
            case 0:
                i = nboVar.a.n;
                break;
            default:
                i = nboVar.a.m;
                break;
        }
        boolean z2 = i != 1073741824;
        int i16 = G() > 0 ? this.H[this.G] : 0;
        if (z2) {
            z1();
        }
        boolean z3 = vciVar.e == 1;
        int iV1 = this.G;
        if (!z3) {
            iV1 = v1(vciVar.d, fksVar, fVar) + w1(vciVar.d, fksVar, fVar);
        }
        for (int i17 = 0; i17 < this.G && (i15 = vciVar.d) >= 0 && i15 < fksVar.b() && iV1 > 0; i17++) {
            int i18 = vciVar.d;
            int iW1 = w1(i18, fksVar, fVar);
            if (iW1 > this.G) {
                k530.l(d6e.q(d6e.s(i18, iW1, "Item at position ", " requires ", " spans but GridLayoutManager has only "), " spans.", this.G));
                return;
            }
            iV1 -= iW1;
            if (iV1 >= 0 && (viewB = vciVar.b(fVar)) != null) {
                this.I[i17] = viewB;
            } else {
                if (i17 == 0) {
                    uciVar.b = true;
                    return;
                }
                if (z3) {
                    i4 = 1;
                    i3 = i17;
                    i2 = 0;
                } else {
                    i2 = i17 - 1;
                    i3 = -1;
                    i4 = -1;
                }
                i5 = 0;
                while (i2 != i3) {
                    View view4 = this.I[i2];
                    f5f f5fVar3 = (f5f) view4.getLayoutParams();
                    int iW2 = w1(e.O(view4), fksVar, fVar);
                    f5fVar3.g = iW2;
                    f5fVar3.f = i5;
                    i5 += iW2;
                    i2 += i4;
                }
                f = 0.0f;
                i7 = 0;
                for (i6 = 0; i6 < i17; i6++) {
                    view3 = this.I[i6];
                    if (vciVar.k == null) {
                        z = false;
                        if (z3) {
                            l(view3, -1, true);
                        } else {
                            l(view3, 0, true);
                        }
                    } else if (z3) {
                        z = false;
                        l(view3, -1, false);
                    } else {
                        z = false;
                        l(view3, 0, false);
                    }
                    n(this.M, view3);
                    x1(view3, i, z);
                    iC2 = this.s.c(view3);
                    if (iC2 > i7) {
                        i7 = iC2;
                    }
                    fD = (this.s.d(view3) * 1.0f) / ((f5f) view3.getLayoutParams()).g;
                    if (fD > f) {
                        f = fD;
                    }
                }
                if (z2) {
                    r1(Math.max(Math.round(f * this.G), i16));
                    i7 = 0;
                    for (i14 = 0; i14 < i17; i14++) {
                        View view5 = this.I[i14];
                        x1(view5, Pow2.MAX_POW2, true);
                        iC = this.s.c(view5);
                        if (iC > i7) {
                            i7 = iC;
                        }
                    }
                }
                for (i8 = 0; i8 < i17; i8++) {
                    view2 = this.I[i8];
                    if (this.s.c(view2) != i7) {
                        f5fVar2 = (f5f) view2.getLayoutParams();
                        Rect rect = f5fVar2.c;
                        i12 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) f5fVar2).topMargin + ((ViewGroup.MarginLayoutParams) f5fVar2).bottomMargin;
                        i13 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) f5fVar2).leftMargin + ((ViewGroup.MarginLayoutParams) f5fVar2).rightMargin;
                        iT1 = t1(f5fVar2.f, f5fVar2.g);
                        if (this.q == 1) {
                            iH2 = e.H(iT1, Pow2.MAX_POW2, i13, ((ViewGroup.MarginLayoutParams) f5fVar2).width, false);
                            iH = View.MeasureSpec.makeMeasureSpec(i7 - i12, Pow2.MAX_POW2);
                        } else {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - i13, Pow2.MAX_POW2);
                            iH = e.H(iT1, Pow2.MAX_POW2, i12, ((ViewGroup.MarginLayoutParams) f5fVar2).height, false);
                            iH2 = iMakeMeasureSpec;
                        }
                        if (H0(view2, iH2, iH, (vjs) view2.getLayoutParams())) {
                            view2.measure(iH2, iH);
                        }
                    }
                }
                paddingTop = 0;
                uciVar.a = i7;
                i9 = this.q;
                i10 = vciVar.f;
                iD = vciVar.b;
                if (i9 == 1) {
                    if (i10 == -1) {
                        paddingLeft = iD - i7;
                        iD2 = iD;
                    } else {
                        iD2 = iD + i7;
                        paddingLeft = iD;
                    }
                    iD = paddingTop;
                } else if (i10 == -1) {
                    paddingTop = iD - i7;
                    paddingLeft = 0;
                    iD2 = 0;
                } else {
                    iD2 = 0;
                    paddingTop = iD;
                    iD += i7;
                    paddingLeft = 0;
                }
                i11 = 0;
                while (true) {
                    viewArr = this.I;
                    if (i11 < i17) {
                        Arrays.fill(viewArr, (Object) null);
                        return;
                    }
                    view = viewArr[i11];
                    f5fVar = (f5f) view.getLayoutParams();
                    if (this.q == 1) {
                        paddingTop = getPaddingTop() + this.H[f5fVar.f];
                        iD = this.s.d(view) + paddingTop;
                    } else if (e1()) {
                        int paddingLeft2 = getPaddingLeft() + this.H[this.G - f5fVar.f];
                        iD2 = paddingLeft2;
                        paddingLeft = paddingLeft2 - this.s.d(view);
                    } else {
                        paddingLeft = getPaddingLeft() + this.H[f5fVar.f];
                        iD2 = this.s.d(view) + paddingLeft;
                    }
                    e.U(view, paddingLeft, paddingTop, iD2, iD);
                    if (f5fVar.b.isRemoved() || f5fVar.b.isUpdated()) {
                        uciVar.c = true;
                    }
                    uciVar.d = view.hasFocusable() | uciVar.d;
                    i11++;
                }
            }
        }
        if (i17 == 0) {
            uciVar.b = true;
            return;
        }
        if (z3) {
            i4 = 1;
            i3 = i17;
            i2 = 0;
        } else {
            i2 = i17 - 1;
            i3 = -1;
            i4 = -1;
        }
        i5 = 0;
        while (i2 != i3) {
            View view6 = this.I[i2];
            f5f f5fVar4 = (f5f) view6.getLayoutParams();
            int iW3 = w1(e.O(view6), fksVar, fVar);
            f5fVar4.g = iW3;
            f5fVar4.f = i5;
            i5 += iW3;
            i2 += i4;
        }
        f = 0.0f;
        i7 = 0;
        while (i6 < i17) {
            view3 = this.I[i6];
            if (vciVar.k == null) {
                z = false;
                if (z3) {
                    l(view3, -1, true);
                } else {
                    l(view3, 0, true);
                }
            } else if (z3) {
                z = false;
                l(view3, -1, false);
            } else {
                z = false;
                l(view3, 0, false);
            }
            n(this.M, view3);
            x1(view3, i, z);
            iC2 = this.s.c(view3);
            if (iC2 > i7) {
                i7 = iC2;
            }
            fD = (this.s.d(view3) * 1.0f) / ((f5f) view3.getLayoutParams()).g;
            if (fD > f) {
                f = fD;
            }
        }
        if (z2) {
            r1(Math.max(Math.round(f * this.G), i16));
            i7 = 0;
            while (i14 < i17) {
                View view7 = this.I[i14];
                x1(view7, Pow2.MAX_POW2, true);
                iC = this.s.c(view7);
                if (iC > i7) {
                    i7 = iC;
                }
            }
        }
        while (i8 < i17) {
            view2 = this.I[i8];
            if (this.s.c(view2) != i7) {
                f5fVar2 = (f5f) view2.getLayoutParams();
                Rect rect2 = f5fVar2.c;
                i12 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) f5fVar2).topMargin + ((ViewGroup.MarginLayoutParams) f5fVar2).bottomMargin;
                i13 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) f5fVar2).leftMargin + ((ViewGroup.MarginLayoutParams) f5fVar2).rightMargin;
                iT1 = t1(f5fVar2.f, f5fVar2.g);
                if (this.q == 1) {
                    iH2 = e.H(iT1, Pow2.MAX_POW2, i13, ((ViewGroup.MarginLayoutParams) f5fVar2).width, false);
                    iH = View.MeasureSpec.makeMeasureSpec(i7 - i12, Pow2.MAX_POW2);
                } else {
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7 - i13, Pow2.MAX_POW2);
                    iH = e.H(iT1, Pow2.MAX_POW2, i12, ((ViewGroup.MarginLayoutParams) f5fVar2).height, false);
                    iH2 = iMakeMeasureSpec2;
                }
                if (H0(view2, iH2, iH, (vjs) view2.getLayoutParams())) {
                    view2.measure(iH2, iH);
                }
            }
        }
        paddingTop = 0;
        uciVar.a = i7;
        i9 = this.q;
        i10 = vciVar.f;
        iD = vciVar.b;
        if (i9 == 1) {
            if (i10 == -1) {
                paddingLeft = iD - i7;
                iD2 = iD;
            } else {
                iD2 = iD + i7;
                paddingLeft = iD;
            }
            iD = paddingTop;
        } else if (i10 == -1) {
            paddingTop = iD - i7;
            paddingLeft = 0;
            iD2 = 0;
        } else {
            iD2 = 0;
            paddingTop = iD;
            iD += i7;
            paddingLeft = 0;
        }
        i11 = 0;
        while (true) {
            viewArr = this.I;
            if (i11 < i17) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            view = viewArr[i11];
            f5fVar = (f5f) view.getLayoutParams();
            if (this.q == 1) {
                paddingTop = getPaddingTop() + this.H[f5fVar.f];
                iD = this.s.d(view) + paddingTop;
            } else if (e1()) {
                int paddingLeft3 = getPaddingLeft() + this.H[this.G - f5fVar.f];
                iD2 = paddingLeft3;
                paddingLeft = paddingLeft3 - this.s.d(view);
            } else {
                paddingLeft = getPaddingLeft() + this.H[f5fVar.f];
                iD2 = this.s.d(view) + paddingLeft;
            }
            e.U(view, paddingLeft, paddingTop, iD2, iD);
            if (f5fVar.b.isRemoved()) {
                uciVar.c = true;
            } else {
                uciVar.c = true;
            }
            uciVar.d = view.hasFocusable() | uciVar.d;
            i11++;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void g0() {
        e5f e5fVar = this.L;
        e5fVar.b();
        e5fVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void g1(f fVar, fks fksVar, tci tciVar, int i) {
        z1();
        if (fksVar.b() > 0 && !fksVar.g) {
            boolean z = i == 1;
            int iV1 = v1(tciVar.b, fksVar, fVar);
            if (z) {
                while (iV1 > 0) {
                    int i2 = tciVar.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    tciVar.b = i3;
                    iV1 = v1(i3, fksVar, fVar);
                }
            } else {
                int iB = fksVar.b() - 1;
                int i4 = tciVar.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iV2 = v1(i5, fksVar, fVar);
                    if (iV2 <= iV1) {
                        break;
                    }
                    i4 = i5;
                    iV1 = iV2;
                }
                tciVar.b = i4;
            }
        }
        s1();
    }

    @Override // androidx.recyclerview.widget.e
    public final void h0(int i, int i2) {
        e5f e5fVar = this.L;
        e5fVar.b();
        e5fVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.e
    public final void i0(int i, int i2) {
        e5f e5fVar = this.L;
        e5fVar.b();
        e5fVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.e
    public final void k0(RecyclerView recyclerView, int i, int i2) {
        e5f e5fVar = this.L;
        e5fVar.b();
        e5fVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final void l0(f fVar, fks fksVar) {
        boolean z = fksVar.g;
        SparseIntArray sparseIntArray = this.K;
        SparseIntArray sparseIntArray2 = this.J;
        if (z) {
            int iG = G();
            for (int i = 0; i < iG; i++) {
                f5f f5fVar = (f5f) F(i).getLayoutParams();
                int layoutPosition = f5fVar.b.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, f5fVar.g);
                sparseIntArray.put(layoutPosition, f5fVar.f);
            }
        }
        super.l0(fVar, fksVar);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final void m0(fks fksVar) {
        super.m0(fksVar);
        this.F = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void n1(boolean z) {
        if (z) {
            k530.o("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.n1(false);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean q(vjs vjsVar) {
        return vjsVar instanceof f5f;
    }

    public final void r1(int i) {
        int i2;
        int[] iArr = this.H;
        int i3 = this.G;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.H = iArr;
    }

    public final void s1() {
        View[] viewArr = this.I;
        if (viewArr == null || viewArr.length != this.G) {
            this.I = new View[this.G];
        }
    }

    public final int t1(int i, int i2) {
        if (this.q != 1 || !e1()) {
            int[] iArr = this.H;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.H;
        int i3 = this.G;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int u1(int i, fks fksVar, f fVar) {
        boolean z = fksVar.g;
        e5f e5fVar = this.L;
        if (!z) {
            int i2 = this.G;
            e5fVar.getClass();
            return g5f.a(i, i2);
        }
        int iB = fVar.b(i);
        if (iB != -1) {
            int i3 = this.G;
            e5fVar.getClass();
            return g5f.a(iB, i3);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int v(fks fksVar) {
        return O0(fksVar);
    }

    public final int v1(int i, fks fksVar, f fVar) {
        boolean z = fksVar.g;
        e5f e5fVar = this.L;
        if (!z) {
            int i2 = this.G;
            e5fVar.getClass();
            return i % i2;
        }
        int i3 = this.K.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iB = fVar.b(i);
        if (iB != -1) {
            int i4 = this.G;
            e5fVar.getClass();
            return iB % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int w(fks fksVar) {
        return P0(fksVar);
    }

    public final int w1(int i, fks fksVar, f fVar) {
        boolean z = fksVar.g;
        e5f e5fVar = this.L;
        if (!z) {
            e5fVar.getClass();
            return 1;
        }
        int i2 = this.J.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (fVar.b(i) != -1) {
            e5fVar.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int x0(int i, fks fksVar, f fVar) {
        z1();
        s1();
        return super.x0(i, fksVar, fVar);
    }

    public final void x1(View view, int i, boolean z) {
        int iH;
        int iH2;
        f5f f5fVar = (f5f) view.getLayoutParams();
        Rect rect = f5fVar.c;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) f5fVar).topMargin + ((ViewGroup.MarginLayoutParams) f5fVar).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) f5fVar).leftMargin + ((ViewGroup.MarginLayoutParams) f5fVar).rightMargin;
        int iT1 = t1(f5fVar.f, f5fVar.g);
        if (this.q == 1) {
            iH2 = e.H(iT1, i, i3, ((ViewGroup.MarginLayoutParams) f5fVar).width, false);
            iH = e.H(this.s.k(), this.n, i2, ((ViewGroup.MarginLayoutParams) f5fVar).height, true);
        } else {
            int iH3 = e.H(iT1, i, i2, ((ViewGroup.MarginLayoutParams) f5fVar).height, false);
            int iH4 = e.H(this.s.k(), this.m, i3, ((ViewGroup.MarginLayoutParams) f5fVar).width, true);
            iH = iH3;
            iH2 = iH4;
        }
        vjs vjsVar = (vjs) view.getLayoutParams();
        if (z ? H0(view, iH2, iH, vjsVar) : F0(view, iH2, iH, vjsVar)) {
            view.measure(iH2, iH);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int y(fks fksVar) {
        return O0(fksVar);
    }

    public final void y1(int i) {
        if (i == this.G) {
            return;
        }
        this.F = true;
        if (i < 1) {
            k530.l(fbu.f(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.G = i;
        this.L.b();
        w0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int z(fks fksVar) {
        return P0(fksVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final int z0(int i, fks fksVar, f fVar) {
        z1();
        s1();
        return super.z0(i, fksVar, fVar);
    }

    public final void z1() {
        int paddingBottom;
        int paddingTop;
        if (this.q == 1) {
            paddingBottom = this.o - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            paddingBottom = this.p - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        r1(paddingBottom - paddingTop);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.F = false;
        this.G = -1;
        this.J = new SparseIntArray();
        this.K = new SparseIntArray();
        this.L = new e5f();
        this.M = new Rect();
        y1(i);
    }

    public GridLayoutManager(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, 1, false);
        this.F = false;
        this.G = -1;
        this.J = new SparseIntArray();
        this.K = new SparseIntArray();
        this.L = new e5f();
        this.M = new Rect();
        y1(i);
    }
}
