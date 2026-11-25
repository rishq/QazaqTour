package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rr60 extends oz50 {
    @Override // defpackage.oz50
    public final void b(tr60 tr60Var, Thread thread) {
        tr60Var.a = thread;
    }

    @Override // defpackage.oz50
    public final void d(tr60 tr60Var, tr60 tr60Var2) {
        tr60Var.b = tr60Var2;
    }

    @Override // defpackage.oz50
    public final boolean f(xr60 xr60Var, tr60 tr60Var, tr60 tr60Var2) {
        synchronized (xr60Var) {
            try {
                if (xr60Var.d != tr60Var) {
                    return false;
                }
                xr60Var.d = tr60Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oz50
    public final tr60 g(xr60 xr60Var) {
        tr60 tr60Var;
        tr60 tr60Var2 = tr60.c;
        synchronized (xr60Var) {
            try {
                tr60Var = xr60Var.d;
                if (tr60Var != tr60Var2) {
                    xr60Var.d = tr60Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tr60Var;
    }

    @Override // defpackage.oz50
    public final gp60 h(xr60 xr60Var) {
        gp60 gp60Var;
        gp60 gp60Var2 = gp60.b;
        synchronized (xr60Var) {
            try {
                gp60Var = xr60Var.c;
                if (gp60Var != gp60Var2) {
                    xr60Var.c = gp60Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gp60Var;
    }

    @Override // defpackage.oz50
    public final boolean k(xr60 xr60Var, Object obj, Object obj2) {
        synchronized (xr60Var) {
            try {
                if (xr60Var.b != obj) {
                    return false;
                }
                xr60Var.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
