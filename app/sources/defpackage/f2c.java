package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f2c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ q3c j;
    public final /* synthetic */ ufb k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2c(q3c q3cVar, Continuation continuation, ufb ufbVar, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = q3cVar;
        this.k = ufbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ufb ufbVar = this.k;
        q3c q3cVar = this.j;
        switch (b) {
            case 0:
                return new f2c(q3cVar, continuation, ufbVar, (byte) 0);
            default:
                return new f2c(q3cVar, continuation, ufbVar, (byte) 1);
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
        return ((f2c) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        q3c q3cVar = this.j;
        ufb ufbVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    qzb qzbVar = new qzb(ufbVar);
                    y.a("ExploreViewModel", "Sending " + qzbVar);
                    sm3 sm3Var = q3cVar.N1;
                    this.i = true;
                    if (sm3Var.send(qzbVar, this) == vo6Var) {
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
                    qzb qzbVar2 = new qzb(ufbVar);
                    y.a("ExploreViewModel", "Sending " + qzbVar2);
                    sm3 sm3Var2 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var2.send(qzbVar2, this) == vo6Var2) {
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
