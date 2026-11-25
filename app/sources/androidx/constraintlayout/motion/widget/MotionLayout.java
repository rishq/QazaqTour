package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import defpackage.a86;
import defpackage.awm;
import defpackage.cvt;
import defpackage.d89;
import defpackage.dhh;
import defpackage.dwr;
import defpackage.ebl;
import defpackage.f2w;
import defpackage.fbl;
import defpackage.fbu;
import defpackage.gbl;
import defpackage.hbl;
import defpackage.ibl;
import defpackage.jbl;
import defpackage.jz1;
import defpackage.k4q;
import defpackage.k73;
import defpackage.kbl;
import defpackage.l86;
import defpackage.lbl;
import defpackage.m7z;
import defpackage.nn20;
import defpackage.o6x;
import defpackage.on20;
import defpackage.onu;
import defpackage.p6x;
import defpackage.pbl;
import defpackage.q6x;
import defpackage.qbl;
import defpackage.rbl;
import defpackage.rzw;
import defpackage.tx9;
import defpackage.u;
import defpackage.vd;
import defpackage.w0v;
import defpackage.w86;
import defpackage.wal;
import defpackage.x86;
import defpackage.y76;
import defpackage.yal;
import defpackage.yb3;
import defpackage.yl20;
import defpackage.z76;
import defpackage.z9x;
import defpackage.zhh;
import defpackage.zm20;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class MotionLayout extends ConstraintLayout implements awm {
    public static boolean V1;
    public boolean A;
    public float A1;
    public final HashMap B;
    public boolean B1;
    public long C;
    public int C1;
    public float D;
    public int D1;
    public float E;
    public int E1;
    public float F;
    public int F1;
    public long G;
    public int G1;
    public float H;
    public int H1;
    public boolean I;
    public float I1;
    public boolean J;
    public final dhh J1;
    public int K;
    public boolean K1;
    public gbl L;
    public ibl L1;
    public boolean M;
    public w0v M1;
    public final z9x N;
    public final Rect N1;
    public final fbl O;
    public boolean O1;
    public d89 P;
    public kbl P1;
    public int Q;
    public final hbl Q1;
    public int R;
    public boolean R1;
    public boolean S;
    public final RectF S1;
    public float T;
    public View T1;
    public float U;
    public Matrix U1;
    public long V;
    public float W;
    public boolean i1;
    public rbl r;
    public ebl s;
    public Interpolator t;
    public float u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int y1;
    public int z;
    public long z1;

    public MotionLayout(Context context) {
        super(context);
        this.t = null;
        this.u = 0.0f;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = true;
        this.B = new HashMap();
        this.C = 0L;
        this.D = 1.0f;
        this.E = 0.0f;
        this.F = 0.0f;
        this.H = 0.0f;
        this.J = false;
        this.K = 0;
        this.M = false;
        this.N = new z9x();
        this.O = new fbl(this);
        this.S = false;
        this.i1 = false;
        this.y1 = 0;
        this.z1 = -1L;
        this.A1 = 0.0f;
        this.B1 = false;
        this.J1 = new dhh((byte) 0);
        this.K1 = false;
        this.M1 = null;
        new HashMap();
        this.N1 = new Rect();
        this.O1 = false;
        this.P1 = kbl.UNDEFINED;
        this.Q1 = new hbl(this);
        this.R1 = false;
        this.S1 = new RectF();
        this.T1 = null;
        this.U1 = null;
        new ArrayList();
        u(null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    public final void A(int i, float f, float f2) {
        float f3;
        m7z m7zVar;
        m7z m7zVar2;
        m7z m7zVar3;
        m7z m7zVar4;
        m7z m7zVar5;
        m7z m7zVar6;
        m7z m7zVar7;
        qbl qblVar;
        float f4;
        m7z m7zVar8;
        float f5 = f;
        if (this.r == null || this.F == f5) {
            return;
        }
        this.M = true;
        this.C = getNanoTime();
        rbl rblVar = this.r;
        qbl qblVar2 = rblVar.c;
        float f6 = (qblVar2 != null ? qblVar2.h : rblVar.j) / 1000.0f;
        this.D = f6;
        this.H = f5;
        this.J = true;
        z9x z9xVar = this.N;
        float f7 = 0.0f;
        if (i != 0 && i != 1 && i != 2) {
            f3 = 1.0f;
            fbl fblVar = this.O;
            if (i == 4) {
                float f8 = this.F;
                float f9 = rblVar.f();
                fblVar.a = f2;
                fblVar.b = f8;
                fblVar.c = f9;
                this.s = fblVar;
            } else if (i == 5) {
                float f10 = this.F;
                float f11 = rblVar.f();
                if (f2 > 0.0f) {
                    float f12 = f2 / f11;
                    if (((f2 * f12) - (((f11 * f12) * f12) / 2.0f)) + f10 > 1.0f) {
                        float f13 = this.F;
                        float f14 = this.r.f();
                        fblVar.a = f2;
                        fblVar.b = f13;
                        fblVar.c = f14;
                        this.s = fblVar;
                    } else {
                        float f15 = this.F;
                        float f16 = this.D;
                        float f17 = this.r.f();
                        qblVar = this.r.c;
                        if (qblVar != null || (m7zVar8 = qblVar.l) == null) {
                            f4 = 0.0f;
                        } else {
                            f4 = m7zVar8.s;
                        }
                        this.N.b(f15, f5, f2, f16, f17, f4);
                        this.u = 0.0f;
                        int i2 = this.w;
                        this.H = f5;
                        this.w = i2;
                        this.s = z9xVar;
                    }
                } else {
                    float f18 = (-f2) / f11;
                    if ((((f11 * f18) * f18) / 2.0f) + (f2 * f18) + f10 < 0.0f) {
                        float f19 = this.F;
                        float f110 = this.r.f();
                        fblVar.a = f2;
                        fblVar.b = f19;
                        fblVar.c = f110;
                        this.s = fblVar;
                    } else {
                        float f111 = this.F;
                        float f112 = this.D;
                        float f113 = this.r.f();
                        qblVar = this.r.c;
                        if (qblVar != null) {
                            f4 = 0.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        this.N.b(f111, f5, f2, f112, f113, f4);
                        this.u = 0.0f;
                        int i3 = this.w;
                        this.H = f5;
                        this.w = i3;
                        this.s = z9xVar;
                    }
                }
            } else if (i == 6 || i == 7) {
            }
            this.I = false;
            this.C = getNanoTime();
            invalidate();
        }
        f3 = 1.0f;
        if (i == 1 || i == 7) {
            f5 = 0.0f;
        } else if (i == 2 || i == 6) {
            f5 = f3;
        }
        int i4 = (qblVar2 == null || (m7zVar7 = qblVar2.l) == null) ? 0 : m7zVar7.D;
        float f20 = this.F;
        int i5 = i4;
        z9x z9xVar2 = this.N;
        if (i5 == 0) {
            float f21 = rblVar.f();
            qbl qblVar3 = this.r.c;
            if (qblVar3 != null && (m7zVar6 = qblVar3.l) != null) {
                f7 = m7zVar6.s;
            }
            z9xVar2.b(f20, f5, f2, f6, f21, f7);
        } else {
            float f22 = (qblVar2 == null || (m7zVar5 = qblVar2.l) == null) ? 0.0f : m7zVar5.z;
            float f23 = (qblVar2 == null || (m7zVar4 = qblVar2.l) == null) ? 0.0f : m7zVar4.A;
            float f24 = (qblVar2 == null || (m7zVar3 = qblVar2.l) == null) ? 0.0f : m7zVar3.y;
            float f25 = (qblVar2 == null || (m7zVar2 = qblVar2.l) == null) ? 0.0f : m7zVar2.B;
            int i6 = (qblVar2 == null || (m7zVar = qblVar2.l) == null) ? 0 : m7zVar.C;
            rzw rzwVar = z9xVar2.b;
            if (rzwVar == null) {
                rzwVar = new rzw();
                rzwVar.a = 0.5d;
                rzwVar.i = 0;
                z9xVar2.b = rzwVar;
            }
            z9xVar2.c = rzwVar;
            rzwVar.c = f5;
            rzwVar.a = f24;
            rzwVar.e = f20;
            rzwVar.b = f23;
            rzwVar.g = f22;
            rzwVar.h = f25;
            rzwVar.i = i6;
            rzwVar.d = 0.0f;
        }
        int i7 = this.w;
        this.H = f5;
        this.w = i7;
        this.s = z9xVar;
        this.I = false;
        this.C = getNanoTime();
        invalidate();
    }

    public final void B(int i) {
        q6x q6xVar;
        if (!isAttachedToWindow()) {
            ibl iblVar = this.L1;
            if (iblVar == null) {
                iblVar = new ibl(this);
                this.L1 = iblVar;
            }
            iblVar.d = i;
            return;
        }
        rbl rblVar = this.r;
        if (rblVar != null && (q6xVar = rblVar.b) != null) {
            int i2 = this.w;
            o6x o6xVar = (o6x) q6xVar.a.get(i);
            if (o6xVar != null) {
                ArrayList arrayList = o6xVar.b;
                int i3 = o6xVar.c;
                if (i3 != i2) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            i2 = i3;
                            break;
                        }
                    } while (i2 != ((p6x) it.next()).e);
                }
            } else {
                i2 = i;
            }
            if (i2 != -1) {
                i = i2;
            }
        }
        int i4 = this.w;
        if (i4 == i) {
            return;
        }
        if (this.v == i) {
            p(0.0f);
            return;
        }
        if (this.x == i) {
            p(1.0f);
            return;
        }
        this.x = i;
        if (i4 != -1) {
            y(i4, i);
            p(1.0f);
            this.F = 0.0f;
            p(1.0f);
            this.M1 = null;
            return;
        }
        this.M = false;
        this.H = 1.0f;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = getNanoTime();
        this.C = getNanoTime();
        this.I = false;
        this.s = null;
        rbl rblVar2 = this.r;
        qbl qblVar = rblVar2.c;
        this.D = (qblVar != null ? qblVar.h : rblVar2.j) / 1000.0f;
        this.v = -1;
        rblVar2.m(-1, this.x);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        HashMap map = this.B;
        map.clear();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            map.put(childAt, new yal(childAt));
            sparseArray.put(childAt.getId(), (yal) map.get(childAt));
        }
        this.J = true;
        l86 l86VarB = this.r.b(i);
        hbl hblVar = this.Q1;
        hblVar.e(null, l86VarB);
        w();
        hblVar.a();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            yal yalVar = (yal) map.get(childAt2);
            if (yalVar != null) {
                lbl lblVar = yalVar.f;
                lblVar.d = 0.0f;
                lblVar.e = 0.0f;
                lblVar.d(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                wal walVar = yalVar.h;
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                walVar.d = childAt2.getVisibility();
                walVar.f = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                walVar.g = childAt2.getElevation();
                walVar.h = childAt2.getRotation();
                walVar.i = childAt2.getRotationX();
                walVar.b = childAt2.getRotationY();
                walVar.j = childAt2.getScaleX();
                walVar.k = childAt2.getScaleY();
                walVar.l = childAt2.getPivotX();
                walVar.m = childAt2.getPivotY();
                walVar.n = childAt2.getTranslationX();
                walVar.o = childAt2.getTranslationY();
                walVar.p = childAt2.getTranslationZ();
            }
        }
        int width = getWidth();
        int height = getHeight();
        for (int i7 = 0; i7 < childCount; i7++) {
            yal yalVar2 = (yal) map.get(getChildAt(i7));
            if (yalVar2 != null) {
                this.r.e(yalVar2);
                yalVar2.g(width, height, getNanoTime());
            }
        }
        qbl qblVar2 = this.r.c;
        float f = qblVar2 != null ? qblVar2.i : 0.0f;
        if (f != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i8 = 0; i8 < childCount; i8++) {
                lbl lblVar2 = ((yal) map.get(getChildAt(i8))).g;
                float f2 = lblVar2.g + lblVar2.f;
                fMin = Math.min(fMin, f2);
                fMax = Math.max(fMax, f2);
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                yal yalVar3 = (yal) map.get(getChildAt(i9));
                lbl lblVar3 = yalVar3.g;
                float f3 = lblVar3.f;
                float f4 = lblVar3.g;
                yalVar3.n = 1.0f / (1.0f - f);
                yalVar3.m = f - ((((f3 + f4) - fMin) * f) / (fMax - fMin));
            }
        }
        this.E = 0.0f;
        this.F = 0.0f;
        this.J = true;
        invalidate();
    }

    public final void C(int i, l86 l86Var) {
        rbl rblVar = this.r;
        if (rblVar != null) {
            rblVar.g.put(i, l86Var);
        }
        this.Q1.e(this.r.b(this.v), this.r.b(this.x));
        w();
        if (this.w == i) {
            l86Var.b(this);
        }
    }

    public final void D(int i, View... viewArr) {
        rbl rblVar = this.r;
        if (rblVar == null) {
            Log.e("MotionLayout", " no motionScene");
            return;
        }
        f2w f2wVar = rblVar.q;
        f2wVar.getClass();
        MotionLayout motionLayout = (MotionLayout) f2wVar.c;
        ArrayList arrayList = new ArrayList();
        on20 on20Var = null;
        for (on20 on20Var2 : (ArrayList) f2wVar.d) {
            if (on20Var2.a == i) {
                for (View view : viewArr) {
                    if (on20Var2.b(view)) {
                        arrayList.add(view);
                    }
                }
                if (arrayList.isEmpty()) {
                    on20Var = on20Var2;
                } else {
                    View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                    on20Var = on20Var2;
                    int currentState = motionLayout.getCurrentState();
                    if (on20Var.e == 2) {
                        on20Var.a(f2wVar, motionLayout, currentState, null, viewArr2);
                    } else if (currentState == -1) {
                        Log.w("ViewTransitionController", "No support for ViewTransition within transition yet. Currently: ".concat(motionLayout.toString()));
                    } else {
                        rbl rblVar2 = motionLayout.r;
                        l86 l86VarB = rblVar2 == null ? null : rblVar2.b(currentState);
                        if (l86VarB != null) {
                            on20Var.a(f2wVar, motionLayout, currentState, l86VarB, viewArr2);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        if (on20Var == null) {
            Log.e("ViewTransitionController", " Could not find ViewTransition");
        }
    }

    @Override // defpackage.zvm
    public final void b(View view, View view2, int i, int i2) {
        this.V = getNanoTime();
        this.W = 0.0f;
        this.T = 0.0f;
        this.U = 0.0f;
    }

    @Override // defpackage.zvm
    public final void c(View view, int i) {
        m7z m7zVar;
        int i2;
        rbl rblVar = this.r;
        if (rblVar != null) {
            float f = this.W;
            if (f == 0.0f) {
                return;
            }
            float f2 = this.T / f;
            float f3 = this.U / f;
            qbl qblVar = rblVar.c;
            if (qblVar == null || (m7zVar = qblVar.l) == null) {
                return;
            }
            float[] fArr = m7zVar.n;
            m7zVar.m = false;
            MotionLayout motionLayout = m7zVar.r;
            float progress = motionLayout.getProgress();
            m7zVar.r.s(fArr, m7zVar.d, progress, m7zVar.h, m7zVar.g);
            float f4 = m7zVar.k;
            float f5 = f4 != 0.0f ? (f2 * f4) / fArr[0] : (f3 * m7zVar.l) / fArr[1];
            if (!Float.isNaN(f5)) {
                progress += f5 / 3.0f;
            }
            if (progress == 0.0f || progress == 1.0f || (i2 = m7zVar.c) == 3) {
                return;
            }
            motionLayout.A(i2, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f5);
        }
    }

    @Override // defpackage.zvm
    public final void d(View view, int i, int i2, int[] iArr, int i3) throws Throwable {
        qbl qblVar;
        boolean z;
        float f;
        float f2;
        m7z m7zVar;
        float f3;
        m7z m7zVar2;
        m7z m7zVar3;
        m7z m7zVar4;
        int i4;
        rbl rblVar = this.r;
        if (rblVar == null || (qblVar = rblVar.c) == null || (z = qblVar.o)) {
            return;
        }
        int i5 = -1;
        if (z || (m7zVar4 = qblVar.l) == null || (i4 = m7zVar4.e) == -1 || view.getId() == i4) {
            qbl qblVar2 = rblVar.c;
            if ((qblVar2 == null || (m7zVar3 = qblVar2.l) == null) ? false : m7zVar3.u) {
                m7z m7zVar5 = qblVar.l;
                if (m7zVar5 != null && (m7zVar5.w & 4) != 0) {
                    i5 = i2;
                }
                float f4 = this.E;
                if ((f4 == 1.0f || f4 == 0.0f) && view.canScrollVertically(i5)) {
                    return;
                }
            }
            m7z m7zVar6 = qblVar.l;
            if (m7zVar6 == null || (m7zVar6.w & 1) == 0) {
                f = 1.0f;
                f2 = 0.0f;
            } else {
                float f5 = i;
                float f6 = i2;
                qbl qblVar3 = rblVar.c;
                if (qblVar3 == null || (m7zVar2 = qblVar3.l) == null) {
                    f = 1.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    float[] fArr = m7zVar2.n;
                    f2 = 0.0f;
                    f = 1.0f;
                    m7zVar2.r.s(fArr, m7zVar2.d, m7zVar2.r.getProgress(), m7zVar2.h, m7zVar2.g);
                    float f7 = m7zVar2.k;
                    if (f7 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f3 = (f5 * f7) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f3 = (f6 * m7zVar2.l) / fArr[1];
                    }
                }
                float f8 = this.F;
                if ((f8 <= f2 && f3 < f2) || (f8 >= f && f3 > f2)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new yb3(view, (byte) 1));
                    return;
                }
            }
            float f9 = this.E;
            long nanoTime = getNanoTime();
            float f10 = i;
            this.T = f10;
            float f11 = i2;
            this.U = f11;
            this.W = (float) ((nanoTime - this.V) * 1.0E-9d);
            this.V = nanoTime;
            qbl qblVar4 = rblVar.c;
            if (qblVar4 != null && (m7zVar = qblVar4.l) != null) {
                float[] fArr2 = m7zVar.n;
                MotionLayout motionLayout = m7zVar.r;
                float progress = motionLayout.getProgress();
                if (!m7zVar.m) {
                    m7zVar.m = true;
                    motionLayout.setProgress(progress);
                }
                m7zVar.r.s(fArr2, m7zVar.d, progress, m7zVar.h, m7zVar.g);
                if (Math.abs((m7zVar.l * fArr2[1]) + (m7zVar.k * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f12 = m7zVar.k;
                float fMax = Math.max(Math.min(progress + (f12 != f2 ? (f10 * f12) / fArr2[0] : (f11 * m7zVar.l) / fArr2[1]), f), f2);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f9 != this.E) {
                iArr[0] = i;
                iArr[1] = i2;
            }
            r(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.S = true;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws Throwable {
        boolean z;
        int i;
        int i2;
        Paint paint;
        int i3;
        Paint paint2;
        float fMin;
        double dC;
        lbl lblVar;
        String resourceEntryName;
        f2w f2wVar;
        Canvas canvas2 = canvas;
        r(false);
        rbl rblVar = this.r;
        if (rblVar != null && (f2wVar = rblVar.q) != null) {
            ArrayList arrayList = (ArrayList) f2wVar.g;
            ArrayList arrayList2 = (ArrayList) f2wVar.f;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((nn20) it.next()).a();
                }
                ((ArrayList) f2wVar.f).removeAll(arrayList);
                arrayList.clear();
                if (((ArrayList) f2wVar.f).isEmpty()) {
                    f2wVar.f = null;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (this.r == null) {
            return;
        }
        if ((this.K & 1) == 1 && !isInEditMode()) {
            this.y1++;
            long nanoTime = getNanoTime();
            long j = this.z1;
            if (j != -1) {
                long j2 = nanoTime - j;
                if (j2 > 200000000) {
                    this.A1 = ((int) ((this.y1 / (j2 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.y1 = 0;
                    this.z1 = nanoTime;
                }
            } else {
                this.z1 = nanoTime;
            }
            Paint paint3 = new Paint();
            paint3.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.A1);
            sb.append(" fps ");
            int i4 = this.v;
            StringBuilder sb2 = new StringBuilder(u.p(sb, i4 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i4), " -> "));
            int i5 = this.x;
            sb2.append(i5 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i5));
            sb2.append(" (progress: ");
            sb2.append(progress);
            sb2.append(" ) state=");
            int i6 = this.w;
            if (i6 == -1) {
                resourceEntryName = "undefined";
            } else {
                resourceEntryName = i6 != -1 ? getContext().getResources().getResourceEntryName(i6) : "UNDEFINED";
            }
            sb2.append(resourceEntryName);
            String string = sb2.toString();
            paint3.setColor(-16777216);
            canvas2.drawText(string, 11.0f, getHeight() - 29, paint3);
            paint3.setColor(-7864184);
            canvas2.drawText(string, 10.0f, getHeight() - 30, paint3);
        }
        if (this.K > 1) {
            gbl gblVar = this.L;
            if (gblVar == null) {
                gblVar = new gbl(this);
                this.L = gblVar;
            }
            rbl rblVar2 = this.r;
            qbl qblVar = rblVar2.c;
            int i7 = qblVar != null ? qblVar.h : rblVar2.j;
            int i8 = this.K;
            Paint paint4 = (Paint) gblVar.i;
            Paint paint5 = (Paint) gblVar.h;
            Paint paint6 = (Paint) gblVar.k;
            Paint paint7 = (Paint) gblVar.g;
            MotionLayout motionLayout = (MotionLayout) gblVar.m;
            HashMap map = this.B;
            if (map == null || map.size() == 0) {
                return;
            }
            canvas2.save();
            if (!motionLayout.isInEditMode() && (i8 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.x) + ServerSentEventKt.COLON + motionLayout.getProgress();
                canvas2.drawText(str, 10.0f, motionLayout.getHeight() - 30, (Paint) gblVar.j);
                canvas2.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint7);
            }
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                yal yalVar = (yal) it2.next();
                lbl lblVar2 = yalVar.f;
                lbl lblVar3 = yalVar.f;
                ArrayList arrayList3 = yalVar.u;
                int iMax = lblVar2.c;
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    iMax = Math.max(iMax, ((lbl) it3.next()).c);
                }
                int iMax2 = Math.max(iMax, yalVar.g.c);
                if (i8 > 0 && iMax2 == 0) {
                    iMax2 = 1;
                }
                if (iMax2 != 0) {
                    float[] fArr = (float[]) gblVar.d;
                    int[] iArr = (int[]) gblVar.a;
                    double[] dArrR = yalVar.j[0].R();
                    Iterator it4 = arrayList3.iterator();
                    int i9 = 0;
                    while (it4.hasNext()) {
                        iArr[i9] = ((lbl) it4.next()).p;
                        i9++;
                        it2 = it2;
                    }
                    Iterator it5 = it2;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < dArrR.length) {
                        lbl lblVar4 = lblVar3;
                        int i12 = i10;
                        yalVar.j[0].O(dArrR[i10], yalVar.p);
                        lblVar4.c(dArrR[i12], yalVar.o, yalVar.p, fArr, i11);
                        i11 += 2;
                        i10 = i12 + 1;
                        lblVar3 = lblVar4;
                        arrayList3 = arrayList3;
                    }
                    lbl lblVar5 = lblVar3;
                    ArrayList arrayList4 = arrayList3;
                    gblVar.b = i11 / 2;
                    if (iMax2 >= 1) {
                        int i13 = i7 / 16;
                        float[] fArr2 = (float[]) gblVar.c;
                        if (fArr2 == null || fArr2.length != i13 * 2) {
                            gblVar.c = new float[i13 * 2];
                            gblVar.f = new Path();
                        }
                        canvas2.translate(1.0f, 1.0f);
                        paint7.setColor(1996488704);
                        paint6.setColor(1996488704);
                        paint5.setColor(1996488704);
                        paint4.setColor(1996488704);
                        float[] fArr3 = (float[]) gblVar.c;
                        float f = 1.0f / (i13 - 1);
                        HashMap map2 = yalVar.y;
                        zm20 zm20Var = map2 == null ? null : (zm20) map2.get("translationX");
                        float f2 = 1.0f;
                        HashMap map3 = yalVar.y;
                        zm20 zm20Var2 = map3 == null ? null : (zm20) map3.get("translationY");
                        i = i7;
                        HashMap map4 = yalVar.z;
                        yl20 yl20Var = map4 == null ? null : (yl20) map4.get("translationX");
                        HashMap map5 = yalVar.z;
                        yl20 yl20Var2 = map5 == null ? null : (yl20) map5.get("translationY");
                        int i14 = 0;
                        while (true) {
                            float f3 = Float.NaN;
                            float f4 = 0.0f;
                            if (i14 >= i13) {
                                break;
                            }
                            int i15 = i13;
                            float f5 = i14 * f;
                            float f6 = yalVar.n;
                            if (f6 != f2) {
                                float f7 = yalVar.m;
                                fMin = f5 < f7 ? 0.0f : f5;
                                i3 = i8;
                                paint2 = paint4;
                                if (fMin > f7 && fMin < 1.0d) {
                                    fMin = Math.min((fMin - f7) * f6, f2);
                                }
                            } else {
                                i3 = i8;
                                paint2 = paint4;
                                fMin = f5;
                            }
                            double d = fMin;
                            tx9 tx9Var = lblVar2.b;
                            Iterator it6 = arrayList4.iterator();
                            while (it6.hasNext()) {
                                Iterator it7 = it6;
                                lbl lblVar6 = (lbl) it6.next();
                                int i16 = i14;
                                tx9 tx9Var2 = lblVar6.b;
                                if (tx9Var2 != null) {
                                    float f8 = lblVar6.d;
                                    if (f8 < fMin) {
                                        f4 = f8;
                                        tx9Var = tx9Var2;
                                    } else if (Float.isNaN(f3)) {
                                        f3 = lblVar6.d;
                                    }
                                }
                                it6 = it7;
                                i14 = i16;
                            }
                            int i17 = i14;
                            if (tx9Var != null) {
                                if (Float.isNaN(f3)) {
                                    f3 = 1.0f;
                                }
                                float f9 = f3 - f4;
                                dC = (((float) tx9Var.c((fMin - f4) / f9)) * f9) + f4;
                            } else {
                                dC = d;
                            }
                            Paint paint8 = paint5;
                            yalVar.j[0].O(dC, yalVar.p);
                            jz1 jz1Var = yalVar.k;
                            if (jz1Var != null) {
                                double[] dArr = yalVar.p;
                                lblVar = lblVar2;
                                if (dArr.length > 0) {
                                    jz1Var.O(dC, dArr);
                                }
                            } else {
                                lblVar = lblVar2;
                            }
                            int i18 = i17 * 2;
                            lblVar5.c(dC, yalVar.o, yalVar.p, fArr3, i18);
                            if (yl20Var != null) {
                                fArr3[i18] = yl20Var.a(fMin) + fArr3[i18];
                            } else if (zm20Var != null) {
                                fArr3[i18] = zm20Var.a(fMin) + fArr3[i18];
                            }
                            if (yl20Var2 != null) {
                                int i19 = i18 + 1;
                                fArr3[i19] = yl20Var2.a(fMin) + fArr3[i19];
                            } else if (zm20Var2 != null) {
                                int i20 = i18 + 1;
                                fArr3[i20] = zm20Var2.a(fMin) + fArr3[i20];
                            }
                            i14 = i17 + 1;
                            i13 = i15;
                            i8 = i3;
                            paint4 = paint2;
                            paint5 = paint8;
                            lblVar2 = lblVar;
                            f2 = 1.0f;
                        }
                        lbl lblVar7 = lblVar2;
                        i2 = i8;
                        gblVar.d(canvas2, iMax2, gblVar.b, yalVar);
                        paint7.setColor(-21965);
                        paint = paint5;
                        paint.setColor(-2067046);
                        paint6.setColor(-2067046);
                        paint4.setColor(-13391360);
                        canvas2.translate(-1.0f, -1.0f);
                        gblVar.d(canvas2, iMax2, gblVar.b, yalVar);
                        char c = 5;
                        if (iMax2 == 5) {
                            float[] fArr4 = (float[]) gblVar.e;
                            ((Path) gblVar.f).reset();
                            int i21 = 0;
                            while (i21 <= 50) {
                                char c2 = c;
                                yalVar.j[0].O(yalVar.a(i21 / 50.0f, null), yalVar.p);
                                int[] iArr2 = yalVar.o;
                                double[] dArr2 = yalVar.p;
                                lbl lblVar8 = lblVar7;
                                float fSin = lblVar8.f;
                                float fCos = lblVar8.g;
                                float f10 = lblVar8.h;
                                float f11 = lblVar8.i;
                                int i22 = 0;
                                while (true) {
                                    int[] iArr3 = iArr2;
                                    if (i22 >= iArr2.length) {
                                        break;
                                    }
                                    float f12 = (float) dArr2[i22];
                                    int i23 = iArr3[i22];
                                    if (i23 == 1) {
                                        fSin = f12;
                                    } else if (i23 == 2) {
                                        fCos = f12;
                                    } else if (i23 == 3) {
                                        f10 = f12;
                                    } else if (i23 == 4) {
                                        f11 = f12;
                                    }
                                    i22++;
                                    iArr2 = iArr3;
                                }
                                if (lblVar8.n != null) {
                                    double d2 = fSin;
                                    double d3 = fCos;
                                    fSin = (float) (((Math.sin(d3) * d2) + 0.0d) - ((double) (f10 / 2.0f)));
                                    fCos = (float) ((0.0d - (Math.cos(d3) * d2)) - ((double) (f11 / 2.0f)));
                                }
                                float f13 = f10 + fSin;
                                float f14 = f11 + fCos;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f15 = fSin + 0.0f;
                                float f16 = fCos + 0.0f;
                                float f17 = f13 + 0.0f;
                                float f18 = f14 + 0.0f;
                                fArr4[0] = f15;
                                fArr4[1] = f16;
                                fArr4[2] = f17;
                                fArr4[3] = f16;
                                fArr4[4] = f17;
                                fArr4[c2] = f18;
                                fArr4[6] = f15;
                                fArr4[7] = f18;
                                ((Path) gblVar.f).moveTo(f15, f16);
                                ((Path) gblVar.f).lineTo(fArr4[2], fArr4[3]);
                                ((Path) gblVar.f).lineTo(fArr4[4], fArr4[c2]);
                                ((Path) gblVar.f).lineTo(fArr4[6], fArr4[7]);
                                ((Path) gblVar.f).close();
                                i21++;
                                lblVar7 = lblVar8;
                                c = c2;
                            }
                            z = true;
                            paint7.setColor(1140850688);
                            canvas2 = canvas;
                            canvas2.translate(2.0f, 2.0f);
                            canvas2.drawPath((Path) gblVar.f, paint7);
                            canvas2.translate(-2.0f, -2.0f);
                            paint7.setColor(-65536);
                            canvas2.drawPath((Path) gblVar.f, paint7);
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                        i = i7;
                        i2 = i8;
                        paint = paint5;
                    }
                    paint5 = paint;
                    it2 = it5;
                    i7 = i;
                    i8 = i2;
                }
            }
            canvas2.restore();
        }
    }

    @Override // defpackage.awm
    public final void g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.S || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.S = false;
    }

    public int[] getConstraintSetIds() {
        rbl rblVar = this.r;
        if (rblVar == null) {
            return null;
        }
        SparseArray sparseArray = rblVar.g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = sparseArray.keyAt(i);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.w;
    }

    public ArrayList<qbl> getDefinedTransitions() {
        rbl rblVar = this.r;
        if (rblVar == null) {
            return null;
        }
        return rblVar.d;
    }

    public d89 getDesignTool() {
        d89 d89Var = this.P;
        if (d89Var != null) {
            return d89Var;
        }
        d89 d89Var2 = new d89();
        this.P = d89Var2;
        return d89Var2;
    }

    public int getEndState() {
        return this.x;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.F;
    }

    public rbl getScene() {
        return this.r;
    }

    public int getStartState() {
        return this.v;
    }

    public float getTargetPosition() {
        return this.H;
    }

    public Bundle getTransitionState() {
        ibl iblVar = this.L1;
        if (iblVar == null) {
            iblVar = new ibl(this);
            this.L1 = iblVar;
        }
        MotionLayout motionLayout = iblVar.e;
        iblVar.d = motionLayout.x;
        iblVar.c = motionLayout.v;
        iblVar.b = motionLayout.getVelocity();
        iblVar.a = motionLayout.getProgress();
        ibl iblVar2 = this.L1;
        iblVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", iblVar2.a);
        bundle.putFloat("motion.velocity", iblVar2.b);
        bundle.putInt("motion.StartState", iblVar2.c);
        bundle.putInt("motion.EndState", iblVar2.d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        rbl rblVar = this.r;
        if (rblVar != null) {
            qbl qblVar = rblVar.c;
            this.D = (qblVar != null ? qblVar.h : rblVar.j) / 1000.0f;
        }
        return (long) (this.D * 1000.0f);
    }

    public float getVelocity() {
        return this.u;
    }

    @Override // defpackage.zvm
    public final boolean i(View view, View view2, int i, int i2) {
        qbl qblVar;
        m7z m7zVar;
        rbl rblVar = this.r;
        return (rblVar == null || (qblVar = rblVar.c) == null || (m7zVar = qblVar.l) == null || (m7zVar.w & 2) != 0) ? false : true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void l(int i) {
        this.l = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Throwable {
        qbl qblVar;
        int i;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        rbl rblVar = this.r;
        if (rblVar != null && (i = this.w) != -1) {
            l86 l86VarB = rblVar.b(i);
            rbl rblVar2 = this.r;
            SparseArray sparseArray = rblVar2.g;
            loop0: for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                int iKeyAt = sparseArray.keyAt(i2);
                SparseIntArray sparseIntArray = rblVar2.i;
                int i3 = sparseIntArray.get(iKeyAt);
                int size = sparseIntArray.size();
                while (true) {
                    if (i3 > 0) {
                        if (i3 != iKeyAt) {
                            int i4 = size - 1;
                            if (size >= 0) {
                                i3 = sparseIntArray.get(i3);
                                size = i4;
                            }
                        }
                        Log.e("MotionScene", "Cannot be derived from yourself");
                        break loop0;
                    }
                    rblVar2.l(iKeyAt, this);
                }
            }
            if (l86VarB != null) {
                l86VarB.b(this);
            }
            this.v = this.w;
        }
        v();
        ibl iblVar = this.L1;
        if (iblVar != null) {
            if (this.O1) {
                post(new vd(this, (byte) 16));
                return;
            } else {
                iblVar.a();
                return;
            }
        }
        rbl rblVar3 = this.r;
        if (rblVar3 == null || (qblVar = rblVar3.c) == null || qblVar.n != 4) {
            return;
        }
        p(1.0f);
        this.M1 = null;
        setState(kbl.SETUP);
        setState(kbl.MOVING);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x011a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0125  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        m7z m7zVar;
        int i;
        RectF rectFB;
        rbl rblVar = this.r;
        if (rblVar == null || !this.A) {
            return false;
        }
        f2w f2wVar = rblVar.q;
        if (f2wVar != null) {
            MotionLayout motionLayout = (MotionLayout) f2wVar.c;
            ArrayList<on20> arrayList = (ArrayList) f2wVar.d;
            int currentState = motionLayout.getCurrentState();
            if (currentState == -1) {
                z = false;
            } else {
                if (((HashSet) f2wVar.e) == null) {
                    f2wVar.e = new HashSet();
                    for (on20 on20Var : arrayList) {
                        int childCount = motionLayout.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = motionLayout.getChildAt(i2);
                            if (on20Var.c(childAt)) {
                                childAt.getId();
                                ((HashSet) f2wVar.e).add(childAt);
                            }
                        }
                    }
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Rect rect = new Rect();
                int action = motionEvent.getAction();
                ArrayList arrayList2 = (ArrayList) f2wVar.f;
                int i3 = 2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    for (nn20 nn20Var : (ArrayList) f2wVar.f) {
                        Rect rect2 = nn20Var.l;
                        if (action != 1) {
                            if (action == 2) {
                                nn20Var.c.b.getHitRect(rect2);
                                if (!rect2.contains((int) x, (int) y) && !nn20Var.h) {
                                    nn20Var.b();
                                }
                            }
                        } else if (!nn20Var.h) {
                            nn20Var.b();
                        }
                    }
                }
                z = false;
                if (action == 0 || action == 1) {
                    rbl rblVar2 = motionLayout.r;
                    l86 l86VarB = rblVar2 == null ? null : rblVar2.b(currentState);
                    for (on20 on20Var2 : arrayList) {
                        int i4 = on20Var2.b;
                        if (i4 == 1) {
                            if (action == 0) {
                                for (View view : (HashSet) f2wVar.e) {
                                    if (on20Var2.c(view)) {
                                        view.getHitRect(rect);
                                        if (rect.contains((int) x, (int) y)) {
                                            on20Var2.a(f2wVar, motionLayout, currentState, l86VarB, view);
                                        }
                                    }
                                }
                            }
                        } else if (i4 == i3) {
                            if (action == 1) {
                                while (r2.hasNext()) {
                                    if (on20Var2.c(view)) {
                                        view.getHitRect(rect);
                                        if (rect.contains((int) x, (int) y)) {
                                            on20Var2.a(f2wVar, motionLayout, currentState, l86VarB, view);
                                        }
                                    }
                                }
                            }
                        } else if (i4 == 3 && action == 0) {
                            while (r2.hasNext()) {
                                if (on20Var2.c(view)) {
                                    view.getHitRect(rect);
                                    if (rect.contains((int) x, (int) y)) {
                                        on20Var2.a(f2wVar, motionLayout, currentState, l86VarB, view);
                                    }
                                }
                            }
                        }
                        i3 = 2;
                    }
                }
            }
        } else {
            z = false;
        }
        qbl qblVar = this.r.c;
        if (qblVar == null || qblVar.o || (m7zVar = qblVar.l) == null) {
            return z;
        }
        if ((motionEvent.getAction() == 0 && (rectFB = m7zVar.b(this, new RectF())) != null && !rectFB.contains(motionEvent.getX(), motionEvent.getY())) || (i = m7zVar.e) == -1) {
            return z;
        }
        View view2 = this.T1;
        if (view2 == null || view2.getId() != i) {
            this.T1 = findViewById(i);
        }
        View view3 = this.T1;
        if (view3 == null) {
            return z;
        }
        float left = view3.getLeft();
        float top = this.T1.getTop();
        float right = this.T1.getRight();
        float bottom = this.T1.getBottom();
        RectF rectF = this.S1;
        rectF.set(left, top, right, bottom);
        return (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || t((float) this.T1.getLeft(), (float) this.T1.getTop(), this.T1, motionEvent)) ? z : onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.K1 = true;
        try {
            if (this.r == null) {
                super.onLayout(z, i, i2, i3, i4);
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.Q != i5 || this.R != i6) {
                w();
                r(true);
            }
            this.Q = i5;
            this.R = i6;
        } finally {
            this.K1 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00fb A[PHI: r11
  0x00fb: PHI (r11v4 float) = (r11v1 float), (r11v5 float) binds: [B:63:0x0105, B:57:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x012a  */
    /* JADX WARN: Code duplicated, block: B:79:0x012e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0134  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        float f2;
        if (this.r == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z2 = true;
        boolean z3 = (this.y == i && this.z == i2) ? false : true;
        if (this.R1) {
            this.R1 = false;
            v();
            z3 = true;
        }
        if (this.i) {
            z3 = true;
        }
        this.y = i;
        this.z = i2;
        int iG = this.r.g();
        qbl qblVar = this.r.c;
        int i3 = qblVar == null ? -1 : qblVar.c;
        hbl hblVar = this.Q1;
        if ((!z3 && iG == hblVar.e && i3 == hblVar.f) || this.v == -1) {
            if (z3) {
                super.onMeasure(i, i2);
            }
            z = true;
        } else {
            super.onMeasure(i, i2);
            hblVar.e(this.r.b(iG), this.r.b(i3));
            hblVar.f();
            hblVar.e = iG;
            hblVar.f = i3;
            z = false;
        }
        if (this.B1 || z) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingRight = getPaddingRight() + getPaddingLeft();
            x86 x86Var = this.d;
            int iS = x86Var.s() + paddingRight;
            int iM = x86Var.m() + paddingBottom;
            int i4 = this.G1;
            if (i4 == Integer.MIN_VALUE || i4 == 0) {
                int i5 = this.C1;
                iS = (int) ((this.I1 * (this.E1 - i5)) + i5);
                requestLayout();
            }
            int i6 = this.H1;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                int i7 = this.D1;
                iM = (int) ((this.I1 * (this.F1 - i7)) + i7);
                requestLayout();
            }
            setMeasuredDimension(iS, iM);
        }
        float fSignum = Math.signum(this.H - this.F);
        long nanoTime = getNanoTime();
        ebl eblVar = this.s;
        float interpolation = this.F + (!(eblVar instanceof z9x) ? (((nanoTime - this.G) * fSignum) * 1.0E-9f) / this.D : 0.0f);
        if (this.I) {
            interpolation = this.H;
        }
        if (fSignum > 0.0f) {
            f = this.H;
            if (interpolation < f) {
                if (fSignum <= 0.0f) {
                    f = this.H;
                    if (interpolation <= f) {
                        interpolation = f;
                    }
                }
                z2 = false;
            } else {
                interpolation = f;
            }
        } else {
            if (fSignum <= 0.0f) {
                f = this.H;
                if (interpolation <= f) {
                    interpolation = f;
                }
            }
            z2 = false;
        }
        if (eblVar != null && !z2) {
            interpolation = this.M ? eblVar.getInterpolation((nanoTime - this.C) * 1.0E-9f) : eblVar.getInterpolation(interpolation);
        }
        if (fSignum > 0.0f) {
            float f3 = this.H;
            if (interpolation >= f3) {
                interpolation = f3;
            } else if (fSignum <= 0.0f) {
                f2 = this.H;
                if (interpolation <= f2) {
                    interpolation = f2;
                }
            }
        } else if (fSignum <= 0.0f) {
            f2 = this.H;
            if (interpolation <= f2) {
                interpolation = f2;
            }
        }
        this.I1 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.t;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        float f4 = interpolation;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            yal yalVar = (yal) this.B.get(childAt);
            if (yalVar != null) {
                yalVar.d(f4, nanoTime2, this.J1, childAt);
            }
        }
        if (this.B1) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        m7z m7zVar;
        rbl rblVar = this.r;
        if (rblVar != null) {
            boolean zK = k();
            rblVar.p = zK;
            qbl qblVar = rblVar.c;
            if (qblVar == null || (m7zVar = qblVar.l) == null) {
                return;
            }
            m7zVar.c(zK);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: androidx.constraintlayout.motion.widget.MotionLayout
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: androidx.constraintlayout.motion.widget.MotionLayout
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v14 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v20 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v11 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r31) {
        /*
            Method dump skipped, instruction units count: 2031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(float f) {
        rbl rblVar = this.r;
        if (rblVar == null) {
            return;
        }
        float f2 = this.F;
        float f3 = this.E;
        if (f2 != f3 && this.I) {
            this.F = f3;
            f2 = f3;
        }
        if (f2 == f) {
            return;
        }
        this.M = false;
        this.H = f;
        qbl qblVar = rblVar.c;
        this.D = (qblVar != null ? qblVar.h : rblVar.j) / 1000.0f;
        setProgress(f);
        this.s = null;
        this.t = this.r.d();
        this.I = false;
        this.C = getNanoTime();
        this.J = true;
        this.E = f2;
        this.F = f2;
        invalidate();
    }

    public final void q(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            yal yalVar = (yal) this.B.get(getChildAt(i));
            if (yalVar != null && "button".equals(cvt.z(yalVar.b)) && yalVar.A != null) {
                int i2 = 0;
                while (true) {
                    zhh[] zhhVarArr = yalVar.A;
                    if (i2 < zhhVarArr.length) {
                        zhhVarArr[i2].g(yalVar.b, z ? -100.0f : 100.0f);
                        i2++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x0177  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01de  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:149:0x0212  */
    /* JADX WARN: Code duplicated, block: B:186:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0064 A[PHI: r14
  0x0064: PHI (r14v7 float) = (r14v2 float), (r14v9 float) binds: [B:33:0x006e, B:27:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd A[PHI: r3
  0x00dd: PHI (r3v49 float) = (r3v48 float), (r3v50 float), (r3v50 float) binds: [B:50:0x00ab, B:61:0x00d1, B:63:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:77:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0111  */
    /* JADX WARN: Code duplicated, block: B:81:0x0118 A[PHI: r3
  0x0118: PHI (r3v44 float) = (r3v40 float), (r3v45 float) binds: [B:85:0x0122, B:79:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x011a  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:92:0x012f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0146  */
    /* JADX WARN: Code duplicated, block: B:96:0x0148  */
    /* JADX WARN: Code duplicated, block: B:99:0x0151  */
    public final void r(boolean z) throws Throwable {
        boolean z2;
        float f;
        char c;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        yal yalVar;
        float f2;
        boolean z3;
        if (this.G == -1) {
            this.G = getNanoTime();
        }
        float f3 = this.F;
        if (f3 > 0.0f && f3 < 1.0f) {
            this.w = -1;
        }
        boolean z4 = false;
        if (this.i1 || (this.J && (z || this.H != f3))) {
            float fSignum = Math.signum(this.H - f3);
            long nanoTime2 = getNanoTime();
            ebl eblVar = this.s;
            float f4 = eblVar == null ? (((nanoTime2 - this.G) * fSignum) * 1.0E-9f) / this.D : 0.0f;
            float f5 = this.F + f4;
            if (this.I) {
                f5 = this.H;
            }
            if (fSignum > 0.0f) {
                f = this.H;
                if (f5 < f) {
                    if (fSignum <= 0.0f) {
                        f = this.H;
                        if (f5 <= f) {
                            f5 = f;
                            this.J = false;
                            z2 = true;
                        }
                    }
                    z2 = false;
                } else {
                    f5 = f;
                    this.J = false;
                    z2 = true;
                }
            } else {
                if (fSignum <= 0.0f) {
                    f = this.H;
                    if (f5 <= f) {
                        f5 = f;
                        this.J = false;
                        z2 = true;
                    }
                }
                z2 = false;
            }
            this.F = f5;
            this.E = f5;
            this.G = nanoTime2;
            if (eblVar == null || z2) {
                this.u = f4;
            } else {
                if (this.M) {
                    float interpolation2 = eblVar.getInterpolation((nanoTime2 - this.C) * 1.0E-9f);
                    ebl eblVar2 = this.s;
                    z9x z9xVar = this.N;
                    c = eblVar2 == z9xVar ? z9xVar.c.b() ? (char) 2 : (char) 1 : (char) 0;
                    this.F = interpolation2;
                    this.G = nanoTime2;
                    ebl eblVar3 = this.s;
                    if (eblVar3 != null) {
                        float fA = eblVar3.a();
                        this.u = fA;
                        if (Math.abs(fA) * this.D <= 1.0E-5f && c == 2) {
                            this.J = false;
                        }
                        if (fA > 0.0f && interpolation2 >= 1.0f) {
                            this.F = 1.0f;
                            this.J = false;
                            interpolation2 = 1.0f;
                        }
                        if (fA >= 0.0f || interpolation2 > 0.0f) {
                            f5 = interpolation2;
                        } else {
                            this.F = 0.0f;
                            this.J = false;
                            f5 = 0.0f;
                        }
                    } else {
                        f5 = interpolation2;
                    }
                } else {
                    float interpolation3 = eblVar.getInterpolation(f5);
                    ebl eblVar4 = this.s;
                    if (eblVar4 != null) {
                        this.u = eblVar4.a();
                    } else {
                        this.u = ((eblVar4.getInterpolation(f5 + f4) - interpolation3) * fSignum) / f4;
                    }
                    f5 = interpolation3;
                }
                if (Math.abs(this.u) > 1.0E-5f) {
                    setState(kbl.MOVING);
                }
                if (c != 1) {
                    if (fSignum > 0.0f) {
                        f2 = this.H;
                        if (f5 < f2) {
                            f5 = f2;
                            this.J = false;
                        } else if (fSignum <= 0.0f) {
                            f2 = this.H;
                            if (f5 <= f2) {
                                f5 = f2;
                                this.J = false;
                            }
                        }
                    } else if (fSignum <= 0.0f) {
                        f2 = this.H;
                        if (f5 <= f2) {
                            f5 = f2;
                            this.J = false;
                        }
                    }
                    if (f5 < 1.0f || f5 <= 0.0f) {
                        this.J = false;
                        setState(kbl.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.i1 = false;
                nanoTime = getNanoTime();
                this.I1 = f5;
                interpolator = this.t;
                if (interpolator == null) {
                    interpolation = f5;
                } else {
                    interpolation = interpolator.getInterpolation(f5);
                }
                interpolator2 = this.t;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.D) + f5);
                    this.u = interpolation4;
                    this.u = interpolation4 - this.t.getInterpolation(f5);
                }
                for (i = 0; i < childCount; i++) {
                    childAt = getChildAt(i);
                    yalVar = (yal) this.B.get(childAt);
                    if (yalVar != null) {
                        this.i1 = yalVar.d(interpolation, nanoTime, this.J1, childAt) | this.i1;
                    }
                }
                boolean z5 = (fSignum <= 0.0f && f5 >= this.H) || (fSignum <= 0.0f && f5 <= this.H);
                if (!this.i1 && !this.J && z5) {
                    setState(kbl.FINISHED);
                }
                if (this.B1) {
                    requestLayout();
                }
                this.i1 = (!z5) | this.i1;
                if (f5 <= 0.0f && (i4 = this.v) != -1 && this.w != i4) {
                    this.w = i4;
                    this.r.b(i4).a(this);
                    setState(kbl.FINISHED);
                    z4 = true;
                }
                if (f5 >= 1.0d) {
                    i2 = this.w;
                    i3 = this.x;
                    if (i2 != i3) {
                        this.w = i3;
                        this.r.b(i3).a(this);
                        setState(kbl.FINISHED);
                        z4 = true;
                    }
                }
                if (!this.i1 || this.J) {
                    invalidate();
                } else if ((fSignum > 0.0f && f5 == 1.0f) || (fSignum < 0.0f && f5 == 0.0f)) {
                    setState(kbl.FINISHED);
                }
                if (!this.i1 && !this.J && ((fSignum > 0.0f && f5 == 1.0f) || (fSignum < 0.0f && f5 == 0.0f))) {
                    v();
                }
            }
            c = 0;
            if (Math.abs(this.u) > 1.0E-5f) {
                setState(kbl.MOVING);
            }
            if (c != 1) {
                if (fSignum > 0.0f) {
                    f2 = this.H;
                    if (f5 < f2) {
                        f5 = f2;
                        this.J = false;
                    } else if (fSignum <= 0.0f) {
                        f2 = this.H;
                        if (f5 <= f2) {
                            f5 = f2;
                            this.J = false;
                        }
                    }
                } else if (fSignum <= 0.0f) {
                    f2 = this.H;
                    if (f5 <= f2) {
                        f5 = f2;
                        this.J = false;
                    }
                }
                if (f5 < 1.0f) {
                    this.J = false;
                    setState(kbl.FINISHED);
                } else {
                    this.J = false;
                    setState(kbl.FINISHED);
                }
            }
            childCount = getChildCount();
            this.i1 = false;
            nanoTime = getNanoTime();
            this.I1 = f5;
            interpolator = this.t;
            if (interpolator == null) {
                interpolation = f5;
            } else {
                interpolation = interpolator.getInterpolation(f5);
            }
            interpolator2 = this.t;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.D) + f5);
                this.u = interpolation5;
                this.u = interpolation5 - this.t.getInterpolation(f5);
            }
            while (i < childCount) {
                childAt = getChildAt(i);
                yalVar = (yal) this.B.get(childAt);
                if (yalVar != null) {
                    this.i1 = yalVar.d(interpolation, nanoTime, this.J1, childAt) | this.i1;
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.i1) {
                setState(kbl.FINISHED);
            }
            if (this.B1) {
                requestLayout();
            }
            this.i1 = (!z5) | this.i1;
            if (f5 <= 0.0f) {
                this.w = i4;
                this.r.b(i4).a(this);
                setState(kbl.FINISHED);
                z4 = true;
            }
            if (f5 >= 1.0d) {
                i2 = this.w;
                i3 = this.x;
                if (i2 != i3) {
                    this.w = i3;
                    this.r.b(i3).a(this);
                    setState(kbl.FINISHED);
                    z4 = true;
                }
            }
            if (this.i1) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.i1) {
                v();
            }
        }
        float f6 = this.F;
        if (f6 < 1.0f) {
            if (f6 <= 0.0f) {
                int i5 = this.w;
                int i6 = this.v;
                z3 = i5 == i6 ? z4 : true;
                this.w = i6;
            }
            this.R1 |= z4;
            if (z4 && !this.K1) {
                requestLayout();
            }
            this.E = this.F;
        }
        int i7 = this.w;
        int i8 = this.x;
        z3 = i7 == i8 ? z4 : true;
        this.w = i8;
        z4 = z3;
        this.R1 |= z4;
        if (z4) {
            requestLayout();
        }
        this.E = this.F;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        rbl rblVar;
        qbl qblVar;
        if (!this.B1 && this.w == -1 && (rblVar = this.r) != null && (qblVar = rblVar.c) != null) {
            int i = qblVar.q;
            if (i == 0) {
                return;
            }
            if (i == 2) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    ((yal) this.B.get(getChildAt(i2))).d = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    public final void s(float[] fArr, int i, float f, float f2, float f3) {
        double[] dArr;
        View view = (View) this.b.get(i);
        yal yalVar = (yal) this.B.get(view);
        if (yalVar == null) {
            Log.w("MotionLayout", "WARNING could not find view id " + (view == null ? fbu.f(i, "") : view.getContext().getResources().getResourceName(i)));
            return;
        }
        float[] fArr2 = yalVar.v;
        float fA = yalVar.a(f, fArr2);
        k4q[] k4qVarArr = yalVar.j;
        int i2 = 0;
        if (k4qVarArr != null) {
            double d = fA;
            k4qVarArr[0].Q(d, yalVar.q);
            yalVar.j[0].O(d, yalVar.p);
            float f4 = fArr2[0];
            while (true) {
                dArr = yalVar.q;
                if (i2 >= dArr.length) {
                    break;
                }
                dArr[i2] = dArr[i2] * ((double) f4);
                i2++;
            }
            jz1 jz1Var = yalVar.k;
            if (jz1Var != null) {
                double[] dArr2 = yalVar.p;
                if (dArr2.length > 0) {
                    jz1Var.O(d, dArr2);
                    yalVar.k.Q(d, yalVar.q);
                    lbl.e(f2, f3, fArr, yalVar.o, yalVar.q, yalVar.p);
                }
            } else {
                lbl.e(f2, f3, fArr, yalVar.o, dArr, yalVar.p);
            }
        } else {
            lbl lblVar = yalVar.g;
            float f5 = lblVar.f;
            lbl lblVar2 = yalVar.f;
            float f6 = f5 - lblVar2.f;
            float f7 = lblVar.g - lblVar2.g;
            float f8 = lblVar.h - lblVar2.h;
            float f9 = (lblVar.i - lblVar2.i) + f7;
            fArr[0] = ((f8 + f6) * f2) + ((1.0f - f2) * f6);
            fArr[1] = (f9 * f3) + ((1.0f - f3) * f7);
        }
        view.getY();
    }

    public void setDebugMode(int i) {
        this.K = i;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.O1 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.A = z;
    }

    public void setInterpolatedProgress(float f) throws Throwable {
        if (this.r != null) {
            setState(kbl.MOVING);
            Interpolator interpolatorD = this.r.d();
            if (interpolatorD != null) {
                setProgress(interpolatorD.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setProgress(float f) {
        if (f < 0.0f || f > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            ibl iblVar = this.L1;
            if (iblVar == null) {
                iblVar = new ibl(this);
                this.L1 = iblVar;
            }
            iblVar.a = f;
            return;
        }
        if (f <= 0.0f) {
            if (this.F == 1.0f && this.w == this.x) {
                setState(kbl.MOVING);
            }
            this.w = this.v;
            if (this.F == 0.0f) {
                setState(kbl.FINISHED);
            }
        } else if (f >= 1.0f) {
            if (this.F == 0.0f && this.w == this.v) {
                setState(kbl.MOVING);
            }
            this.w = this.x;
            if (this.F == 1.0f) {
                setState(kbl.FINISHED);
            }
        } else {
            this.w = -1;
            setState(kbl.MOVING);
        }
        if (this.r == null) {
            return;
        }
        this.I = true;
        this.H = f;
        this.E = f;
        this.G = -1L;
        this.C = -1L;
        this.s = null;
        this.J = true;
        invalidate();
    }

    public void setScene(rbl rblVar) {
        m7z m7zVar;
        this.r = rblVar;
        boolean zK = k();
        rblVar.p = zK;
        qbl qblVar = rblVar.c;
        if (qblVar != null && (m7zVar = qblVar.l) != null) {
            m7zVar.c(zK);
        }
        w();
    }

    public void setStartState(int i) {
        if (isAttachedToWindow()) {
            this.w = i;
            return;
        }
        ibl iblVar = this.L1;
        if (iblVar == null) {
            iblVar = new ibl(this);
            this.L1 = iblVar;
        }
        iblVar.c = i;
        iblVar.d = i;
    }

    public void setState(kbl kblVar) throws Throwable {
        w0v w0vVar;
        w0v w0vVar2;
        kbl kblVar2 = kbl.FINISHED;
        if (kblVar == kblVar2 && this.w == -1) {
            return;
        }
        kbl kblVar3 = this.P1;
        this.P1 = kblVar;
        int iOrdinal = kblVar3.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (kblVar != kblVar2 || (w0vVar = this.M1) == null) {
                return;
            }
            w0vVar.run();
            this.M1 = null;
            return;
        }
        if (iOrdinal == 2 && kblVar == kblVar2 && (w0vVar2 = this.M1) != null) {
            w0vVar2.run();
            this.M1 = null;
        }
    }

    public void setTransition(int i) {
        qbl qblVar;
        float f;
        rbl rblVar = this.r;
        if (rblVar != null) {
            Iterator it = rblVar.d.iterator();
            do {
                if (!it.hasNext()) {
                    qblVar = null;
                    break;
                }
                qblVar = (qbl) it.next();
            } while (qblVar.a != i);
            this.v = qblVar.d;
            this.x = qblVar.c;
            if (!isAttachedToWindow()) {
                ibl iblVar = this.L1;
                if (iblVar == null) {
                    iblVar = new ibl(this);
                    this.L1 = iblVar;
                }
                iblVar.c = this.v;
                iblVar.d = this.x;
                return;
            }
            int i2 = this.w;
            if (i2 == this.v) {
                f = 0.0f;
            } else {
                f = i2 == this.x ? 1.0f : Float.NaN;
            }
            rbl rblVar2 = this.r;
            rblVar2.c = qblVar;
            m7z m7zVar = qblVar.l;
            if (m7zVar != null) {
                m7zVar.c(rblVar2.p);
            }
            this.Q1.e(this.r.b(this.v), this.r.b(this.x));
            w();
            if (this.F != f) {
                if (f == 0.0f) {
                    q(true);
                    this.r.b(this.v).b(this);
                } else if (f == 1.0f) {
                    q(false);
                    this.r.b(this.x).b(this);
                }
            }
            this.F = Float.isNaN(f) ? 0.0f : f;
            if (!Float.isNaN(f)) {
                setProgress(f);
            } else {
                Log.v("MotionLayout", cvt.x().concat(" transitionToStart "));
                p(0.0f);
            }
        }
    }

    public void setTransitionDuration(int i) {
        rbl rblVar = this.r;
        if (rblVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        qbl qblVar = rblVar.c;
        if (qblVar != null) {
            qblVar.h = Math.max(i, 8);
        } else {
            rblVar.j = i;
        }
    }

    public void setTransitionState(Bundle bundle) {
        ibl iblVar = this.L1;
        if (iblVar == null) {
            iblVar = new ibl(this);
            this.L1 = iblVar;
        }
        iblVar.getClass();
        iblVar.a = bundle.getFloat("motion.progress");
        iblVar.b = bundle.getFloat("motion.velocity");
        iblVar.c = bundle.getInt("motion.StartState");
        iblVar.d = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.L1.a();
        }
    }

    public final boolean t(float f, float f2, View view, MotionEvent motionEvent) {
        boolean z;
        boolean zOnTouchEvent;
        if (!(view instanceof ViewGroup)) {
            z = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (t((childAt.getLeft() + f) - view.getScrollX(), (childAt.getTop() + f2) - view.getScrollY(), childAt, motionEvent)) {
                z = true;
                break;
            }
            childCount--;
        }
        if (!z) {
            float right = (view.getRight() + f) - view.getLeft();
            float bottom = (view.getBottom() + f2) - view.getTop();
            RectF rectF = this.S1;
            rectF.set(f, f2, right, bottom);
            if (motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                float f3 = -f;
                float f4 = -f2;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f3, f4);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f3, -f4);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f3, f4);
                    Matrix matrix2 = this.U1;
                    if (matrix2 == null) {
                        matrix2 = new Matrix();
                        this.U1 = matrix2;
                    }
                    matrix.invert(matrix2);
                    motionEventObtain.transform(this.U1);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z;
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return cvt.y(this.v, context) + "->" + cvt.y(this.x, context) + " (pos:" + this.F + " Dpos/Dt:" + this.u;
    }

    public final void u(AttributeSet attributeSet) {
        rbl rblVar;
        V1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, dwr.m);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 2) {
                    this.r = new rbl(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.w = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.H = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.J = true;
                } else if (index == 0) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == 5) {
                    if (this.K == 0) {
                        this.K = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.r == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.r = null;
            }
        }
        if (this.K != 0) {
            rbl rblVar2 = this.r;
            if (rblVar2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int iG = rblVar2.g();
                rbl rblVar3 = this.r;
                l86 l86VarB = rblVar3.b(rblVar3.g());
                String strY = cvt.y(iG, getContext());
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    int id = childAt.getId();
                    if (id == -1) {
                        StringBuilder sbU = u.u("CHECK: ", strY, " ALL VIEWS SHOULD HAVE ID's ");
                        sbU.append(childAt.getClass().getName());
                        sbU.append(" does not!");
                        Log.w("MotionLayout", sbU.toString());
                    }
                    if (l86VarB.j(id) == null) {
                        StringBuilder sbU2 = u.u("CHECK: ", strY, " NO CONSTRAINTS for ");
                        sbU2.append(cvt.z(childAt));
                        Log.w("MotionLayout", sbU2.toString());
                    }
                }
                Integer[] numArr = (Integer[]) l86VarB.g.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i3 = 0; i3 < length; i3++) {
                    iArr[i3] = numArr[i3].intValue();
                }
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = iArr[i4];
                    String strY2 = cvt.y(i5, getContext());
                    if (findViewById(iArr[i4]) == null) {
                        Log.w("MotionLayout", "CHECK: " + strY + " NO View matches id " + strY2);
                    }
                    if (l86VarB.i(i5).e.d == -1) {
                        Log.w("MotionLayout", u.k("CHECK: ", strY, "(", strY2, ") no LAYOUT_HEIGHT"));
                    }
                    if (l86VarB.i(i5).e.c == -1) {
                        Log.w("MotionLayout", u.k("CHECK: ", strY, "(", strY2, ") no LAYOUT_HEIGHT"));
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                for (qbl qblVar : this.r.d) {
                    if (qblVar == this.r.c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    if (qblVar.d == qblVar.c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i6 = qblVar.d;
                    int i7 = qblVar.c;
                    String strY3 = cvt.y(i6, getContext());
                    String strY4 = cvt.y(i7, getContext());
                    if (sparseIntArray.get(i6) == i7) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strY3 + "->" + strY4);
                    }
                    if (sparseIntArray2.get(i7) == i6) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strY3 + "->" + strY4);
                    }
                    sparseIntArray.put(i6, i7);
                    sparseIntArray2.put(i7, i6);
                    if (this.r.b(i6) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + strY3);
                    }
                    if (this.r.b(i7) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + strY3);
                    }
                }
            }
        }
        if (this.w != -1 || (rblVar = this.r) == null) {
            return;
        }
        this.w = rblVar.g();
        this.v = this.r.g();
        qbl qblVar2 = this.r.c;
        this.x = qblVar2 != null ? qblVar2.c : -1;
    }

    public final void v() {
        qbl qblVar;
        m7z m7zVar;
        View viewFindViewById;
        rbl rblVar = this.r;
        if (rblVar == null) {
            return;
        }
        if (rblVar.a(this.w, this)) {
            requestLayout();
            return;
        }
        int i = this.w;
        if (i != -1) {
            rbl rblVar2 = this.r;
            ArrayList<qbl> arrayList = rblVar2.f;
            ArrayList<qbl> arrayList2 = rblVar2.d;
            for (qbl qblVar2 : arrayList2) {
                if (qblVar2.m.size() > 0) {
                    Iterator it = qblVar2.m.iterator();
                    while (it.hasNext()) {
                        ((pbl) it.next()).c(this);
                    }
                }
            }
            for (qbl qblVar3 : arrayList) {
                if (qblVar3.m.size() > 0) {
                    Iterator it2 = qblVar3.m.iterator();
                    while (it2.hasNext()) {
                        ((pbl) it2.next()).c(this);
                    }
                }
            }
            for (qbl qblVar4 : arrayList2) {
                if (qblVar4.m.size() > 0) {
                    Iterator it3 = qblVar4.m.iterator();
                    while (it3.hasNext()) {
                        ((pbl) it3.next()).b(this, i, qblVar4);
                    }
                }
            }
            for (qbl qblVar5 : arrayList) {
                if (qblVar5.m.size() > 0) {
                    Iterator it4 = qblVar5.m.iterator();
                    while (it4.hasNext()) {
                        ((pbl) it4.next()).b(this, i, qblVar5);
                    }
                }
            }
        }
        if (!this.r.n() || (qblVar = this.r.c) == null || (m7zVar = qblVar.l) == null) {
            return;
        }
        MotionLayout motionLayout = m7zVar.r;
        int i2 = m7zVar.d;
        if (i2 != -1) {
            viewFindViewById = motionLayout.findViewById(i2);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + cvt.y(m7zVar.d, motionLayout.getContext()));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new k73((byte) 1));
            nestedScrollView.setOnScrollChangeListener(new onu((byte) 5));
        }
    }

    public final void w() {
        this.Q1.f();
        invalidate();
    }

    public final void x(int i) throws Throwable {
        setState(kbl.SETUP);
        this.w = i;
        this.v = -1;
        this.x = -1;
        a86 a86Var = this.l;
        if (a86Var == null) {
            rbl rblVar = this.r;
            if (rblVar != null) {
                rblVar.b(i).b(this);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) a86Var.c;
        SparseArray sparseArray = (SparseArray) a86Var.d;
        int i2 = a86Var.a;
        if (i2 != i) {
            a86Var.a = i;
            y76 y76Var = (y76) sparseArray.get(i);
            int iB = y76Var.b(-1.0f, -1.0f);
            ArrayList arrayList = y76Var.b;
            l86 l86Var = iB == -1 ? y76Var.d : ((z76) arrayList.get(iB)).f;
            if (iB != -1) {
                int i3 = ((z76) arrayList.get(iB)).e;
            }
            if (l86Var != null) {
                a86Var.b = iB;
                l86Var.b(constraintLayout);
                return;
            } else {
                Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i + ", dim =-1.0, -1.0");
                return;
            }
        }
        y76 y76Var2 = i == -1 ? (y76) sparseArray.valueAt(0) : (y76) sparseArray.get(i2);
        int i4 = a86Var.b;
        if (i4 == -1 || !((z76) y76Var2.b.get(i4)).a(-1.0f, -1.0f)) {
            int iB2 = y76Var2.b(-1.0f, -1.0f);
            ArrayList arrayList2 = y76Var2.b;
            if (a86Var.b == iB2) {
                return;
            }
            l86 l86Var2 = iB2 == -1 ? null : ((z76) arrayList2.get(iB2)).f;
            if (iB2 != -1) {
                int i5 = ((z76) arrayList2.get(iB2)).e;
            }
            if (l86Var2 == null) {
                return;
            }
            a86Var.b = iB2;
            l86Var2.b(constraintLayout);
        }
    }

    public final void y(int i, int i2) {
        if (!isAttachedToWindow()) {
            ibl iblVar = this.L1;
            if (iblVar == null) {
                iblVar = new ibl(this);
                this.L1 = iblVar;
            }
            iblVar.c = i;
            iblVar.d = i2;
            return;
        }
        rbl rblVar = this.r;
        if (rblVar != null) {
            this.v = i;
            this.x = i2;
            rblVar.m(i, i2);
            this.Q1.e(this.r.b(i), this.r.b(i2));
            w();
            this.F = 0.0f;
            p(0.0f);
        }
    }

    public final Rect z(w86 w86Var) {
        int iU = w86Var.u();
        Rect rect = this.N1;
        rect.top = iU;
        rect.left = w86Var.t();
        rect.right = w86Var.s() + rect.left;
        rect.bottom = w86Var.m() + rect.top;
        return rect;
    }

    public void setOnHide(float f) {
    }

    public void setOnShow(float f) {
    }

    public void setTransitionListener(jbl jblVar) {
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.t = null;
        this.u = 0.0f;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = true;
        this.B = new HashMap();
        this.C = 0L;
        this.D = 1.0f;
        this.E = 0.0f;
        this.F = 0.0f;
        this.H = 0.0f;
        this.J = false;
        this.K = 0;
        this.M = false;
        this.N = new z9x();
        this.O = new fbl(this);
        this.S = false;
        this.i1 = false;
        this.y1 = 0;
        this.z1 = -1L;
        this.A1 = 0.0f;
        this.B1 = false;
        this.J1 = new dhh((byte) 0);
        this.K1 = false;
        this.M1 = null;
        new HashMap();
        this.N1 = new Rect();
        this.O1 = false;
        this.P1 = kbl.UNDEFINED;
        this.Q1 = new hbl(this);
        this.R1 = false;
        this.S1 = new RectF();
        this.T1 = null;
        this.U1 = null;
        new ArrayList();
        u(attributeSet);
    }

    public void setTransition(qbl qblVar) throws Throwable {
        m7z m7zVar;
        rbl rblVar = this.r;
        rblVar.c = qblVar;
        if (qblVar != null && (m7zVar = qblVar.l) != null) {
            m7zVar.c(rblVar.p);
        }
        setState(kbl.SETUP);
        int i = this.w;
        qbl qblVar2 = this.r.c;
        if (i == (qblVar2 == null ? -1 : qblVar2.c)) {
            this.F = 1.0f;
            this.E = 1.0f;
            this.H = 1.0f;
        } else {
            this.F = 0.0f;
            this.E = 0.0f;
            this.H = 0.0f;
        }
        this.G = (qblVar.r & 1) != 0 ? -1L : getNanoTime();
        int iG = this.r.g();
        rbl rblVar2 = this.r;
        qbl qblVar3 = rblVar2.c;
        int i2 = qblVar3 != null ? qblVar3.c : -1;
        if (iG == this.v && i2 == this.x) {
            return;
        }
        this.v = iG;
        this.x = i2;
        rblVar2.m(iG, i2);
        l86 l86VarB = this.r.b(this.v);
        l86 l86VarB2 = this.r.b(this.x);
        hbl hblVar = this.Q1;
        hblVar.e(l86VarB, l86VarB2);
        int i3 = this.v;
        int i4 = this.x;
        hblVar.e = i3;
        hblVar.f = i4;
        hblVar.f();
        w();
    }

    @Override // defpackage.zvm
    public final void h(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
