package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w93 implements cj9, op1 {
    public final mzn b;
    public final x93 c;
    public boolean d;
    public boolean e;
    public t040 f;
    public boolean g;
    public volatile boolean h;
    public long i;

    public w93(mzn mznVar, x93 x93Var) {
        this.b = mznVar;
        this.c = x93Var;
    }

    public final void a(long j, Object obj) {
        if (this.h) {
            return;
        }
        if (!this.g) {
            synchronized (this) {
                try {
                    if (this.h) {
                        return;
                    }
                    if (this.i == j) {
                        return;
                    }
                    if (this.e) {
                        t040 t040Var = this.f;
                        if (t040Var == null) {
                            t040Var = new t040((byte) 2);
                            this.f = t040Var;
                        }
                        t040Var.i(obj);
                        return;
                    }
                    this.d = true;
                    this.g = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.c.L(this);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.h;
    }

    @Override // defpackage.nyq
    public final boolean test(Object obj) {
        return this.h || o9n.accept(obj, this.b);
    }
}
