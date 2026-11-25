package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gw1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ fc3 j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw1(Function1 function1, fc3 fc3Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = function1;
        this.j = fc3Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new gw1(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new gw1(this.j, this.k, continuation, (byte) 1);
            default:
                return new gw1(this.k, this.j, continuation);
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
        return ((gw1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.h;
        Function1 function1 = this.k;
        fc3 fc3Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new fw1(fc3Var, (byte) 0));
                    cg cgVar = new cg(function1, (byte) 1);
                    this.i = true;
                    Object objCollect = cguVarN0.collect(new g96(cgVar, (byte) 4), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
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
                    cgu cguVarN1 = ut3.N0(new fw1(fc3Var, (byte) 1));
                    cg cgVar2 = new cg(function1, (byte) 2);
                    this.i = true;
                    Object objCollect2 = cguVarN1.collect(new g96(cgVar2, (byte) 4), this);
                    if (objCollect2 != vo6Var2) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 == vo6Var2) {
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
                    cgu cguVarN2 = ut3.N0(new fw1(fc3Var, (byte) 3));
                    gx1 gx1Var = new gx1(function1, (byte) 3);
                    this.i = true;
                    Object objCollect3 = cguVarN2.collect(new g96(gx1Var, (byte) 4), this);
                    if (objCollect3 != vo6Var3) {
                        objCollect3 = Unit.a;
                    }
                    if (objCollect3 == vo6Var3) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw1(fc3 fc3Var, Function1 function1, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = fc3Var;
        this.k = function1;
    }
}
