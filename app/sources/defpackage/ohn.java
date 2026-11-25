package defpackage;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ohn implements mzn, cj9 {
    public final mzn b;
    public final r96 c;
    public final r96 d;
    public final wb e;
    public cj9 f;
    public boolean g;

    public ohn(mzn mznVar, r96 r96Var, r96 r96Var2, wb wbVar) {
        this.b = mznVar;
        this.c = r96Var;
        this.d = r96Var2;
        this.e = wbVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.g) {
            return;
        }
        try {
            this.e.run();
            this.g = true;
            this.b.a();
        } catch (Throwable th) {
            hvo.K(th);
            onError(th);
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.f, cj9Var)) {
            this.f = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.f.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.g) {
            return;
        }
        try {
            this.c.accept(obj);
            this.b.g(obj);
        } catch (Throwable th) {
            hvo.K(th);
            this.f.dispose();
            onError(th);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.f.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.g) {
            eo1.E(th);
            return;
        }
        this.g = true;
        try {
            this.d.accept(th);
        } catch (Throwable th2) {
            hvo.K(th2);
            th = new CompositeException(th, th2);
        }
        this.b.onError(th);
    }
}
