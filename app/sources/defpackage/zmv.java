package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zmv implements mzn, cj9 {
    public final mzn b;
    public cj9 c;
    public boolean d;
    public t040 e;
    public volatile boolean f;

    public zmv(mzn mznVar) {
        this.b = mznVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                if (!this.d) {
                    this.f = true;
                    this.d = true;
                    this.b.a();
                } else {
                    t040 t040Var = this.e;
                    if (t040Var == null) {
                        t040Var = new t040((byte) 2);
                        this.e = t040Var;
                    }
                    t040Var.i(o9n.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.c, cj9Var)) {
            this.c = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.c.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        t040 t040Var;
        if (this.f) {
            return;
        }
        if (obj == null) {
            this.c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                if (this.d) {
                    t040 t040Var2 = this.e;
                    if (t040Var2 == null) {
                        t040Var2 = new t040((byte) 2);
                        this.e = t040Var2;
                    }
                    t040Var2.i(o9n.next(obj));
                    return;
                }
                this.d = true;
                this.b.g(obj);
                do {
                    synchronized (this) {
                        try {
                            t040Var = this.e;
                            if (t040Var == null) {
                                this.d = false;
                                return;
                            }
                            this.e = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (!t040Var.c(this.b));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.f) {
            eo1.E(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f) {
                    if (this.d) {
                        this.f = true;
                        t040 t040Var = this.e;
                        if (t040Var == null) {
                            t040Var = new t040((byte) 2);
                            this.e = t040Var;
                        }
                        t040Var.s(o9n.error(th));
                        return;
                    }
                    this.f = true;
                    this.d = true;
                    z = false;
                }
                if (z) {
                    eo1.E(th);
                } else {
                    this.b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
