package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class edw extends AtomicBoolean implements cj9 {
    public final hfw b;
    public final fdw c;

    public edw(hfw hfwVar, fdw fdwVar) {
        this.b = hfwVar;
        this.c = fdwVar;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.c.o(this);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get();
    }
}
