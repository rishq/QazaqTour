package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ngw extends AtomicReference implements cj9, Runnable {
    public final hfw b;

    public ngw(hfw hfwVar) {
        this.b = hfwVar;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return jj9.isDisposed((cj9) get());
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.onSuccess(0L);
    }
}
