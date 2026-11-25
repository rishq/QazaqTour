package defpackage;

import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xn6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ao6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn6(ao6 ao6Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ao6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ao6 ao6Var = this.j;
        switch (b) {
            case 0:
                return new xn6(ao6Var, continuation, (byte) 0);
            case 1:
                return new xn6(ao6Var, continuation, (byte) 1);
            default:
                return new xn6(ao6Var, continuation, (byte) 2);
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
        return ((xn6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objB;
        byte b = this.h;
        byte b2 = 0;
        ao6 ao6Var = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    yza yzaVar = ao6Var.a;
                    wn6 wn6Var = new wn6(ao6Var, continuation, b2);
                    tr1 tr1Var = new tr1(2, continuation, (byte) 15);
                    this.i = true;
                    objA = yzaVar.a(wn6Var, tr1Var, this);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                Throwable thB = gct.b(objA);
                if (thB == null) {
                    return (gj4) objA;
                }
                return ((thB instanceof ExecuteNetworkCall$ResponseFailureException) && ((ExecuteNetworkCall$ResponseFailureException) thB).b == 403) ? hj4.a : ij4.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                rca rcaVar = ao6Var.b;
                this.i = true;
                Object objB2 = rcaVar.b(this);
                return objB2 == vo6Var2 ? vo6Var2 : objB2;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    yza yzaVar2 = ao6Var.a;
                    wn6 wn6Var2 = new wn6(ao6Var, continuation, b3);
                    this.i = true;
                    objB = yzaVar2.b(wn6Var2, this);
                    if (objB == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(objB);
                if (thB2 != null) {
                    tfj.k(ao6Var.d, "CorosDataRepositoryImpl", "an attempt to disconnect from Coros failed", thB2, null, null, 24);
                    return new gct(new fct(thB2));
                }
                ao6Var.c.a(false);
                return new gct(Unit.a);
        }
    }
}
