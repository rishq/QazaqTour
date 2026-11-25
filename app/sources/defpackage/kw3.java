package defpackage;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kw3 extends AtomicReference implements oe5, cj9, r96 {
    public final r96 b;
    public final wb c;

    public kw3(zhx zhxVar) {
        this.b = this;
        this.c = zhxVar;
    }

    @Override // defpackage.oe5, defpackage.hnk
    public final void a() {
        try {
            this.c.run();
        } catch (Throwable th) {
            hvo.K(th);
            eo1.E(th);
        }
        lazySet(jj9.DISPOSED);
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        eo1.E(new OnErrorNotImplementedException((Throwable) obj));
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        jj9.setOnce(this, cj9Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == jj9.DISPOSED;
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            hvo.K(th2);
            eo1.E(th2);
        }
        lazySet(jj9.DISPOSED);
    }

    public kw3(wb wbVar, r96 r96Var) {
        this.b = r96Var;
        this.c = wbVar;
    }
}
