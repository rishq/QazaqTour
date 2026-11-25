package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.h;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class wci {
    public int a = -1;
    public RecyclerView b;
    public e c;
    public boolean d;
    public boolean e;
    public View f;
    public final dks g;
    public boolean h;
    public final LinearInterpolator i;
    public final DecelerateInterpolator j;
    public PointF k;
    public final DisplayMetrics l;
    public boolean m;
    public float n;
    public int o;
    public int p;

    public wci(Context context) {
        dks dksVar = new dks();
        dksVar.d = -1;
        dksVar.f = false;
        dksVar.g = 0;
        dksVar.a = 0;
        dksVar.b = 0;
        dksVar.c = Level.ALL_INT;
        dksVar.e = null;
        this.g = dksVar;
        this.i = new LinearInterpolator();
        this.j = new DecelerateInterpolator();
        this.m = false;
        this.o = 0;
        this.p = 0;
        this.l = context.getResources().getDisplayMetrics();
    }

    public int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            k530.l("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public float b(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int c(int i) {
        float fAbs = Math.abs(i);
        if (!this.m) {
            this.n = b(this.l);
            this.m = true;
        }
        return (int) Math.ceil(fAbs * this.n);
    }

    public final PointF d(int i) {
        Object obj = this.c;
        if (obj instanceof eks) {
            return ((eks) obj).a(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + eks.class.getCanonicalName());
        return null;
    }

    public int e() {
        PointF pointF = this.k;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    public final int f() {
        return this.a;
    }

    public int g() {
        PointF pointF = this.k;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    public final boolean h() {
        return this.d;
    }

    public final boolean i() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    public final void j(int i, int i2) {
        PointF pointFD;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            o();
        }
        if (this.d && this.f == null && this.c != null && (pointFD = d(this.a)) != null) {
            float f = pointFD.x;
            if (f != 0.0f || pointFD.y != 0.0f) {
                recyclerView.l0((int) Math.signum(f), (int) Math.signum(pointFD.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        dks dksVar = this.g;
        if (view != null) {
            this.b.getClass();
            h hVarN = RecyclerView.N(view);
            if ((hVarN != null ? hVarN.getLayoutPosition() : -1) == this.a) {
                View view2 = this.f;
                fks fksVar = recyclerView.F1;
                l(view2, dksVar);
                dksVar.a(recyclerView);
                o();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            fks fksVar2 = recyclerView.F1;
            if (this.b.o.G() == 0) {
                o();
            } else {
                int i3 = this.o;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.o = i4;
                int i5 = this.p;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.p = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF pointFD2 = d(this.a);
                    if (pointFD2 != null) {
                        float f2 = pointFD2.x;
                        if (f2 == 0.0f && pointFD2.y == 0.0f) {
                            dksVar.d = this.a;
                            o();
                        } else {
                            float f3 = pointFD2.y;
                            float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                            float f4 = pointFD2.x / fSqrt;
                            pointFD2.x = f4;
                            float f5 = pointFD2.y / fSqrt;
                            pointFD2.y = f5;
                            this.k = pointFD2;
                            this.o = (int) (f4 * 10000.0f);
                            this.p = (int) (f5 * 10000.0f);
                            int iC = c(10000);
                            int i7 = (int) (this.o * 1.2f);
                            int i8 = (int) (this.p * 1.2f);
                            dksVar.a = i7;
                            dksVar.b = i8;
                            dksVar.c = (int) (iC * 1.2f);
                            dksVar.e = this.i;
                            dksVar.f = true;
                        }
                    } else {
                        dksVar.d = this.a;
                        o();
                    }
                }
            }
            boolean z = dksVar.d >= 0;
            dksVar.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.C1.b();
            }
        }
    }

    public final void k(View view) {
        this.b.getClass();
        h hVarN = RecyclerView.N(view);
        if ((hVarN != null ? hVarN.getLayoutPosition() : -1) == this.a) {
            this.f = view;
            if (RecyclerView.Z1) {
                Log.d("RecyclerView", "smooth scroll target view has been attached");
            }
        }
    }

    public void l(View view, dks dksVar) {
        wci wciVar;
        int iA;
        int iE = e();
        e eVar = this.c;
        int iA2 = 0;
        if (eVar == null || !eVar.o()) {
            wciVar = this;
            iA = 0;
        } else {
            vjs vjsVar = (vjs) view.getLayoutParams();
            int iK = e.K(view) - ((ViewGroup.MarginLayoutParams) vjsVar).leftMargin;
            int iL = e.L(view) + ((ViewGroup.MarginLayoutParams) vjsVar).rightMargin;
            int paddingLeft = eVar.getPaddingLeft();
            int paddingRight = eVar.o - eVar.getPaddingRight();
            wciVar = this;
            iA = wciVar.a(iK, iL, paddingLeft, paddingRight, iE);
        }
        int iG = wciVar.g();
        e eVar2 = wciVar.c;
        if (eVar2 != null && eVar2.p()) {
            vjs vjsVar2 = (vjs) view.getLayoutParams();
            iA2 = wciVar.a(e.M(view) - ((ViewGroup.MarginLayoutParams) vjsVar2).topMargin, ((ViewGroup.MarginLayoutParams) vjsVar2).bottomMargin + e.J(view), eVar2.getPaddingTop(), eVar2.p - eVar2.getPaddingBottom(), iG);
        }
        int iCeil = (int) Math.ceil(((double) wciVar.c((int) Math.sqrt((iA2 * iA2) + (iA * iA)))) / 0.3356d);
        if (iCeil > 0) {
            dksVar.a = -iA;
            dksVar.b = -iA2;
            dksVar.c = iCeil;
            dksVar.e = wciVar.j;
            dksVar.f = true;
        }
    }

    public final void m(int i) {
        this.a = i;
    }

    public final void n(RecyclerView recyclerView, e eVar) {
        iks iksVar = recyclerView.C1;
        iksVar.h.removeCallbacks(iksVar);
        iksVar.d.abortAnimation();
        if (this.h) {
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.b = recyclerView;
        this.c = eVar;
        int i = this.a;
        if (i == -1) {
            k530.l("Invalid target position");
            return;
        }
        recyclerView.F1.a = i;
        this.e = true;
        this.d = true;
        this.f = recyclerView.o.B(i);
        this.b.C1.b();
        this.h = true;
    }

    public final void o() {
        if (this.e) {
            this.e = false;
            this.p = 0;
            this.o = 0;
            this.k = null;
            this.b.F1.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            e eVar = this.c;
            if (eVar.f == this) {
                eVar.f = null;
            }
            this.c = null;
            this.b = null;
        }
    }
}
