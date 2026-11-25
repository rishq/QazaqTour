package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class hey {
    public final w470 a = new w470();

    public hey(h74 h74Var) {
        h74Var.a(new vc50(this));
    }

    public final void a(Exception exc) {
        this.a.c(exc);
    }

    public final void b(Object obj) {
        this.a.a(obj);
    }

    public final boolean c(Exception exc) {
        w470 w470Var = this.a;
        w470Var.getClass();
        cn1.y(exc, "Exception must not be null");
        synchronized (w470Var.a) {
            try {
                if (w470Var.c) {
                    return false;
                }
                w470Var.c = true;
                w470Var.f = exc;
                w470Var.b.j(w470Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        this.a.b(obj);
    }

    public hey() {
    }
}
