package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w80 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ f90 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w80(f90 f90Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = f90Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        f90 f90Var = this.j;
        switch (b) {
            case 0:
                return new w80(f90Var, continuation, (byte) 0);
            case 1:
                return new w80(f90Var, continuation, (byte) 1);
            case 2:
                return new w80(f90Var, continuation, (byte) 2);
            default:
                return new w80(f90Var, continuation, (byte) 3);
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
            case 2:
                break;
        }
        return ((w80) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.h;
        byte b2 = 0;
        byte b3 = 2;
        f90 f90Var = this.j;
        Continuation continuation = null;
        byte b4 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objCollect = f90Var.b.b.a(ggc.NavSightsAlongTheTrail).collect(new b90(f90Var, b2), this);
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
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    zif zifVar = (zif) f90Var.e;
                    oh4 oh4VarA = zifVar.a(uee.b);
                    oh4 oh4VarA2 = zifVar.a(dfe.b);
                    ycd[] ycdVarArr = {oh4VarA, oh4VarA2};
                    Object objH = ln1.H(new b90(f90Var, b4), new ted((b4e) c90.b, continuation, (byte) 4), this, va6.e, ycdVarArr);
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH != obj2) {
                        objH = Unit.a;
                    }
                    if (objH == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    if (f90Var.c(this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    Object objCollect2 = ued.c(f90Var.b.b.a(ggc.NavSightsAlongTheTrail), new v8(continuation, (Object) f90Var, (byte) 5)).collect(new b90(f90Var, b3), this);
                    if (objCollect2 != vo6Var3) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
