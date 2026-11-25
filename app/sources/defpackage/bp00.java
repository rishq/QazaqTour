package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bp00 implements w5x {
    public final ip00 b;
    public Function1 c;
    public Function1 d;
    public final /* synthetic */ cp00 e;

    public bp00(cp00 cp00Var, ip00 ip00Var, Function1 function1, Function1 function2) {
        this.e = cp00Var;
        this.b = ip00Var;
        this.c = function1;
        this.d = function2;
    }

    public final void c(gp00 gp00Var) {
        Object objInvoke = this.d.invoke(gp00Var.a());
        boolean zI = this.e.c.i();
        ip00 ip00Var = this.b;
        if (zI) {
            ip00Var.h(this.d.invoke(gp00Var.b()), objInvoke, (u2d) this.c.invoke(gp00Var));
        } else {
            ip00Var.i(objInvoke, (u2d) this.c.invoke(gp00Var));
        }
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        c(this.e.c.f());
        return ((nqw) this.b.k).getValue();
    }
}
