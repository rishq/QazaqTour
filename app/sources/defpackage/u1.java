package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ v1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(v1 v1Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = v1Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        v1 v1Var = this.i;
        switch (b) {
            case 0:
                return new u1(v1Var, continuation, (byte) 0);
            default:
                return new u1(v1Var, continuation, (byte) 1);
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
        return ((u1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        v1 v1Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (v1Var.D == null) {
                    q1g q1gVar = new q1g();
                    lgl lglVar = v1Var.r;
                    if (lglVar != null) {
                        ln1.f0(v1Var.Q0(), null, null, new e0((Object) lglVar, (Object) q1gVar, continuation, (byte) 1), 3);
                    }
                    v1Var.D = q1gVar;
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q1g q1gVar2 = v1Var.D;
                if (q1gVar2 != null) {
                    r1g r1gVar = new r1g(q1gVar2);
                    lgl lglVar2 = v1Var.r;
                    if (lglVar2 != null) {
                        ln1.f0(v1Var.Q0(), null, null, new e0((Object) lglVar2, (Object) r1gVar, continuation, (byte) 2), 3);
                    }
                    v1Var.D = null;
                }
                break;
        }
        return Unit.a;
    }
}
