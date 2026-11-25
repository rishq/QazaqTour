package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c1t extends bl20 implements a6x {
    public final /* synthetic */ d0e c;
    public final /* synthetic */ b6x d;
    public final z0t e;
    public final cv5 f;
    public final o16 g;
    public final hm2 h;

    public c1t(z0t z0tVar, cv5 cv5Var, o16 o16Var, hm2 hm2Var, s0o s0oVar) {
        o16Var.getClass();
        hm2Var.getClass();
        s0oVar.getClass();
        this.c = new d0e(z0tVar);
        this.d = new b6x(new d1t(y0t.None, false, true));
        this.e = z0tVar;
        this.f = cv5Var;
        this.g = o16Var;
        this.h = hm2Var;
        Continuation continuation = null;
        uq50.O(new ced(oo3.U(cn1.i(s0oVar.d()), a930.G(this), new t4x(0L, Long.MAX_VALUE), Boolean.TRUE), new cbq((Object) this, continuation, (byte) 25), (byte) 2), a930.G(this));
        ln1.f0(a930.G(this), null, null, new b1t(this, continuation, (byte) 0), 3);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final d1t U4() {
        return (d1t) this.d.U4();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }
}
