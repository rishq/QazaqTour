package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class okz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ qkz j;
    public final /* synthetic */ vjz k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ okz(qkz qkzVar, vjz vjzVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = qkzVar;
        this.k = vjzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        vjz vjzVar = this.k;
        qkz qkzVar = this.j;
        switch (b) {
            case 0:
                return new okz(qkzVar, vjzVar, continuation, (byte) 0);
            default:
                return new okz(qkzVar, vjzVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((okz) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((okz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        qkz qkzVar = this.j;
        vjz vjzVar = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    akz akzVar = qkzVar.c;
                    qlo qloVar = vjzVar.a;
                    this.i = true;
                    if (akzVar.a(qloVar, this) == vo6Var) {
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
                    ((fko) qkzVar.k).a.l(qkzVar.B6(((Number) qkzVar.o.getValue()).intValue(), (Long) qkzVar.m.getValue()));
                    g830 g830Var = qkzVar.i;
                    mee meeVar = mee.b;
                    f4k f4kVar = new f4k(qkzVar, vjzVar, (Continuation) null, (byte) 19);
                    nkz nkzVar = new nkz((byte) 1, qkzVar, null);
                    okz okzVar = new okz(qkzVar, vjzVar, continuation, (byte) 0);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, meeVar, f4kVar, nkzVar, okzVar, this) == vo6Var2) {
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
