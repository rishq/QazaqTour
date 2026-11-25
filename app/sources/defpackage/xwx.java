package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xwx extends fhz {
    public int a;
    public int b = -1;
    public final /* synthetic */ SwipeDismissBehavior c;

    public xwx(SwipeDismissBehavior swipeDismissBehavior) {
        this.c = swipeDismissBehavior;
    }

    @Override // defpackage.fhz
    public final int b(View view, int i) {
        int width;
        int width2;
        WeakHashMap weakHashMap = tj20.a;
        boolean z = view.getLayoutDirection() == 1;
        byte b = this.c.d;
        if (b == 0) {
            width = this.a;
            if (z) {
                width -= view.getWidth();
                width2 = this.a;
            } else {
                width2 = view.getWidth() + width;
            }
        } else {
            int i2 = this.a;
            if (b != 1) {
                width = i2 - view.getWidth();
                width2 = this.a + view.getWidth();
            } else if (z) {
                width2 = view.getWidth() + i2;
                width = i2;
            } else {
                width = i2 - view.getWidth();
                width2 = this.a;
            }
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // defpackage.fhz
    public final int c(View view, int i) {
        return view.getTop();
    }

    @Override // defpackage.fhz
    public final int g(View view) {
        return view.getWidth();
    }

    @Override // defpackage.fhz
    public final void k(View view, int i) {
        this.b = i;
        this.a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // defpackage.fhz
    public final void l(int i) {
        owm owmVar = this.c.b;
        if (owmVar != null) {
            i73 i73Var = ((m73) owmVar.c).p;
            if (i == 0) {
                zdk.m().F(i73Var);
            } else if (i == 1 || i == 2) {
                zdk.m().D(i73Var);
            }
        }
    }

    @Override // defpackage.fhz
    public final void m(View view, int i, int i2) {
        float f = this.a;
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        float f2 = (width * swipeDismissBehavior.e) + f;
        float width2 = (view.getWidth() * swipeDismissBehavior.f) + this.a;
        float f3 = i;
        if (f3 <= f2) {
            view.setAlpha(1.0f);
        } else if (f3 >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((f3 - f2) / (width2 - f2))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    @Override // defpackage.fhz
    public final void n(View view, float f, float f2) {
        int left;
        int i;
        int i2;
        owm owmVar;
        this.b = -1;
        int width = view.getWidth();
        boolean z = false;
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        if (f != 0.0f) {
            WeakHashMap weakHashMap = tj20.a;
            boolean z2 = view.getLayoutDirection() == 1;
            byte b = swipeDismissBehavior.d;
            if (b != 2 && (b != 0 ? b != 1 || (!z2 ? f < 0.0f : f > 0.0f) : !z2 ? f > 0.0f : f < 0.0f)) {
                i2 = this.a;
            } else {
                left = view.getLeft();
                i = this.a;
                if (left < i) {
                    i2 = i - width;
                } else {
                    i2 = i + width;
                }
                z = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.a) >= Math.round(view.getWidth() * 0.5f)) {
                left = view.getLeft();
                i = this.a;
                if (left < i) {
                    i2 = i - width;
                } else {
                    i2 = i + width;
                }
                z = true;
            } else {
                i2 = this.a;
            }
        }
        if (swipeDismissBehavior.a.q(i2, view.getTop())) {
            zy3 zy3Var = new zy3(swipeDismissBehavior, view, z);
            WeakHashMap weakHashMap2 = tj20.a;
            view.postOnAnimation(zy3Var);
        } else {
            if (!z || (owmVar = swipeDismissBehavior.b) == null) {
                return;
            }
            owmVar.i0(view);
        }
    }

    @Override // defpackage.fhz
    public final boolean q(View view, int i) {
        int i2 = this.b;
        return (i2 == -1 || i2 == i) && this.c.v(view);
    }
}
