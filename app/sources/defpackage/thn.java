package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class thn implements mzn, cj9 {
    public final hfw b;
    public final Object c;
    public cj9 d;
    public long e;
    public boolean f;

    public thn(hfw hfwVar, Object obj) {
        this.b = hfwVar;
        this.c = obj;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        Object obj = this.c;
        hfw hfwVar = this.b;
        if (obj != null) {
            hfwVar.onSuccess(obj);
        } else {
            hfwVar.onError(new NoSuchElementException());
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.d, cj9Var)) {
            this.d = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.d.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.f) {
            return;
        }
        long j = this.e;
        if (j != 0) {
            this.e = j + 1;
            return;
        }
        this.f = true;
        this.d.dispose();
        this.b.onSuccess(obj);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.f) {
            eo1.E(th);
        } else {
            this.f = true;
            this.b.onError(th);
        }
    }
}
