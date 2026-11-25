package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b2c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ q3c j;
    public final /* synthetic */ joq k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b2c(q3c q3cVar, Continuation continuation, joq joqVar, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = q3cVar;
        this.k = joqVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        joq joqVar = this.k;
        q3c q3cVar = this.j;
        switch (b) {
            case 0:
                return new b2c(q3cVar, continuation, joqVar, (byte) 0);
            case 1:
                return new b2c(q3cVar, continuation, joqVar, (byte) 1);
            default:
                return new b2c(q3cVar, continuation, joqVar, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((b2c) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        q3c q3cVar = this.j;
        joq joqVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    nzb nzbVar = new nzb(joqVar, false);
                    y.a("ExploreViewModel", "Sending " + nzbVar);
                    sm3 sm3Var = q3cVar.N1;
                    this.i = true;
                    if (sm3Var.send(nzbVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    nzb nzbVar2 = new nzb(joqVar, true);
                    y.a("ExploreViewModel", "Sending " + nzbVar2);
                    sm3 sm3Var2 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var2.send(nzbVar2, this) == vo6Var2) {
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
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    zzb zzbVar = new zzb(joqVar);
                    y.a("ExploreViewModel", "Sending " + zzbVar);
                    sm3 sm3Var3 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var3.send(zzbVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
