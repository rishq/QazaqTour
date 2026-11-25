package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class anv implements vid, bix {
    public final xhx b;
    public bix c;
    public boolean d;
    public t040 e;
    public volatile boolean f;

    public anv(xhx xhxVar) {
        this.b = xhxVar;
    }

    @Override // defpackage.xhx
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

    @Override // defpackage.bix
    public final void cancel() {
        this.c.cancel();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.c, bixVar)) {
            this.c = bixVar;
            this.b.e(this);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        t040 t040Var;
        if (this.f) {
            return;
        }
        if (obj == null) {
            this.c.cancel();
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
                } while (!t040Var.h(this.b));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.xhx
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

    @Override // defpackage.bix
    public final void request(long j) {
        this.c.request(j);
    }
}
