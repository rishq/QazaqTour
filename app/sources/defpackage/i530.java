package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i530 {
    public static final i530 b;
    public final f530 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = d530.x;
        } else if (i >= 30) {
            b = b530.w;
        } else {
            b = f530.b;
        }
    }

    public i530(i530 i530Var) {
        if (i530Var == null) {
            this.a = new f530(this);
            return;
        }
        f530 f530Var = i530Var.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (f530Var instanceof e530)) {
            this.a = new e530(this, (e530) f530Var);
        } else if (i >= 34 && (f530Var instanceof d530)) {
            this.a = new d530(this, (d530) f530Var);
        } else if (i >= 31 && (f530Var instanceof c530)) {
            this.a = new c530(this, (c530) f530Var);
        } else if (i >= 30 && (f530Var instanceof b530)) {
            this.a = new b530(this, (b530) f530Var);
        } else if (i >= 29 && (f530Var instanceof a530)) {
            this.a = new a530(this, (a530) f530Var);
        } else if (f530Var instanceof z430) {
            this.a = new z430(this, (z430) f530Var);
        } else if (f530Var instanceof y430) {
            this.a = new y430(this, (y430) f530Var);
        } else if (f530Var instanceof x430) {
            this.a = new x430(this, (x430) f530Var);
        } else {
            this.a = new f530(this);
        }
        f530Var.e(this);
    }

    public static zng e(zng zngVar, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, zngVar.a - i);
        int iMax2 = Math.max(0, zngVar.b - i2);
        int iMax3 = Math.max(0, zngVar.c - i3);
        int iMax4 = Math.max(0, zngVar.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? zngVar : zng.c(iMax, iMax2, iMax3, iMax4);
    }

    public static i530 h(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        i530 i530Var = new i530(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = tj20.a;
            i530 i530VarA = mj20.a(view);
            f530 f530Var = i530Var.a;
            f530Var.y(i530VarA);
            View rootView = view.getRootView();
            f530Var.d(rootView);
            f530Var.p(rootView);
            f530Var.q();
            f530Var.A(view.getWindowSystemUiVisibility());
        }
        return i530Var;
    }

    public final int a() {
        return this.a.n().d;
    }

    public final int b() {
        return this.a.n().a;
    }

    public final int c() {
        return this.a.n().c;
    }

    public final int d() {
        return this.a.n().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i530) {
            return Objects.equals(this.a, ((i530) obj).a);
        }
        return false;
    }

    public final i530 f(int i, int i2, int i3, int i4) {
        w430 q430Var;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            q430Var = new v430(this);
        } else if (i5 >= 35) {
            q430Var = new u430(this);
        } else if (i5 >= 34) {
            q430Var = new t430(this);
        } else if (i5 >= 31) {
            q430Var = new s430(this);
        } else if (i5 >= 30) {
            q430Var = new r430(this);
        } else {
            q430Var = i5 >= 29 ? new q430(this) : new p430(this);
        }
        q430Var.h(zng.c(i, i2, i3, i4));
        return q430Var.b();
    }

    public final WindowInsets g() {
        f530 f530Var = this.a;
        if (f530Var instanceof x430) {
            return ((x430) f530Var).c;
        }
        return null;
    }

    public final int hashCode() {
        f530 f530Var = this.a;
        if (f530Var == null) {
            return 0;
        }
        return f530Var.hashCode();
    }

    public i530(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new e530(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new d530(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new c530(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new b530(this, windowInsets);
        } else if (i >= 29) {
            this.a = new a530(this, windowInsets);
        } else {
            this.a = new z430(this, windowInsets);
        }
    }
}
