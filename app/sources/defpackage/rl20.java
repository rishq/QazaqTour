package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class rl20 extends dm6 {
    public sl20 a;
    public int b = 0;

    public rl20() {
    }

    @Override // defpackage.dm6
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        w(coordinatorLayout, view, i);
        sl20 sl20Var = this.a;
        if (sl20Var == null) {
            sl20Var = new sl20(view);
            this.a = sl20Var;
        }
        View view2 = sl20Var.a;
        sl20Var.b = view2.getTop();
        sl20Var.c = view2.getLeft();
        this.a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        this.a.b(i2);
        this.b = 0;
        return true;
    }

    public final int v() {
        sl20 sl20Var = this.a;
        if (sl20Var != null) {
            return sl20Var.d;
        }
        return 0;
    }

    public void w(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.r(view, i);
    }

    public rl20(int i) {
    }
}
