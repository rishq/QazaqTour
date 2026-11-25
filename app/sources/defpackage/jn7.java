package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jn7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;
    public final /* synthetic */ tfg k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn7(yq7 yq7Var, tfg tfgVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
        this.k = tfgVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        tfg tfgVar = this.k;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                return new jn7(yq7Var, tfgVar, continuation, (byte) 0);
            default:
                return new jn7(yq7Var, tfgVar, continuation, (byte) 1);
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
        return ((jn7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    n640 n640Var = this.j.B;
                    this.i = true;
                    if (n640Var.C(this.k, new it7(310, 384), this) == vo6Var) {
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
                    yq7 yq7Var = this.j;
                    bfl bflVar = (bfl) yq7Var.N.o.getValue();
                    tfg tfgVar = bflVar.c;
                    q0u q0uVar = bflVar.b;
                    vi7 vi7Var = new vi7(1, yq7Var, yq7.class, "handleGetRouteError", "handleGetRouteError(Lcom/qazaqtour/byot/domain/model/GetRouteError;)V", 0, (byte) 12);
                    this.i = true;
                    if (yq7Var.d.k(tfgVar, this.k, q0uVar, vi7Var, this) == vo6Var2) {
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
