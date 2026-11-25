package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ihn extends AtomicReference implements vhn, cj9 {
    public final mzn b;

    public ihn(mzn mznVar) {
        this.b = mznVar;
    }

    public final void a() {
        if (isDisposed()) {
            return;
        }
        try {
            this.b.a();
        } finally {
            jj9.dispose(this);
        }
    }

    public final void b(Throwable th) {
        if (d(th)) {
            return;
        }
        eo1.E(th);
    }

    public final void c(Object obj) {
        if (obj == null) {
            b(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else {
            if (isDisposed()) {
                return;
            }
            this.b.g(obj);
        }
    }

    public final boolean d(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if (isDisposed()) {
            return false;
        }
        try {
            this.b.onError(th);
            return true;
        } finally {
            jj9.dispose(this);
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
        return u.j(ihn.class.getSimpleName(), "{", super.toString(), "}");
    }
}
