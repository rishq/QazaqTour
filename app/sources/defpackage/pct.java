package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pct extends p7h {
    public final d74 h;

    public pct(d74 d74Var) {
        this.h = d74Var;
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return false;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) {
        ect ectVar = gct.c;
        this.h.resumeWith(Unit.a);
    }
}
