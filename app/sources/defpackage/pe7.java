package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pe7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ uhl j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe7(byte b, uhl uhlVar, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.h = b;
        this.j = uhlVar;
        this.k = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function1 function1 = this.k;
        uhl uhlVar = this.j;
        switch (b) {
            case 0:
                return new pe7((byte) 0, uhlVar, continuation, function1);
            case 1:
                return new pe7((byte) 1, uhlVar, continuation, function1);
            default:
                return new pe7((byte) 2, uhlVar, continuation, function1);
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
        return ((pe7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.h;
        Function1 function1 = this.k;
        uhl uhlVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new k9(uhlVar, (byte) 29));
                    cg cgVar = new cg(function1, (byte) 3);
                    this.i = true;
                    if (cguVarN0.collect(cgVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    cgu cguVarN1 = ut3.N0(new ki7(uhlVar, (byte) 20));
                    cg cgVar2 = new cg(function1, (byte) 4);
                    this.i = true;
                    Object objCollect = cguVarN1.collect(new g96(cgVar2, (byte) 4), this);
                    if (objCollect != vo6Var2) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var2) {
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
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    cgu cguVarN2 = ut3.N0(new kmt(uhlVar, (byte) 17));
                    cg cgVar3 = new cg(function1, (byte) 7);
                    this.i = true;
                    if (cguVarN2.collect(cgVar3, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
