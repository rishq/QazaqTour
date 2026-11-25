package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dwj extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ gxj j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dwj(gxj gxjVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = gxjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        gxj gxjVar = this.j;
        switch (b) {
            case 0:
                return new dwj(gxjVar, continuation, (byte) 0);
            default:
                return new dwj(gxjVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((dwj) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                gxj gxjVar = this.j;
                if (!z) {
                    hzg.W(obj);
                    m4w m4wVar = gxjVar.L;
                    this.i = true;
                    if (m4wVar.emit(nxj.a, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                dgh[] dghVarArr = gxj.M1;
                ((hxj) gxjVar.J.b.getValue()).getClass();
                gxjVar.J6(wqj.a);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                gxj gxjVar2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    m4w m4wVar2 = gxjVar2.L;
                    this.i = true;
                    if (m4wVar2.emit(uxj.a, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                gxjVar2.H = new eej(0, gxjVar2, gxj.class, "attempt3DTiltAfterPaywall", "attempt3DTiltAfterPaywall()V", 0, (byte) 5);
                return Unit.a;
        }
    }
}
