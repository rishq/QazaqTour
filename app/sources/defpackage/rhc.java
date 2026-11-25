package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rhc extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ thc j;
    public final /* synthetic */ ggc k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rhc(thc thcVar, ggc ggcVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = thcVar;
        this.k = ggcVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ggc ggcVar = this.k;
        thc thcVar = this.j;
        switch (b) {
            case 0:
                return new rhc(thcVar, ggcVar, continuation, (byte) 0);
            case 1:
                return new rhc(thcVar, ggcVar, continuation, (byte) 1);
            default:
                return new rhc(thcVar, ggcVar, continuation, (byte) 2);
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
        return ((rhc) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ggc ggcVar = this.k;
        thc thcVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ycd ycdVarB = thcVar.b(ggcVar);
                this.i = true;
                Object objM = cn3.M(ycdVarB, this);
                return objM == vo6Var ? vo6Var : objM;
            case 1:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objK0 = ln1.K0(thcVar.d, new rhc(thcVar, ggcVar, continuation, (byte) 2), this);
                    if (objK0 != obj2) {
                        objK0 = Unit.a;
                    }
                    if (objK0 == obj2) {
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
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    k98 k98Var = thcVar.a;
                    mf9 mf9Var = new mf9((Object) ggcVar, continuation, (byte) 19);
                    this.i = true;
                    if (jq6.x(k98Var, mf9Var, this) == vo6Var2) {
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
        }
    }
}
