package defpackage;

import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import ch.qos.logback.classic.Level;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iks implements Runnable {
    public int b;
    public int c;
    public OverScroller d;
    public Interpolator e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ RecyclerView h;

    public iks(RecyclerView recyclerView) {
        this.h = recyclerView;
        kjs kjsVar = RecyclerView.g2;
        this.e = kjsVar;
        this.f = false;
        this.g = false;
        this.d = new OverScroller(recyclerView.getContext(), kjsVar);
    }

    public final void a(int i, int i2) {
        RecyclerView recyclerView = this.h;
        recyclerView.setScrollState(2);
        this.c = 0;
        this.b = 0;
        Interpolator interpolator = this.e;
        kjs kjsVar = RecyclerView.g2;
        if (interpolator != kjsVar) {
            this.e = kjsVar;
            this.d = new OverScroller(recyclerView.getContext(), kjsVar);
        }
        this.d.fling(0, 0, i, i2, Level.ALL_INT, Integer.MAX_VALUE, Level.ALL_INT, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.f) {
            this.g = true;
            return;
        }
        RecyclerView recyclerView = this.h;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = tj20.a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i, int i2, int i3, BaseInterpolator baseInterpolator) {
        RecyclerView recyclerView = this.h;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        Interpolator interpolator = baseInterpolator;
        if (baseInterpolator == null) {
            interpolator = RecyclerView.g2;
        }
        if (this.e != interpolator) {
            this.e = interpolator;
            this.d = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.c = 0;
        this.b = 0;
        recyclerView.setScrollState(2);
        this.d.startScroll(0, 0, i, i2, i4);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        RecyclerView recyclerView = this.h;
        int[] iArr = recyclerView.R1;
        if (recyclerView.o == null) {
            recyclerView.removeCallbacks(this);
            this.d.abortAnimation();
            return;
        }
        this.g = false;
        this.f = true;
        recyclerView.p();
        OverScroller overScroller = this.d;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.b;
            int i7 = currY - this.c;
            this.b = currX;
            this.c = currY;
            int iO = RecyclerView.o(i6, recyclerView.J, recyclerView.L, recyclerView.getWidth());
            int iO2 = RecyclerView.o(i7, recyclerView.K, recyclerView.M, recyclerView.getHeight());
            int[] iArr2 = recyclerView.R1;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.v(iArr2, iO, iO2, null, 1)) {
                iO -= iArr[0];
                iO2 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.n(iO, iO2);
            }
            if (recyclerView.n != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.l0(iO, iO2, iArr);
                i2 = iArr[0];
                int i8 = iArr[1];
                int i9 = iO - i2;
                int i10 = iO2 - i8;
                wci wciVar = recyclerView.o.f;
                if (wciVar != null && !wciVar.h() && wciVar.i()) {
                    int iB = recyclerView.F1.b();
                    if (iB == 0) {
                        wciVar.o();
                    } else if (wciVar.f() >= iB) {
                        wciVar.m(iB - 1);
                        wciVar.j(i2, i8);
                    } else {
                        wciVar.j(i2, i8);
                    }
                }
                i3 = i9;
                i4 = i8;
                i = i10;
            } else {
                i = iO2;
                i2 = 0;
                i3 = iO;
                i4 = 0;
            }
            if (!recyclerView.q.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.R1;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.w(i2, i4, i3, i, null, 1, iArr3);
            int i11 = i3 - iArr[0];
            int i12 = i - iArr[1];
            if (i2 != 0 || i4 != 0) {
                recyclerView.x(i2, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i11 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i12 != 0));
            wci wciVar2 = recyclerView.o.f;
            if ((wciVar2 == null || !wciVar2.h()) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i11 < 0) {
                        i5 = -currVelocity;
                    } else {
                        i5 = i11 > 0 ? currVelocity : 0;
                    }
                    if (i12 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i12 <= 0) {
                        currVelocity = 0;
                    }
                    if (i5 < 0) {
                        recyclerView.z();
                        if (recyclerView.J.isFinished()) {
                            recyclerView.J.onAbsorb(-i5);
                        }
                    } else if (i5 > 0) {
                        recyclerView.A();
                        if (recyclerView.L.isFinished()) {
                            recyclerView.L.onAbsorb(i5);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.B();
                        if (recyclerView.K.isFinished()) {
                            recyclerView.K.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.y();
                        if (recyclerView.M.isFinished()) {
                            recyclerView.M.onAbsorb(currVelocity);
                        }
                    }
                    if (i5 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = tj20.a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.e2) {
                    sce sceVar = recyclerView.E1;
                    int[] iArr4 = (int[]) sceVar.e;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    sceVar.d = 0;
                }
            } else {
                b();
                a aVar = recyclerView.D1;
                if (aVar != null) {
                    aVar.a(recyclerView, i2, i4);
                }
            }
        }
        wci wciVar3 = recyclerView.o.f;
        if (wciVar3 != null && wciVar3.h()) {
            wciVar3.j(0, 0);
        }
        this.f = false;
        if (!this.g) {
            recyclerView.setScrollState(0);
            recyclerView.s0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = tj20.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
