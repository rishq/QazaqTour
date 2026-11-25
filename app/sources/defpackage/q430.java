package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class q430 extends w430 {
    public final WindowInsets.Builder e;

    public q430(i530 i530Var) {
        super(i530Var);
        WindowInsets windowInsetsG = i530Var.g();
        this.e = windowInsetsG != null ? lpk.f(windowInsetsG) : fe3.b();
    }

    @Override // defpackage.w430
    public i530 b() {
        a();
        i530 i530VarH = i530.h(this.e.build(), null);
        zng[] zngVarArr = this.b;
        f530 f530Var = i530VarH.a;
        f530Var.w(zngVarArr);
        f530Var.v(null);
        f530Var.B(this.c);
        f530Var.C(this.d);
        return i530VarH;
    }

    @Override // defpackage.w430
    public void e(zng zngVar) {
        this.e.setMandatorySystemGestureInsets(zngVar.e());
    }

    @Override // defpackage.w430
    public void f(zng zngVar) {
        this.e.setStableInsets(zngVar.e());
    }

    @Override // defpackage.w430
    public void g(zng zngVar) {
        this.e.setSystemGestureInsets(zngVar.e());
    }

    @Override // defpackage.w430
    public void h(zng zngVar) {
        this.e.setSystemWindowInsets(zngVar.e());
    }

    @Override // defpackage.w430
    public void i(zng zngVar) {
        this.e.setTappableElementInsets(zngVar.e());
    }

    public q430() {
        this.e = fe3.b();
    }
}
