package defpackage;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ee5 extends AtomicReference implements cj9, mzn {
    public static final Object d = new Object();
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ ee5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        cj9 cj9Var;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Object obj2 = get();
                jj9 jj9Var = jj9.DISPOSED;
                if (obj2 == jj9Var || (cj9Var = (cj9) getAndSet(jj9Var)) == jj9Var) {
                    return;
                }
                try {
                    ((oe5) obj).a();
                    if (cj9Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (cj9Var != null) {
                        cj9Var.dispose();
                    }
                }
            default:
                ((LinkedBlockingQueue) obj).offer(o9n.complete());
                return;
        }
    }

    public boolean b(Throwable th) {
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
            ((oe5) this.c).onError(th);
        } finally {
            if (cj9Var != null) {
                cj9Var.dispose();
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.setOnce(this, cj9Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                jj9.dispose(this);
                break;
            default:
                if (jj9.dispose(this)) {
                    ((LinkedBlockingQueue) this.c).offer(d);
                }
                break;
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        ((LinkedBlockingQueue) this.c).offer(o9n.next(obj));
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                return jj9.isDisposed((cj9) get());
            default:
                return get() == jj9.DISPOSED;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        switch (this.b) {
            case 0:
                if (!b(th)) {
                    eo1.E(th);
                }
                break;
            default:
                ((LinkedBlockingQueue) this.c).offer(o9n.error(th));
                break;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.b) {
            case 0:
                return u.j(ee5.class.getSimpleName(), "{", super.toString(), "}");
            default:
                return super.toString();
        }
    }
}
