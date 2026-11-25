package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class y430 extends x430 {
    public zng s;

    public y430(i530 i530Var, y430 y430Var) {
        super(i530Var, y430Var);
        this.s = null;
        this.s = y430Var.s;
    }

    @Override // defpackage.f530
    public i530 b() {
        return i530.h(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.f530
    public i530 c() {
        return i530.h(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.f530
    public final zng l() {
        zng zngVar = this.s;
        if (zngVar != null) {
            return zngVar;
        }
        WindowInsets windowInsets = this.c;
        zng zngVarC = zng.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.s = zngVarC;
        return zngVarC;
    }

    @Override // defpackage.f530
    public boolean s() {
        return this.c.isConsumed();
    }

    @Override // defpackage.f530
    public void z(zng zngVar) {
        this.s = zngVar;
    }

    public y430(i530 i530Var, WindowInsets windowInsets) {
        super(i530Var, windowInsets);
        this.s = null;
    }
}
