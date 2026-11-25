package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i2d extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ s2d j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i2d(s2d s2dVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = s2dVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        s2d s2dVar = this.j;
        switch (b) {
            case 0:
                return new i2d(s2dVar, continuation, (byte) 0);
            case 1:
                return new i2d(s2dVar, continuation, (byte) 1);
            default:
                return new i2d(s2dVar, continuation, (byte) 2);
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
        return ((i2d) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        s2d s2dVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    t23 t23VarE0 = ut3.e0(s2dVar.b.t(), s2dVar.t, s2dVar.u, s2dVar.v, s2dVar.x, new h2d(s2dVar, null));
                    mf9 mf9Var = new mf9((Object) s2dVar, continuation, (byte) 24);
                    this.i = true;
                    if (uq50.r(t23VarE0, mf9Var, this) == vo6Var) {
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
                    ycd ycdVarU = s2dVar.b.u();
                    z1c z1cVar = new z1c(s2dVar, continuation, (byte) 4);
                    this.i = true;
                    if (uq50.r(ycdVarU, z1cVar, this) == vo6Var2) {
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
                    p2d p2dVar = new p2d(s2dVar.o.b(3000L), (byte) 0);
                    m2d m2dVar = new m2d(s2dVar, (byte) 0);
                    this.i = true;
                    if (p2dVar.collect(m2dVar, this) == vo6Var3) {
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
