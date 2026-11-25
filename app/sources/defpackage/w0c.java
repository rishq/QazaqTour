package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w0c extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ vie j;
    public final /* synthetic */ q3c k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0c(q3c q3cVar, Continuation continuation, vie vieVar) {
        super(2, continuation);
        this.k = q3cVar;
        this.j = vieVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        q3c q3cVar = this.k;
        vie vieVar = this.j;
        switch (b) {
            case 0:
                return new w0c(q3cVar, continuation, vieVar);
            default:
                return new w0c(vieVar, q3cVar, continuation);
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
        return ((w0c) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        vie vieVar = this.j;
        q3c q3cVar = this.k;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    szb szbVar = new szb(vieVar);
                    y.a("ExploreViewModel", "Sending " + szbVar);
                    sm3 sm3Var = q3cVar.N1;
                    this.i = true;
                    if (sm3Var.send(szbVar, this) == vo6Var) {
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
                    szb szbVar2 = new szb(vieVar);
                    g830 g830Var = q3cVar.H;
                    tee teeVar = tee.b;
                    e1c e1cVar = new e1c(b2, szbVar2, q3cVar, continuation);
                    f1c f1cVar = new f1c(q3cVar, continuation, b2);
                    g1c g1cVar = new g1c(b2, szbVar2, q3cVar, continuation);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, teeVar, e1cVar, f1cVar, g1cVar, this) == vo6Var2) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0c(vie vieVar, q3c q3cVar, Continuation continuation) {
        super(2, continuation);
        this.j = vieVar;
        this.k = q3cVar;
    }
}
