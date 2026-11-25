package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hsy implements a7t, o6t {
    public final a7t a;
    public final Object b;
    public volatile tfw c;
    public volatile o6t d;
    public z6t e;
    public z6t f;
    public boolean g;

    public hsy(Object obj, a7t a7tVar) {
        z6t z6tVar = z6t.CLEARED;
        this.e = z6tVar;
        this.f = z6tVar;
        this.b = obj;
        this.a = a7tVar;
    }

    @Override // defpackage.a7t, defpackage.o6t
    public final boolean a() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.d.a() || this.c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean b() {
        boolean z;
        synchronized (this.b) {
            z = this.e == z6t.SUCCESS;
        }
        return z;
    }

    @Override // defpackage.a7t
    public final boolean c(o6t o6tVar) {
        boolean z;
        synchronized (this.b) {
            try {
                a7t a7tVar = this.a;
                z = (a7tVar == null || a7tVar.c(this)) && o6tVar.equals(this.c) && this.e != z6t.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.o6t
    public final void clear() {
        synchronized (this.b) {
            this.g = false;
            z6t z6tVar = z6t.CLEARED;
            this.e = z6tVar;
            this.f = z6tVar;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // defpackage.o6t
    public final boolean d() {
        boolean z;
        synchronized (this.b) {
            z = this.e == z6t.CLEARED;
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean e(o6t o6tVar) {
        if (!(o6tVar instanceof hsy)) {
            return false;
        }
        hsy hsyVar = (hsy) o6tVar;
        if (this.c == null) {
            if (hsyVar.c != null) {
                return false;
            }
        } else if (!this.c.e(hsyVar.c)) {
            return false;
        }
        if (this.d == null) {
            return hsyVar.d == null;
        }
        return this.d.e(hsyVar.d);
    }

    @Override // defpackage.a7t
    public final void f(o6t o6tVar) {
        synchronized (this.b) {
            try {
                if (!o6tVar.equals(this.c)) {
                    this.f = z6t.FAILED;
                    return;
                }
                this.e = z6t.FAILED;
                a7t a7tVar = this.a;
                if (a7tVar != null) {
                    a7tVar.f(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.a7t
    public final void g(o6t o6tVar) {
        synchronized (this.b) {
            try {
                if (o6tVar.equals(this.d)) {
                    this.f = z6t.SUCCESS;
                    return;
                }
                this.e = z6t.SUCCESS;
                a7t a7tVar = this.a;
                if (a7tVar != null) {
                    a7tVar.g(this);
                }
                if (!this.f.b) {
                    this.d.clear();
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
        synchronized (this.b) {
            try {
                a7t a7tVar = this.a;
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
        synchronized (this.b) {
            try {
                a7t a7tVar = this.a;
                z = (a7tVar == null || a7tVar.h(this)) && o6tVar.equals(this.c) && !a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.a7t
    public final boolean i(o6t o6tVar) {
        boolean z;
        synchronized (this.b) {
            try {
                a7t a7tVar = this.a;
                z = (a7tVar == null || a7tVar.i(this)) && (o6tVar.equals(this.c) || this.e != z6t.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.e == z6t.RUNNING;
        }
        return z;
    }

    @Override // defpackage.o6t
    public final void j() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != z6t.SUCCESS) {
                        z6t z6tVar = this.f;
                        z6t z6tVar2 = z6t.RUNNING;
                        if (z6tVar != z6tVar2) {
                            this.f = z6tVar2;
                            this.d.j();
                        }
                    }
                    if (this.g) {
                        z6t z6tVar3 = this.e;
                        z6t z6tVar4 = z6t.RUNNING;
                        if (z6tVar3 != z6tVar4) {
                            this.e = z6tVar4;
                            this.c.j();
                        }
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.o6t
    public final void pause() {
        synchronized (this.b) {
            try {
                if (!this.f.b) {
                    this.f = z6t.PAUSED;
                    this.d.pause();
                }
                if (!this.e.b) {
                    this.e = z6t.PAUSED;
                    this.c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
