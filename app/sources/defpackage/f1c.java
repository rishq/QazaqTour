package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f1c extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ q3c i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1c(q3c q3cVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = q3cVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        q3c q3cVar = this.i;
        switch (b) {
            case 0:
                return new f1c(q3cVar, continuation, (byte) 0);
            default:
                return new f1c(q3cVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((f1c) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        q3c q3cVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, continuation, (byte) 8), 3);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, continuation, (byte) 22), 3);
                break;
        }
        return Unit.a;
    }
}
