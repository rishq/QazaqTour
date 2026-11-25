package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aua implements a7t, o6t {
    public final Object a;
    public final a7t b;
    public volatile o6t c;
    public volatile o6t d;
    public z6t e;
    public z6t f;

    public aua(Object obj, a7t a7tVar) {
        z6t z6tVar = z6t.CLEARED;
        this.e = z6tVar;
        this.f = z6tVar;
        this.a = obj;
        this.b = a7tVar;
    }

    @Override // defpackage.a7t, defpackage.o6t
    public final boolean a() {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.c.a() || this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean b() {
        boolean z;
        synchronized (this.a) {
            try {
                z6t z6tVar = this.e;
                z6t z6tVar2 = z6t.SUCCESS;
                z = z6tVar == z6tVar2 || this.f == z6tVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.a7t
    public final boolean c(o6t o6tVar) {
        boolean z;
        synchronized (this.a) {
            a7t a7tVar = this.b;
            z = (a7tVar == null || a7tVar.c(this)) && o6tVar.equals(this.c);
        }
        return z;
    }

    @Override // defpackage.o6t
    public final void clear() {
        synchronized (this.a) {
            try {
                z6t z6tVar = z6t.CLEARED;
                this.e = z6tVar;
                this.c.clear();
                if (this.f != z6tVar) {
                    this.f = z6tVar;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.o6t
    public final boolean d() {
        boolean z;
        synchronized (this.a) {
            try {
                z6t z6tVar = this.e;
                z6t z6tVar2 = z6t.CLEARED;
                z = z6tVar == z6tVar2 && this.f == z6tVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean e(o6t o6tVar) {
        if (o6tVar instanceof aua) {
            aua auaVar = (aua) o6tVar;
            if (this.c.e(auaVar.c) && this.d.e(auaVar.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.a7t
    public final void f(o6t o6tVar) {
        synchronized (this.a) {
            try {
                if (o6tVar.equals(this.d)) {
                    this.f = z6t.FAILED;
                    a7t a7tVar = this.b;
                    if (a7tVar != null) {
                        a7tVar.f(this);
                    }
                    return;
                }
                this.e = z6t.FAILED;
                z6t z6tVar = this.f;
                z6t z6tVar2 = z6t.RUNNING;
                if (z6tVar != z6tVar2) {
                    this.f = z6tVar2;
                    this.d.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.a7t
    public final void g(o6t o6tVar) {
        synchronized (this.a) {
            try {
                if (o6tVar.equals(this.c)) {
                    this.e = z6t.SUCCESS;
                } else if (o6tVar.equals(this.d)) {
                    this.f = z6t.SUCCESS;
                }
                a7t a7tVar = this.b;
                if (a7tVar != null) {
                    a7tVar.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [a7t] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.a7t
    public final a7t getRoot() {
        ?? root;
        synchronized (this.a) {
            try {
                a7t a7tVar = this.b;
                this = this;
                if (a7tVar != null) {
                    root = a7tVar.getRoot();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // defpackage.a7t
    public final boolean h(o6t o6tVar) {
        boolean z;
        boolean zEquals;
        z6t z6tVar;
        synchronized (this.a) {
            a7t a7tVar = this.b;
            z = false;
            if (a7tVar == null || a7tVar.h(this)) {
                z6t z6tVar2 = this.e;
                z6t z6tVar3 = z6t.FAILED;
                if (z6tVar2 != z6tVar3) {
                    zEquals = o6tVar.equals(this.c);
                } else {
                    zEquals = o6tVar.equals(this.d) && ((z6tVar = this.f) == z6t.SUCCESS || z6tVar == z6tVar3);
                }
                if (zEquals) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // defpackage.a7t
    public final boolean i(o6t o6tVar) {
        boolean z;
        synchronized (this.a) {
            a7t a7tVar = this.b;
            z = a7tVar == null || a7tVar.i(this);
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                z6t z6tVar = this.e;
                z6t z6tVar2 = z6t.RUNNING;
                z = z6tVar == z6tVar2 || this.f == z6tVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.o6t
    public final void j() {
        synchronized (this.a) {
            try {
                z6t z6tVar = this.e;
                z6t z6tVar2 = z6t.RUNNING;
                if (z6tVar != z6tVar2) {
                    this.e = z6tVar2;
                    this.c.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.o6t
    public final void pause() {
        synchronized (this.a) {
            try {
                z6t z6tVar = this.e;
                z6t z6tVar2 = z6t.RUNNING;
                if (z6tVar == z6tVar2) {
                    this.e = z6t.PAUSED;
                    this.c.pause();
                }
                if (this.f == z6tVar2) {
                    this.f = z6t.PAUSED;
                    this.d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
