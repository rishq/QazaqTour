package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ea6 extends bl20 implements a6x {
    public final /* synthetic */ d0e c;
    public final /* synthetic */ b6x d;
    public final da6 e;
    public final ga6 f;

    public ea6(da6 da6Var, ga6 ga6Var, s0o s0oVar) {
        s0oVar.getClass();
        this.c = new d0e(da6Var);
        this.d = new b6x(new fa6(false));
        this.e = da6Var;
        this.f = ga6Var;
        uq50.O(new ced(j740.v(cn1.i(s0oVar.d())), new qx5((Object) this, (Continuation) null, (byte) 8), (byte) 2), a930.G(this));
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (fa6) this.d.U4();
    }
}
