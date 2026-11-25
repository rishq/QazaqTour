package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n400 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ n500 i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n400(n500 n500Var, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = n500Var;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new n400(this.i, this.j, continuation, (byte) 0);
            default:
                return new n400(this.i, this.j, continuation, (byte) 1);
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
        return ((n400) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.j;
        n500 n500Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cl20 cl20Var = n500Var.G;
                n500Var.g.getClass();
                cl20Var.b(new t300(j));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cl20 cl20Var2 = n500Var.G;
                n500Var.g.getClass();
                cl20Var2.b(new w300(j));
                break;
        }
        return Unit.a;
    }
}
