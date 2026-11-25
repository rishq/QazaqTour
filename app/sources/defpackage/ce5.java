package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ce5 extends AtomicInteger implements oe5 {
    public final oe5 b;
    public final Iterator c;
    public final e74 d = new e74((byte) 3);

    public ce5(oe5 oe5Var, Iterator it) {
        this.b = oe5Var;
        this.c = it;
    }

    @Override // defpackage.oe5, defpackage.hnk
    public final void a() {
        b();
    }

    public final void b() {
        oe5 oe5Var = this.b;
        e74 e74Var = this.d;
        if (!e74Var.isDisposed() && getAndIncrement() == 0) {
            Iterator it = this.c;
            while (!e74Var.isDisposed()) {
                try {
                    if (!it.hasNext()) {
                        oe5Var.a();
                        return;
                    }
                    try {
                        Object next = it.next();
                        cn1.d0(next, "The CompletableSource returned is null");
                        ((xd5) next).i(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    } catch (Throwable th) {
                        hvo.K(th);
                        oe5Var.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    oe5Var.onError(th2);
                    return;
                }
            }
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.replace(this.d, cj9Var);
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.b.onError(th);
    }
}
