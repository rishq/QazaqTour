package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vnh extends AtomicReference implements mzn, cj9 {
    public final r96 b;
    public final r96 c;
    public final wb d;

    public vnh(r96 r96Var, r96 r96Var2, wb wbVar) {
        this.b = r96Var;
        this.c = r96Var2;
        this.d = wbVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (isDisposed()) {
            return;
        }
        lazySet(jj9.DISPOSED);
        try {
            this.d.run();
        } catch (Throwable th) {
            hvo.K(th);
            eo1.E(th);
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.setOnce(this, cj9Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this);
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.b.accept(obj);
        } catch (Throwable th) {
            hvo.K(th);
            ((cj9) get()).dispose();
            onError(th);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == jj9.DISPOSED;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (isDisposed()) {
            eo1.E(th);
            return;
        }
        lazySet(jj9.DISPOSED);
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            hvo.K(th2);
            eo1.E(new CompositeException(th, th2));
        }
    }
}
