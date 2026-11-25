package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ums extends bl20 {
    public final /* synthetic */ d0e c;
    public final rms d;
    public final pms e;
    public final tms f;
    public final e6x g;
    public final cl20 h;
    public final eh4 i;

    public ums(rms rmsVar, pms pmsVar, tms tmsVar, ba20 ba20Var, io6 io6Var) {
        rmsVar.getClass();
        pmsVar.getClass();
        tmsVar.getClass();
        ba20Var.getClass();
        io6Var.getClass();
        this.c = new d0e(tmsVar);
        this.d = rmsVar;
        this.e = pmsVar;
        this.f = tmsVar;
        this.g = al6.O(new qms(mm6.INITIAL, ""));
        Continuation continuation = null;
        uq50.O(p45.G(new ced(!ba20Var.u.k.t() ? w9a.b : j740.v(p45.G(new cgu(new moq(ba20Var, continuation, (byte) 27)), ba20Var.D)), new cbq((Object) this, continuation, (byte) 20), (byte) 2), io6Var), a930.G(this));
        cl20 cl20Var = new cl20(this);
        this.h = cl20Var;
        this.i = j740.S(cl20Var.c);
    }

    public final qms B6() {
        return (qms) oo3.s(this.g).b.getValue();
    }
}
