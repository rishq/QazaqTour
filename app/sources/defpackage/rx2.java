package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rx2 {
    public final xul a;
    public final h4o b;

    public rx2(xul xulVar, h4o h4oVar) {
        this.a = xulVar;
        this.b = h4oVar;
        if ((xulVar == null ? h4oVar : xulVar) != null) {
            return;
        }
        k530.l("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }

    public final void a(o7 o7Var) {
        xul xulVar = this.a;
        if (xulVar != null) {
            xul.a(xulVar, (px2) o7Var.b);
            return;
        }
        h4o h4oVar = this.b;
        if (h4oVar == null) {
            k530.f("Unreachable");
            return;
        }
        qx2 qx2Var = (qx2) o7Var.a;
        qx2Var.getClass();
        b4o b4oVar = new b4o(qx2Var, new d4o(qx2Var));
        qx2Var.a.add(b4oVar);
        xul.a(h4oVar.b(), b4oVar);
    }

    public final void b(o7 o7Var) throws Exception {
        if (this.a != null) {
            ((px2) o7Var.b).f();
        } else if (this.b != null) {
            ((qx2) o7Var.a).e();
        } else {
            k530.f("Unreachable");
        }
    }
}
