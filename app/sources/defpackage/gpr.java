package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gpr extends AtomicBoolean implements cj9 {
    public final mzn b;
    public final hpr c;

    public gpr(mzn mznVar, hpr hprVar) {
        this.b = mznVar;
        this.c = hprVar;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.c.J(this);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get();
    }
}
