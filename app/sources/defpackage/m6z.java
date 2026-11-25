package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.ui.util.behavior.TopSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m6z extends fhz {
    public final /* synthetic */ TopSheetBehavior a;

    public m6z(TopSheetBehavior topSheetBehavior) {
        this.a = topSheetBehavior;
    }

    @Override // defpackage.fhz
    public final int b(View view, int i) {
        return view.getLeft();
    }

    @Override // defpackage.fhz
    public final int c(View view, int i) {
        TopSheetBehavior topSheetBehavior = this.a;
        int i2 = topSheetBehavior.d ? -view.getHeight() : topSheetBehavior.c;
        if (i < i2) {
            return i2;
        }
        if (i > 0) {
            return 0;
        }
        return i;
    }

    @Override // defpackage.fhz
    public final int h(View view) {
        TopSheetBehavior topSheetBehavior = this.a;
        return topSheetBehavior.d ? view.getHeight() : 0 - topSheetBehavior.c;
    }

    @Override // defpackage.fhz
    public final void l(int i) {
        if (i == 1) {
            this.a.w(1);
        }
    }

    @Override // defpackage.fhz
    public final void m(View view, int i, int i2) {
    }

    @Override // defpackage.fhz
    public final void n(View view, float f, float f2) {
        int i;
        int i2 = 3;
        int i3 = 0;
        TopSheetBehavior topSheetBehavior = this.a;
        if (f2 <= 0.0f) {
            if (topSheetBehavior.d && topSheetBehavior.x(view, f2)) {
                i3 = -((View) topSheetBehavior.j.get()).getHeight();
                i2 = 5;
            } else if (f2 == 0.0f) {
                int top = view.getTop();
                if (Math.abs(top - topSheetBehavior.c) <= Math.abs(top)) {
                    i3 = topSheetBehavior.c;
                    i2 = 4;
                }
            } else {
                i3 = topSheetBehavior.c;
                i = 4;
            }
            i = i2;
        } else {
            i = i2;
        }
        if (!topSheetBehavior.f.q(view.getLeft(), i3)) {
            topSheetBehavior.w(i);
            return;
        }
        topSheetBehavior.w(2);
        hm1 hm1Var = new hm1((Object) topSheetBehavior, (Object) view, i, (byte) 8, false);
        WeakHashMap weakHashMap = tj20.a;
        view.postOnAnimation(hm1Var);
    }

    @Override // defpackage.fhz
    public final boolean q(View view, int i) {
        View view2;
        TopSheetBehavior topSheetBehavior = this.a;
        int i2 = topSheetBehavior.e;
        if (i2 == 1 || topSheetBehavior.o) {
            return false;
        }
        if (i2 == 3 && topSheetBehavior.m == i && (view2 = (View) topSheetBehavior.k.get()) != null) {
            WeakHashMap weakHashMap = tj20.a;
            if (view2.canScrollVertically(-1)) {
                return false;
            }
        }
        WeakReference weakReference = topSheetBehavior.j;
        return weakReference != null && weakReference.get() == view;
    }
}
