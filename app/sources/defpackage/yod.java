package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yod extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ cpd l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yod(Continuation continuation, cpd cpdVar, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = cpdVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        cpd cpdVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                yod yodVar = new yod(continuation, cpdVar, (byte) 0);
                yodVar.j = addVar;
                yodVar.k = obj2;
                return yodVar.invokeSuspend(Unit.a);
            default:
                yod yodVar2 = new yod(continuation, cpdVar, (byte) 1);
                yodVar2.j = addVar;
                yodVar2.k = obj2;
                return yodVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        cpd cpdVar = this.l;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    long jLongValue = ((Number) obj2).longValue();
                    e6x e6xVar = cpdVar.j;
                    aw4 aw4Var = new aw4(cpdVar.c.a, jLongValue, (byte) 1);
                    e6xVar.getClass();
                    ycd[] ycdVarArr = {e6xVar, aw4Var};
                    int i = ued.a;
                    hh4 hh4VarB = ued.b(w52.r(ycdVarArr));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, hh4VarB, this) == vo6Var) {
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
                add addVar2 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    long jLongValue2 = ((Number) obj3).longValue();
                    ba20 ba20Var = cpdVar.e;
                    oh4 oh4VarC = ued.c(p45.G(cn1.i(ba20Var.c0(jLongValue2)), ba20Var.D), new vod(null, cpdVar, jLongValue2));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, oh4VarC, this) == vo6Var2) {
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
