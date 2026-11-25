package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e400 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ n500 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e400(byte b, n500 n500Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.i = n500Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        n500 n500Var = this.i;
        switch (b) {
            case 0:
                return new e400((byte) 0, n500Var, continuation);
            case 1:
                return new e400((byte) 1, n500Var, continuation);
            default:
                return new e400((byte) 2, n500Var, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((e400) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        n500 n500Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Continuation continuation = null;
                uq50.O(new ced(ued.c(new atu(n500Var.N, (byte) 8), new a400((byte) 0, n500Var, continuation)), new h7x((Object) n500Var, continuation, (byte) 18), (byte) 2), a930.G(n500Var));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cl20 cl20Var = n500Var.G;
                n500Var.g.getClass();
                cl20Var.b(v300.a);
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cl20 cl20Var2 = n500Var.G;
                n500Var.g.getClass();
                cl20Var2.b(r300.a);
                break;
        }
        return Unit.a;
    }
}
