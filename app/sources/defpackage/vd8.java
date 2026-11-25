package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vd8 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ d0r j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vd8(d0r d0rVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = d0rVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        d0r d0rVar = this.j;
        switch (b) {
            case 0:
                vd8 vd8Var = new vd8(d0rVar, continuation, (byte) 0);
                vd8Var.i = obj;
                return vd8Var;
            default:
                vd8 vd8Var2 = new vd8(d0rVar, continuation, (byte) 1);
                vd8Var2.i = obj;
                return vd8Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ghl ghlVar = (ghl) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((vd8) create(ghlVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        d0r d0rVar = this.j;
        ghl ghlVar = (ghl) this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objC = ghlVar.c(d0rVar);
                if (objC == null) {
                    return 0L;
                }
                return objC;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghlVar.d(d0rVar);
                return Unit.a;
        }
    }
}
