package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iw40 extends gw40 {
    @Override // defpackage.gw40
    public final yv40 b(z450 z450Var) {
        yv40 yv40Var;
        yv40 yv40Var2 = yv40.d;
        synchronized (z450Var) {
            try {
                yv40Var = z450Var.c;
                if (yv40Var != yv40Var2) {
                    z450Var.c = yv40Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return yv40Var;
    }

    @Override // defpackage.gw40
    public final kw40 d(z450 z450Var) {
        kw40 kw40Var;
        kw40 kw40Var2 = kw40.c;
        synchronized (z450Var) {
            try {
                kw40Var = z450Var.d;
                if (kw40Var != kw40Var2) {
                    z450Var.d = kw40Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kw40Var;
    }

    @Override // defpackage.gw40
    public final void f(kw40 kw40Var, kw40 kw40Var2) {
        kw40Var.b = kw40Var2;
    }

    @Override // defpackage.gw40
    public final void h(kw40 kw40Var, Thread thread) {
        kw40Var.a = thread;
    }

    @Override // defpackage.gw40
    public final boolean i(z450 z450Var, yv40 yv40Var, yv40 yv40Var2) {
        synchronized (z450Var) {
            try {
                if (z450Var.c != yv40Var) {
                    return false;
                }
                z450Var.c = yv40Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gw40
    public final boolean j(nw40 nw40Var, Object obj, Object obj2) {
        synchronized (nw40Var) {
            try {
                if (nw40Var.b != obj) {
                    return false;
                }
                nw40Var.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gw40
    public final boolean k(nw40 nw40Var, kw40 kw40Var, kw40 kw40Var2) {
        synchronized (nw40Var) {
            try {
                if (nw40Var.d != kw40Var) {
                    return false;
                }
                nw40Var.d = kw40Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
