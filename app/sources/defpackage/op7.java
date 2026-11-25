package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class op7 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ op7(yq7 yq7Var, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                return new op7(yq7Var, continuation, (byte) 0);
            default:
                return new op7(yq7Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((op7) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        yq7 yq7Var = this.j;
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
                tfg tfgVar = ((bfl) yq7Var.N.o.getValue()).c;
                pau pauVarI = yq7Var.d.i();
                this.i = true;
                o38 o38Var = yq7Var.n;
                Object objG = o38Var.g(tfgVar, pauVarI, ((o5u) ((e6x) o38Var.g).getValue()).b - 1, this);
                return objG == vo6Var ? vo6Var : objG;
            default:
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
                tfg tfgVar2 = ((bfl) yq7Var.N.o.getValue()).c;
                pau pauVarI2 = yq7Var.d.i();
                this.i = true;
                o38 o38Var2 = yq7Var.n;
                Object objG2 = o38Var2.g(tfgVar2, pauVarI2, ((o5u) ((e6x) o38Var2.g).getValue()).b + 1, this);
                return objG2 == vo6Var2 ? vo6Var2 : objG2;
        }
    }
}
