package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pr9 extends yq9 {
    public qr9 K;
    public lbo L;
    public boolean M;
    public y3e N;
    public y3e O;
    public boolean P;

    @Override // defpackage.yq9
    public final Object g1(s36 s36Var, yz0 yz0Var) {
        Object objA = this.K.a(fil.UserInput, new t36((Object) s36Var, (Object) this, (Continuation) null, (byte) 19), yz0Var);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    @Override // defpackage.yq9
    public final void o1(long j) {
        if (!this.o || Intrinsics.f(this.N, or9.a)) {
            return;
        }
        ln1.f0(Q0(), null, yo6.UNDISPATCHED, new ji1((Object) this, j, (Continuation) null, (byte) 5), 1);
    }

    @Override // defpackage.yq9
    public final void p1(bq9 bq9Var) {
        if (!this.o || Intrinsics.f(this.O, or9.b)) {
            return;
        }
        ln1.f0(Q0(), null, yo6.UNDISPATCHED, new t36((Object) this, (Object) bq9Var, (Continuation) null, (byte) 20), 1);
    }

    @Override // defpackage.yq9
    public final boolean x1() {
        return this.M;
    }
}
