package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cfw extends b83 implements hfw {
    public final mzn b;
    public final au6 c;
    public cj9 d;
    public volatile Iterator e;
    public volatile boolean f;
    public boolean g;

    public cfw(mzn mznVar, au6 au6Var) {
        this.b = mznVar;
        this.c = au6Var;
    }

    @Override // defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.d, cj9Var)) {
            this.d = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.e = null;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.f = true;
        this.d.dispose();
        this.d = jj9.DISPOSED;
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.f;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.e == null;
    }

    @Override // defpackage.hfw
    public final void onError(Throwable th) {
        this.d = jj9.DISPOSED;
        this.b.onError(th);
    }

    @Override // defpackage.hfw
    public final void onSuccess(Object obj) {
        mzn mznVar = this.b;
        try {
            Iterator it = ((Iterable) this.c.apply(obj)).iterator();
            if (!it.hasNext()) {
                mznVar.a();
                return;
            }
            if (this.g) {
                this.e = it;
                mznVar.g(null);
                mznVar.a();
                return;
            }
            while (!this.f) {
                try {
                    mznVar.g(it.next());
                    if (this.f) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            mznVar.a();
                            return;
                        }
                    } catch (Throwable th) {
                        hvo.K(th);
                        mznVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    mznVar.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            hvo.K(th3);
            this.b.onError(th3);
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        Iterator it = this.e;
        if (it == null) {
            return null;
        }
        Object next = it.next();
        cn1.d0(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.e = null;
        }
        return next;
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        this.g = true;
        return 2;
    }
}
