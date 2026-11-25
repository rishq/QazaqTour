package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gqp extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gqp(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.k;
        Object obj2 = this.j;
        Object obj3 = this.i;
        switch (b) {
            case 0:
                return new gqp((hqp) obj3, (String) obj2, (Function1) obj, continuation, (byte) 0);
            case 1:
                return new gqp((uw00) obj3, (pu00) obj2, (qu00) obj, continuation, (byte) 1);
            default:
                return new gqp((f2r) obj3, (g830) obj2, (pee) obj, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((gqp) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ufu ufuVarI1 = ((hqp) obj4).b.i1((String) obj3);
                try {
                    Object objInvoke = ((Function1) obj2).invoke(ufuVarI1);
                    sm30.p(ufuVarI1, null);
                    return objInvoke;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        sm30.p(ufuVarI1, th);
                        throw th2;
                    }
                }
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uw00 uw00Var = (uw00) obj4;
                uw00Var.e.d();
                uw00Var.B6(null, Boolean.TRUE, (qu00) obj2, new f4k((Object) uw00Var, obj3, continuation, (byte) 21));
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((g830) obj3).a(((f2r) obj4).b, (pee) obj2);
        }
    }
}
