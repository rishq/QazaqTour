package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z0h extends p7h {
    public final Function1 h;

    public z0h(Function1 function1) {
        this.h = function1;
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return false;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) {
        this.h.invoke(th);
    }
}
