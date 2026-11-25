package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class usn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ htn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ usn(htn htnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = htnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        htn htnVar = this.j;
        switch (b) {
            case 0:
                return new usn(htnVar, continuation, (byte) 0);
            case 1:
                return new usn(htnVar, continuation, (byte) 1);
            case 2:
                return new usn(htnVar, continuation, (byte) 2);
            default:
                return new usn(htnVar, continuation, (byte) 3);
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
        return ((usn) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        byte b = this.h;
        htn htnVar = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                e6x e6xVar = htnVar.w;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(3000L, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Object value3 = e6xVar.getValue();
                wtn wtnVar = value3 instanceof wtn ? (wtn) value3 : null;
                if (wtnVar != null) {
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, new wtn(wtnVar.a, true)));
                }
                htnVar.D = null;
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    sm3 sm3Var = htnVar.y;
                    this.i = true;
                    if (sm3Var.send(vqn.a, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                e6x e6xVar2 = htnVar.C;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, null));
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    nfd nfdVar = new nfd(htnVar.B, ((p320) htnVar.m).d(htnVar.n.a.k.p()), ftn.b);
                    zz0 zz0Var = new zz0((Object) htnVar, continuation, (byte) 14);
                    this.i = true;
                    if (uq50.r(nfdVar, zz0Var, this) == vo6Var3) {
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
                if (!z4) {
                    hzg.W(obj);
                    g1s g1sVar = htnVar.q.c;
                    ha7 ha7Var = new ha7(htnVar, continuation, b2);
                    this.i = true;
                    if (uq50.r(g1sVar, ha7Var, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
        }
    }
}
