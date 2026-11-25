package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s460 extends a050 {
    @Override // defpackage.a050
    public final q460 a(x460 x460Var) {
        q460 q460Var;
        q460 q460Var2 = q460.d;
        synchronized (x460Var) {
            try {
                q460Var = x460Var.c;
                if (q460Var != q460Var2) {
                    x460Var.c = q460Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return q460Var;
    }

    @Override // defpackage.a050
    public final w460 c(x460 x460Var) {
        w460 w460Var;
        w460 w460Var2 = w460.c;
        synchronized (x460Var) {
            try {
                w460Var = x460Var.d;
                if (w460Var != w460Var2) {
                    x460Var.d = w460Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return w460Var;
    }

    @Override // defpackage.a050
    public final void e(w460 w460Var, w460 w460Var2) {
        w460Var.b = w460Var2;
    }

    @Override // defpackage.a050
    public final void f(w460 w460Var, Thread thread) {
        w460Var.a = thread;
    }

    @Override // defpackage.a050
    public final boolean g(x460 x460Var, q460 q460Var, q460 q460Var2) {
        synchronized (x460Var) {
            try {
                if (x460Var.c != q460Var) {
                    return false;
                }
                x460Var.c = q460Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.a050
    public final boolean h(x460 x460Var, Object obj, Object obj2) {
        synchronized (x460Var) {
            try {
                if (x460Var.b != obj) {
                    return false;
                }
                x460Var.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.a050
    public final boolean i(x460 x460Var, w460 w460Var, w460 w460Var2) {
        synchronized (x460Var) {
            try {
                if (x460Var.d != w460Var) {
                    return false;
                }
                x460Var.d = w460Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
