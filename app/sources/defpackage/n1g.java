package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n1g extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final spu d;
    public final iop e;
    public final fv5 f;
    public final v2y g;
    public final bps h;

    public n1g(spu spuVar, iop iopVar, fv5 fv5Var) {
        iopVar.getClass();
        this.c = new b6x(d1g.b);
        this.d = spuVar;
        this.e = iopVar;
        this.f = fv5Var;
        this.g = myh.b(new s7c(this, (byte) 26));
        this.h = new bps();
        ln1.f0(a930.G(this), null, null, new h2f(this, null, (byte) 8), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (j1g) this.c.U4();
    }
}
