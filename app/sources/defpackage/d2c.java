package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d2c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ q3c j;
    public final /* synthetic */ h50 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2c(q3c q3cVar, Continuation continuation, h50 h50Var) {
        super(2, continuation);
        this.h = (byte) 1;
        this.j = q3cVar;
        this.k = h50Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        h50 h50Var = this.k;
        q3c q3cVar = this.j;
        switch (b) {
            case 0:
                return new d2c(q3cVar, h50Var, continuation, (byte) 0);
            case 1:
                return new d2c(q3cVar, continuation, h50Var);
            case 2:
                return new d2c(q3cVar, h50Var, continuation, (byte) 2);
            default:
                return new d2c(q3cVar, h50Var, continuation, (byte) 3);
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
            case 2:
                break;
        }
        return ((d2c) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 3;
        h50 h50Var = this.k;
        q3c q3cVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    int i = q3c.V2;
                    if (ln1.K0(q3cVar.A, new d2c(q3cVar, h50Var, continuation, b2), this) == vo6Var) {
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
                    j0c j0cVar = new j0c(h50Var.k.b);
                    y.a("ExploreViewModel", "Sending " + j0cVar);
                    sm3 sm3Var = q3cVar.N1;
                    this.i = true;
                    if (sm3Var.send(j0cVar, this) == vo6Var2) {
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
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    int i2 = q3c.V2;
                    if (ln1.K0(q3cVar.A, new d2c(q3cVar, h50Var, continuation, b2), this) == vo6Var3) {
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
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                h50 h50Var2 = this.k;
                if (!z4) {
                    hzg.W(obj);
                    xu6 xu6Var = q3cVar.y1;
                    this.i = true;
                    obj = xu6Var.c(h50Var2, this);
                    if (obj == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                h50 h50Var3 = (h50) obj;
                if (h50Var3 == null) {
                    return null;
                }
                q3cVar.g.e6(h50Var3.a, h50Var3.b, h50Var2);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d2c(q3c q3cVar, h50 h50Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = q3cVar;
        this.k = h50Var;
    }
}
