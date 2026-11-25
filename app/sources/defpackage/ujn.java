package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ujn extends AtomicReference implements cj9, Runnable {
    public final mzn b;

    public ujn(mzn mznVar) {
        this.b = mznVar;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == jj9.DISPOSED;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isDisposed()) {
            return;
        }
        mzn mznVar = this.b;
        mznVar.g(0L);
        lazySet(v9a.INSTANCE);
        mznVar.a();
    }
}
