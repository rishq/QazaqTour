package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zpk extends bl20 implements hxa, a6x {
    public final /* synthetic */ dl20 c;
    public final /* synthetic */ b6x d;
    public final zt9 e;
    public final hz0 f;
    public final ysk g;

    public zpk(zt9 zt9Var, s0o s0oVar, hz0 hz0Var, ysk yskVar, io6 io6Var) {
        s0oVar.getClass();
        hz0Var.getClass();
        yskVar.getClass();
        io6Var.getClass();
        Continuation continuation = null;
        this.c = new dl20(null, 3);
        this.d = new b6x(ysk.a(zt9Var.B()));
        this.e = zt9Var;
        this.f = hz0Var;
        this.g = yskVar;
        uq50.O(p45.G(eo1.m(new ced(cn1.i(s0oVar.d()), new ya0((Object) this, continuation, (byte) 10), (byte) 2), "MediaFragmentViewModel", null), io6Var), a930.G(this));
        ln1.f0(a930.G(this), null, null, new ra0((Object) this, continuation, (byte) 9), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (xsk) this.d.U4();
    }
}
