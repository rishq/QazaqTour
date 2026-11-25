package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aw10 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Throwable i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw10() {
        super(3, null);
        this.h = (byte) 2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                aw10 aw10Var = new aw10(3, continuation, (byte) 0);
                aw10Var.i = th;
                return aw10Var.invokeSuspend(Unit.a);
            case 1:
                aw10 aw10Var2 = new aw10(3, continuation, (byte) 1);
                aw10Var2.i = th;
                return aw10Var2.invokeSuspend(Unit.a);
            default:
                aw10 aw10Var3 = new aw10(3, continuation, (byte) 2);
                aw10Var3.i = th;
                return aw10Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Throwable th = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y.b("UserDetailsViewModel", "retrieve and store user failed in UserDetailsViewModel", th);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y.c("UserDetailsViewModel", "Error fetching mutual connections " + th, true);
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ect ectVar = gct.c;
                hzg.p(th);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw10(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
