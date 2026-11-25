package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sgn implements mzn, cj9 {
    public final mzn b;
    public final byte c;
    public final Callable d;
    public Collection e;
    public int f;
    public cj9 g;

    /* JADX WARN: Multi-variable type inference failed */
    public sgn(mzn mznVar, int i, Callable callable) {
        this.b = mznVar;
        this.c = i;
        this.d = callable;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        Collection collection = this.e;
        if (collection != null) {
            this.e = null;
            boolean zIsEmpty = collection.isEmpty();
            mzn mznVar = this.b;
            if (!zIsEmpty) {
                mznVar.g(collection);
            }
            mznVar.a();
        }
    }

    public final boolean b() {
        try {
            Object objCall = this.d.call();
            cn1.d0(objCall, "Empty buffer supplied");
            this.e = (Collection) objCall;
            return true;
        } catch (Throwable th) {
            hvo.K(th);
            this.e = null;
            cj9 cj9Var = this.g;
            mzn mznVar = this.b;
            if (cj9Var == null) {
                v9a.error(th, mznVar);
                return false;
            }
            cj9Var.dispose();
            mznVar.onError(th);
            return false;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.g, cj9Var)) {
            this.g = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.g.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        Collection collection = this.e;
        if (collection != null) {
            collection.add(obj);
            int i = this.f + 1;
            this.f = i;
            if (i >= this.c) {
                this.b.g(collection);
                this.f = 0;
                b();
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.g.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.e = null;
        this.b.onError(th);
    }
}
