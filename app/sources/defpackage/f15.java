package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f15 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ g15 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f15(g15 g15Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = g15Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        g15 g15Var = this.j;
        switch (b) {
            case 0:
                return new f15(g15Var, continuation, (byte) 0);
            case 1:
                return new f15(g15Var, continuation, (byte) 1);
            default:
                return new f15(g15Var, continuation, (byte) 2);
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
        return ((f15) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        g15 g15Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    long jB = ((zj20) yg8.u(g15Var, lm5.t)).b();
                    this.i = true;
                    if (cn1.I(jB, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Function0 function0 = g15Var.N;
                if (function0 != null) {
                    function0.invoke();
                }
                if (g15Var.O) {
                    ((dfq) ((kif) yg8.u(g15Var, lm5.l))).a(0);
                }
                g15Var.V = true;
                y1x y1xVar = g15Var.T;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                g15Var.T = null;
                g15Var.S = null;
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    long jB2 = ((zj20) yg8.u(g15Var, lm5.t)).b();
                    this.i = true;
                    if (cn1.I(jB2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Function0 function1 = g15Var.N;
                if (function1 != null) {
                    function1.invoke();
                }
                if (g15Var.O) {
                    ((dfq) ((kif) yg8.u(g15Var, lm5.l))).a(0);
                }
                g15Var.z1 = true;
                y1x y1xVar2 = g15Var.i1;
                if (y1xVar2 != null) {
                    y1xVar2.a(null);
                }
                g15Var.i1 = null;
                g15Var.Z = null;
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    long jB3 = ((zj20) yg8.u(g15Var, lm5.t)).b();
                    this.i = true;
                    if (cn1.I(jB3, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Function0 function2 = g15Var.N;
                if (function2 != null) {
                    function2.invoke();
                }
                return Unit.a;
        }
    }
}
