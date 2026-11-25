package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vds extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ o84 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vds(o84 o84Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = o84Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        o84 o84Var = this.j;
        switch (b) {
            case 0:
                vds vdsVar = new vds(o84Var, continuation, (byte) 0);
                vdsVar.i = obj;
                return vdsVar;
            default:
                vds vdsVar2 = new vds(o84Var, continuation, (byte) 1);
                vdsVar2.i = obj;
                return vdsVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((vds) create((sg20) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((vds) create((kds) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        o84 o84Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                sg20 sg20Var = (sg20) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = (e6x) o84Var.n;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, kds.a((kds) value, false, false, null, null, null, sg20Var.a, sg20Var.b, sg20Var.c, false, null, 799)));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ids) o84Var.k).a.b(new ki20(Boolean.valueOf(((kds) obj2).b), jds.a));
                break;
        }
        return Unit.a;
    }
}
