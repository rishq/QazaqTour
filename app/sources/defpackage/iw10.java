package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iw10 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ jx10 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw10(byte b, jx10 jx10Var, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = jx10Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        jx10 jx10Var = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                iw10 iw10Var = new iw10((byte) 0, jx10Var, continuation);
                iw10Var.j = addVar;
                iw10Var.k = obj2;
                return iw10Var.invokeSuspend(Unit.a);
            case 1:
                iw10 iw10Var2 = new iw10((byte) 1, jx10Var, continuation);
                iw10Var2.j = addVar;
                iw10Var2.k = obj2;
                return iw10Var2.invokeSuspend(Unit.a);
            case 2:
                iw10 iw10Var3 = new iw10((byte) 2, jx10Var, continuation);
                iw10Var3.j = addVar;
                iw10Var3.k = obj2;
                return iw10Var3.invokeSuspend(Unit.a);
            default:
                iw10 iw10Var4 = new iw10((byte) 3, jx10Var, continuation);
                iw10Var4.j = addVar;
                iw10Var4.k = obj2;
                return iw10Var4.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        jx10 jx10Var = this.l;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ((Number) obj2).intValue();
                    cdo cdoVar = jx10Var.f;
                    Object objL = cdoVar.a.getMutualConnections(jx10Var.j).l(cdoVar.f);
                    hh4 hh4VarA = c0s.a(objL instanceof l5e ? ((l5e) objL).a() : new ngd(objL, (byte) 2));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, hh4VarA, this) == vo6Var) {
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
                add addVar2 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((Number) obj3).intValue();
                    ycd ycdVarJ = jx10Var.o.J(jx10Var.j);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, ycdVarJ, this) == vo6Var2) {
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
                add addVar3 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ((Number) obj4).intValue();
                    ycd ycdVarA = jx10Var.f.a(jx10Var.j);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, ycdVarA, this) == vo6Var3) {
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
                add addVar4 = this.j;
                Object obj5 = this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ((Number) obj5).longValue();
                    ycd ycdVarJ2 = jx10Var.o.J(jx10Var.j);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar4, ycdVarJ2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
