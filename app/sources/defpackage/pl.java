package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pl extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ i75 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pl(i75 i75Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = i75Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        i75 i75Var = this.j;
        switch (b) {
            case 0:
                pl plVar = new pl(i75Var, continuation, (byte) 0);
                plVar.i = obj;
                return plVar;
            default:
                pl plVar2 = new pl(i75Var, continuation, (byte) 1);
                plVar2.i = obj;
                return plVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((pl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((pl) create((kcn) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        i75 i75Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i75Var.B6((to6) obj2);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = i75Var.k;
                k75 k75Var = i75Var.d;
                j75 j75Var = (j75) e6xVar.getValue();
                boolean z = ((kcn) obj2).getUnseen() > 0;
                k75Var.getClass();
                j75Var.getClass();
                j75 j75Var2 = new j75(z);
                e6xVar.getClass();
                e6xVar.m(null, j75Var2);
                break;
        }
        return Unit.a;
    }
}
