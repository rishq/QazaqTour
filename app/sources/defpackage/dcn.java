package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dcn extends bl20 implements hxa, a6x {
    public final /* synthetic */ dl20 c;
    public final /* synthetic */ b6x d;
    public final fcn e;
    public final vwh f;
    public final kf10 g;
    public final hz0 h;
    public final hgc i;
    public final vzp j;

    public dcn(fcn fcnVar, s0o s0oVar, vwh vwhVar, kf10 kf10Var, hz0 hz0Var, hgc hgcVar, vzp vzpVar) {
        fcnVar.getClass();
        s0oVar.getClass();
        kf10Var.getClass();
        hz0Var.getClass();
        hgcVar.getClass();
        Continuation continuation = null;
        this.c = new dl20(null, 3);
        this.d = new b6x(ecn.h);
        this.e = fcnVar;
        this.f = vwhVar;
        this.g = kf10Var;
        this.h = hz0Var;
        this.i = hgcVar;
        this.j = vzpVar;
        uq50.O(new ced(s0oVar.b(0L), new ccn(this, continuation, (byte) 1), (byte) 2), a930.G(this));
        hz0Var.b(new w((byte) 28));
        ln1.f0(a930.G(this), null, null, new ccn(this, continuation, (byte) 0), 3);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final ecn U4() {
        return (ecn) this.d.U4();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
