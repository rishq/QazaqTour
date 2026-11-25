package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class da7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ka7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da7(ka7 ka7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = ka7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ka7 ka7Var = this.i;
        switch (b) {
            case 0:
                return new da7(ka7Var, continuation, (byte) 0);
            default:
                return new da7(ka7Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((da7) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((da7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 29;
        ka7 ka7Var = this.i;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var = ka7Var.j;
                dl20Var.getClass();
                k97 k97Var = new k97(ka7Var.H);
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(k97Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, k97Var, continuation, b2), 3);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var2 = ka7Var.j;
                dl20Var2.getClass();
                qxa qxaVar2 = dl20Var2.c;
                g97 g97Var = g97.a;
                if (qxaVar2 != null) {
                    ((p8b) qxaVar2).b(g97Var);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, g97Var, continuation, b2), 3);
                break;
        }
        return Unit.a;
    }
}
