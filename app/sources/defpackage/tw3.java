package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tw3 {
    public Object a;
    public ww3 b;
    public k8t c;
    public boolean d;

    public final boolean a(Object obj) {
        this.d = true;
        ww3 ww3Var = this.b;
        boolean z = ww3Var != null && ww3Var.c.i(obj);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final boolean b(Throwable th) {
        this.d = true;
        ww3 ww3Var = this.b;
        boolean z = ww3Var != null && ww3Var.c.j(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        k8t k8tVar;
        ww3 ww3Var = this.b;
        if (ww3Var != null && !ww3Var.c.isDone()) {
            ww3Var.a(new q2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 3));
        }
        if (this.d || (k8tVar = this.c) == null) {
            return;
        }
        k8tVar.i(null);
    }
}
