package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bqp extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final spu d;
    public final iop e;
    public final vs5 f;
    public final v2y g;
    public final bps h;

    public bqp(spu spuVar, iop iopVar, vs5 vs5Var) {
        iopVar.getClass();
        this.c = new b6x(spp.b);
        this.d = spuVar;
        this.e = iopVar;
        this.f = vs5Var;
        this.g = myh.b(new qyn(this, (byte) 11));
        this.h = new bps();
        ln1.f0(a930.G(this), null, null, new bio((Object) this, (Continuation) null, (byte) 5), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (ypp) this.c.U4();
    }
}
