package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class te5 extends AtomicReference implements cj9 {
    public final oe5 b;

    public te5(oe5 oe5Var, ue5 ue5Var) {
        this.b = oe5Var;
        lazySet(ue5Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        ue5 ue5Var = (ue5) getAndSet(null);
        if (ue5Var != null) {
            ue5Var.m(this);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == null;
    }
}
