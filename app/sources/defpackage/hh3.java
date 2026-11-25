package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hh3 extends fhz {
    public final /* synthetic */ BottomSheetBehavior a;

    public hh3(BottomSheetBehavior bottomSheetBehavior) {
        this.a = bottomSheetBehavior;
    }

    @Override // defpackage.fhz
    public final int c(View view, int i) {
        BottomSheetBehavior bottomSheetBehavior = this.a;
        return o41.j(i, bottomSheetBehavior.B(), bottomSheetBehavior.G ? bottomSheetBehavior.Q : bottomSheetBehavior.E);
    }

    @Override // defpackage.fhz
    public final int h(View view) {
        BottomSheetBehavior bottomSheetBehavior = this.a;
        return bottomSheetBehavior.G ? bottomSheetBehavior.Q : bottomSheetBehavior.E;
    }

    @Override // defpackage.fhz
    public final void l(int i) {
        if (i == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.a;
            if (bottomSheetBehavior.I) {
                bottomSheetBehavior.G(1);
            }
        }
    }

    @Override // defpackage.fhz
    public final void m(View view, int i, int i2) {
        this.a.x(i2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    @Override // defpackage.fhz
    public final void n(View view, float f, float f2) {
        int i = 6;
        BottomSheetBehavior bottomSheetBehavior = this.a;
        if (f2 < 0.0f) {
            if (bottomSheetBehavior.b) {
                i = 3;
            } else {
                int top = view.getTop();
                System.currentTimeMillis();
                if (top <= bottomSheetBehavior.C) {
                    i = 3;
                }
            }
        } else if (bottomSheetBehavior.G && bottomSheetBehavior.H(view, f2)) {
            if (Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) {
                if (view.getTop() > (bottomSheetBehavior.B() + bottomSheetBehavior.Q) / 2) {
                    i = 5;
                } else if (bottomSheetBehavior.b || Math.abs(view.getTop() - bottomSheetBehavior.B()) < Math.abs(view.getTop() - bottomSheetBehavior.C)) {
                    i = 3;
                }
            } else {
                i = 5;
            }
        } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
            int top2 = view.getTop();
            if (!bottomSheetBehavior.b) {
                int i2 = bottomSheetBehavior.C;
                if (top2 < i2) {
                    if (top2 < Math.abs(top2 - bottomSheetBehavior.E)) {
                        i = 3;
                    }
                } else if (Math.abs(top2 - i2) >= Math.abs(top2 - bottomSheetBehavior.E)) {
                    i = 4;
                }
            } else if (Math.abs(top2 - bottomSheetBehavior.B) < Math.abs(top2 - bottomSheetBehavior.E)) {
                i = 3;
            } else {
                i = 4;
            }
        } else if (bottomSheetBehavior.b) {
            i = 4;
        } else {
            int top3 = view.getTop();
            if (Math.abs(top3 - bottomSheetBehavior.C) >= Math.abs(top3 - bottomSheetBehavior.E)) {
                i = 4;
            }
        }
        bottomSheetBehavior.I(view, i, true);
    }

    @Override // defpackage.fhz
    public final boolean q(View view, int i) {
        BottomSheetBehavior bottomSheetBehavior = this.a;
        int i2 = bottomSheetBehavior.J;
        if (i2 == 1 || bottomSheetBehavior.X) {
            return false;
        }
        if (i2 == 3 && bottomSheetBehavior.V == i) {
            WeakReference weakReference = bottomSheetBehavior.S;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.R;
        return weakReference2 != null && weakReference2.get() == view;
    }
}
