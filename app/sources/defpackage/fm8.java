package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fm8 extends n7l implements xr9 {
    public final lgl p;
    public boolean q;
    public boolean r;
    public boolean s;

    public fm8(lgl lglVar) {
        this.p = lglVar;
    }

    @Override // defpackage.n7l
    public final void U0() {
        ln1.f0(Q0(), null, null, new jn5((Object) this, (Continuation) null, (byte) 9), 3);
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        dvhVar.a();
        m74 m74Var = dvhVar.b;
        if (this.q) {
            yr9.o0(dvhVar, vz4.c(vz4.b, 0.3f), 0L, m74Var.e(), 0.0f, null, null, 122);
        } else if (this.r || this.s) {
            yr9.o0(dvhVar, vz4.c(vz4.b, 0.1f), 0L, m74Var.e(), 0.0f, null, null, 122);
        }
    }
}
