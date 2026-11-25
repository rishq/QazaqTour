package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h60 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ i60 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h60(i60 i60Var, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = i60Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        i60 i60Var = this.i;
        switch (b) {
            case 0:
                return new h60(i60Var, continuation, (byte) 0);
            default:
                return new h60(i60Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((h60) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        i60 i60Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((AtomicInteger) i60Var.l).incrementAndGet();
                tfj.h(((ofy) i60Var.i).a(), "QazaqTourReactiveAuthenticator", "[Reactive Authentication] - Reactive auth refresh failed", null, null, luv.b(pfj.a), 12);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj.h(((ofy) i60Var.i).a(), "QazaqTourReactiveAuthenticator", "[Reactive Authentication] - Reactive auth refresh failed with 'Other' failure", null, null, luv.b(pfj.a), 12);
                break;
        }
        return Unit.a;
    }
}
