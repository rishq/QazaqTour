package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n800 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ b900 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n800(b900 b900Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = b900Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b900 b900Var = this.i;
        switch (b) {
            case 0:
                return new n800(b900Var, continuation, (byte) 0);
            default:
                return new n800(b900Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((n800) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        byte b2 = 1;
        b900 b900Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ln1.f0(a930.G(b900Var), null, null, new n800(b900Var, continuation, b2), 3);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uq50.O(p45.G(new ced(j740.v(new on7(j740.w(new atu(o41.t(b900Var.n, 100L), (byte) 10), new ttz((byte) 15), j740.g), (byte) 1)), new j5z(b900Var, null, (byte) 3), (byte) 2), b900Var.j), a930.G(b900Var));
                break;
        }
        return Unit.a;
    }
}
