package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ca7 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ka7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca7(ka7 ka7Var, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = ka7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        ka7 ka7Var = this.i;
        switch (b) {
            case 0:
                return new ca7(ka7Var, continuation, (byte) 0);
            case 1:
                return new ca7(ka7Var, continuation, (byte) 1);
            case 2:
                return new ca7(ka7Var, continuation, (byte) 2);
            default:
                return new ca7(ka7Var, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ca7) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        u97 u97Var = u97.a;
        ka7 ka7Var = this.i;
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
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, k97Var, (Continuation) null, (byte) 29), 3);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var2 = ka7Var.j;
                dl20Var2.getClass();
                qxa qxaVar2 = dl20Var2.c;
                t97 t97Var = t97.a;
                if (qxaVar2 != null) {
                    ((p8b) qxaVar2).b(t97Var);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, t97Var, (Continuation) null, (byte) 29), 3);
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var3 = ka7Var.j;
                dl20Var3.getClass();
                qxa qxaVar3 = dl20Var3.c;
                if (qxaVar3 != null) {
                    ((p8b) qxaVar3).b(u97Var);
                }
                ln1.f0(a930.G(dl20Var3), null, null, new qs00(dl20Var3, u97Var, (Continuation) null, (byte) 29), 3);
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var4 = ka7Var.j;
                dl20Var4.getClass();
                qxa qxaVar4 = dl20Var4.c;
                if (qxaVar4 != null) {
                    ((p8b) qxaVar4).b(u97Var);
                }
                ln1.f0(a930.G(dl20Var4), null, null, new qs00(dl20Var4, u97Var, (Continuation) null, (byte) 29), 3);
                break;
        }
        return Unit.a;
    }
}
