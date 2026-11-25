package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vm7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm7(yq7 yq7Var, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        boolean z = this.k;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                return new vm7(yq7Var, z, continuation, (byte) 0);
            case 1:
                return new vm7(yq7Var, z, continuation, (byte) 1);
            default:
                return new vm7(yq7Var, z, continuation, (byte) 2);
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
        return ((vm7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                yq7 yq7Var = this.j;
                if (!z) {
                    hzg.W(obj);
                    at7 at7Var = yq7Var.N;
                    pau pauVarI = yq7Var.d.i();
                    br7 br7Var = (br7) yq7Var.V.getValue();
                    this.i = true;
                    if (at7Var.m(pauVarI, br7Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                yq7.l7(yq7Var, yq7Var.Y6(), eg0.CloseLoop, null, this.k, 4);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                yq7 yq7Var2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    at7 at7Var2 = yq7Var2.N;
                    pau pauVarI2 = yq7Var2.d.i();
                    br7 br7Var2 = (br7) yq7Var2.V.getValue();
                    this.i = true;
                    if (at7Var2.t(pauVarI2, br7Var2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                yq7.l7(yq7Var2, yq7Var2.Y6(), eg0.DoubleBack, null, this.k, 4);
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                yq7 yq7Var3 = this.j;
                if (!z3) {
                    hzg.W(obj);
                    at7 at7Var3 = yq7Var3.N;
                    pau pauVarI3 = yq7Var3.d.i();
                    br7 br7Var3 = (br7) yq7Var3.V.getValue();
                    this.i = true;
                    if (at7Var3.u(pauVarI3, br7Var3, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                yq7.l7(yq7Var3, yq7Var3.Y6(), eg0.ReverseDirection, null, this.k, 4);
                return Unit.a;
        }
    }
}
