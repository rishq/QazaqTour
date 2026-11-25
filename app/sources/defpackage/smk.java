package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class smk extends AtomicReference implements wmk, cj9 {
    public final hnk b;

    public smk(hnk hnkVar) {
        this.b = hnkVar;
    }

    public final void a() {
        cj9 cj9Var;
        Object obj = get();
        jj9 jj9Var = jj9.DISPOSED;
        if (obj == jj9Var || (cj9Var = (cj9) getAndSet(jj9Var)) == jj9Var) {
            return;
        }
        try {
            this.b.a();
        } finally {
            if (cj9Var != null) {
                cj9Var.dispose();
            }
        }
    }

    public final void b(Object obj) {
        cj9 cj9Var;
        Object obj2 = get();
        jj9 jj9Var = jj9.DISPOSED;
        if (obj2 == jj9Var || (cj9Var = (cj9) getAndSet(jj9Var)) == jj9Var) {
            return;
        }
        hnk hnkVar = this.b;
        try {
            if (obj == null) {
                hnkVar.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                hnkVar.onSuccess(obj);
            }
            if (cj9Var != null) {
                cj9Var.dispose();
            }
        } catch (Throwable th) {
            if (cj9Var != null) {
                cj9Var.dispose();
            }
            throw th;
        }
    }

    public final boolean c(Throwable th) {
        cj9 cj9Var;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        Object obj = get();
        jj9 jj9Var = jj9.DISPOSED;
        if (obj == jj9Var || (cj9Var = (cj9) getAndSet(jj9Var)) == jj9Var) {
            return false;
        }
        try {
            this.b.onError(th);
        } finally {
            if (cj9Var != null) {
                cj9Var.dispose();
            }
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return jj9.isDisposed((cj9) get());
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return u.j(smk.class.getSimpleName(), "{", super.toString(), "}");
    }
}
