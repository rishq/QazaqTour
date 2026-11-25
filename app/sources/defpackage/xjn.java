package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xjn implements mzn, cj9 {
    public final mzn b;
    public final Iterator c;
    public final api d;
    public cj9 e;
    public boolean f;

    public xjn(mzn mznVar, Iterator it, api apiVar) {
        this.b = mznVar;
        this.c = it;
        this.d = apiVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.b.a();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.e, cj9Var)) {
            this.e = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.e.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        mzn mznVar = this.b;
        Iterator it = this.c;
        if (this.f) {
            return;
        }
        try {
            Object next = it.next();
            cn1.d0(next, "The iterator returned a null value");
            try {
                mznVar.g(this.d.apply(obj, next));
                try {
                    if (it.hasNext()) {
                        return;
                    }
                    this.f = true;
                    this.e.dispose();
                    mznVar.a();
                } catch (Throwable th) {
                    hvo.K(th);
                    this.f = true;
                    this.e.dispose();
                    mznVar.onError(th);
                }
            } catch (Throwable th2) {
                hvo.K(th2);
                this.f = true;
                this.e.dispose();
                mznVar.onError(th2);
            }
        } catch (Throwable th3) {
            hvo.K(th3);
            this.f = true;
            this.e.dispose();
            mznVar.onError(th3);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.e.isDisposed();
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
