package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nde extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ wde j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nde(wde wdeVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = wdeVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        wde wdeVar = this.j;
        switch (b) {
            case 0:
                return new nde(wdeVar, continuation, (byte) 0);
            default:
                return new nde(wdeVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((nde) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        wde wdeVar = this.j;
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
                zov zovVar = wdeVar.g;
                this.i = true;
                Object objA = zovVar.a(this);
                return objA == vo6Var ? vo6Var : objA;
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
                yov yovVar = wdeVar.f;
                this.i = true;
                Object objC = yovVar.c(this);
                return objC == vo6Var2 ? vo6Var2 : objC;
        }
    }
}
