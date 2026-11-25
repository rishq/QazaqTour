package defpackage;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xs9 extends fhz {
    public final byte a;
    public gk20 b;
    public final vd c = new vd(this, 4);
    public final /* synthetic */ DrawerLayout d;

    /* JADX WARN: Multi-variable type inference failed */
    public xs9(DrawerLayout drawerLayout, int i) {
        this.d = drawerLayout;
        this.a = i;
    }

    @Override // defpackage.fhz
    public final int b(View view, int i) {
        DrawerLayout drawerLayout = this.d;
        if (drawerLayout.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    @Override // defpackage.fhz
    public final int g(View view) {
        if (DrawerLayout.j(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // defpackage.fhz
    public final void i(int i, int i2) {
        int i3 = i & 1;
        DrawerLayout drawerLayout = this.d;
        View viewD = i3 == 1 ? drawerLayout.d(3) : drawerLayout.d(5);
        if (viewD == null || drawerLayout.f(viewD) != 0) {
            return;
        }
        this.b.b(viewD, i2);
    }

    @Override // defpackage.fhz
    public final void j() {
        this.d.postDelayed(this.c, 160L);
    }

    @Override // defpackage.fhz
    public final void k(View view, int i) {
        ((ws9) view.getLayoutParams()).c = false;
        int i2 = this.a == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.d;
        View viewD = drawerLayout.d(i2);
        if (viewD != null) {
            drawerLayout.b(viewD);
        }
    }

    @Override // defpackage.fhz
    public final void l(int i) {
        int i2;
        int size;
        int size2;
        View rootView;
        int size3;
        View view = this.b.t;
        DrawerLayout drawerLayout = this.d;
        byte b = drawerLayout.g.a;
        byte b2 = drawerLayout.h.a;
        if (b == 1 || b2 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (b != 2 && b2 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((ws9) view.getLayoutParams()).b;
            if (f == 0.0f) {
                ws9 ws9Var = (ws9) view.getLayoutParams();
                if ((ws9Var.d & 1) == 1) {
                    ws9Var.d = 0;
                    ArrayList arrayList = drawerLayout.s;
                    if (arrayList != null && (size3 = arrayList.size() - 1) >= 0) {
                        drawerLayout.s.get(size3).getClass();
                        rbc.f();
                        return;
                    } else {
                        drawerLayout.o(view, false);
                        drawerLayout.n(view);
                        if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                            rootView.sendAccessibilityEvent(32);
                        }
                    }
                }
            } else if (f == 1.0f) {
                ws9 ws9Var2 = (ws9) view.getLayoutParams();
                if ((ws9Var2.d & 1) == 0) {
                    ws9Var2.d = 1;
                    ArrayList arrayList2 = drawerLayout.s;
                    if (arrayList2 != null && (size2 = arrayList2.size() - 1) >= 0) {
                        drawerLayout.s.get(size2).getClass();
                        rbc.f();
                        return;
                    } else {
                        drawerLayout.o(view, true);
                        drawerLayout.n(view);
                        if (drawerLayout.hasWindowFocus()) {
                            drawerLayout.sendAccessibilityEvent(32);
                        }
                    }
                }
            }
        }
        if (i2 != drawerLayout.k) {
            drawerLayout.k = i2;
            ArrayList arrayList3 = drawerLayout.s;
            if (arrayList3 == null || (size = arrayList3.size() - 1) < 0) {
                return;
            }
            drawerLayout.s.get(size).getClass();
            rbc.f();
        }
    }

    @Override // defpackage.fhz
    public final void m(View view, int i, int i2) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.d;
        float width2 = (drawerLayout.a(view, 3) ? i + width : drawerLayout.getWidth() - i) / width;
        drawerLayout.m(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // defpackage.fhz
    public final void n(View view, float f, float f2) {
        int i;
        int[] iArr = DrawerLayout.C;
        float f3 = ((ws9) view.getLayoutParams()).b;
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.d;
        if (drawerLayout.a(view, 3)) {
            i = (f > 0.0f || (f == 0.0f && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        this.b.q(i, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // defpackage.fhz
    public final boolean q(View view, int i) {
        if (!DrawerLayout.j(view)) {
            return false;
        }
        byte b = this.a;
        DrawerLayout drawerLayout = this.d;
        return drawerLayout.a(view, b) && drawerLayout.f(view) == 0;
    }
}
