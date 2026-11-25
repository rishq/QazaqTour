package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l11 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ Function2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l11(Function0 function0, Function2 function2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = function0;
        this.l = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                l11 l11Var = new l11(this.k, this.l, continuation, (byte) 0);
                l11Var.j = obj;
                return l11Var;
            default:
                l11 l11Var2 = new l11(this.k, this.l, continuation, (byte) 1);
                l11Var2.j = obj;
                return l11Var2;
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
        return ((l11) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function2 function2 = this.l;
        Function0 function0 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    to6 to6Var = (to6) this.j;
                    els elsVar = new els();
                    cgu cguVarN0 = ut3.N0(function0);
                    k11 k11Var = new k11(elsVar, to6Var, function2, (byte) 0);
                    this.i = true;
                    if (cguVarN0.collect(k11Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    to6 to6Var2 = (to6) this.j;
                    els elsVar2 = new els();
                    cgu cguVarN1 = ut3.N0(function0);
                    k11 k11Var2 = new k11(elsVar2, to6Var2, function2, (byte) 1);
                    this.i = true;
                    if (cguVarN1.collect(k11Var2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
