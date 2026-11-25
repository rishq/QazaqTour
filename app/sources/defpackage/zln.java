package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zln extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ emn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zln(emn emnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = emnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        emn emnVar = this.j;
        switch (b) {
            case 0:
                return new zln(emnVar, continuation, (byte) 0);
            case 1:
                return new zln(emnVar, continuation, (byte) 1);
            case 2:
                return new zln(emnVar, continuation, (byte) 2);
            case 3:
                zln zlnVar = new zln(emnVar, continuation, (byte) 3);
                zlnVar.i = ((Boolean) obj).booleanValue();
                return zlnVar;
            case 4:
                return new zln(emnVar, continuation, (byte) 4);
            case 5:
                zln zlnVar2 = new zln(emnVar, continuation, (byte) 5);
                zlnVar2.i = ((Boolean) obj).booleanValue();
                return zlnVar2;
            case 6:
                return new zln(emnVar, continuation, (byte) 6);
            case 7:
                return new zln(emnVar, continuation, (byte) 7);
            case 8:
                return new zln(emnVar, continuation, (byte) 8);
            default:
                return new zln(emnVar, continuation, (byte) 9);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((zln) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((zln) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((zln) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        byte b = this.h;
        byte b2 = 3;
        emn emnVar = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    m4w m4wVar = emnVar.F;
                    this.i = true;
                    if (m4wVar.emit(oln.a, this) == vo6Var) {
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
                    nfd nfdVar = new nfd(oo3.s(emnVar.x.c), mwr.F(((jnn) emnVar.g).c.a, false, new String[]{"table_observation"}, new tt7((byte) 27)), cmn.b);
                    dmn dmnVar = new dmn(emnVar, continuation, (byte) 0);
                    this.i = true;
                    if (uq50.r(nfdVar, dmnVar, this) == vo6Var2) {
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
                    tnt tntVar = emnVar.p;
                    g830 g830Var = (g830) tntVar.b;
                    ife ifeVar = ife.b;
                    g830Var.getClass();
                    t23 t23VarG0 = ut3.g0(((zif) g830Var.a).a(ifeVar), ((ynn) tntVar.d).b, ((fvn) tntVar.c).b, new ja0(4, continuation, (byte) 8));
                    unm unmVar = emnVar.m;
                    g830 g830Var2 = (g830) unmVar.c;
                    g830Var2.getClass();
                    t23 t23VarG1 = ut3.g0(t23VarG0, new nfd(((zif) g830Var2.a).a(ifeVar), ((ynn) unmVar.d).b, new x00(b2, continuation, (byte) 14)), emnVar.E, new yn7(emnVar, continuation, b3));
                    dmn dmnVar2 = new dmn(emnVar, continuation, b3);
                    this.i = true;
                    if (uq50.r(t23VarG1, dmnVar2, this) == vo6Var3) {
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
            case 3:
                boolean z4 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = emnVar.C;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, fmn.a((fmn) value, null, false, null, null, false, z4, false, false, null, 7935)));
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    ycd ycdVar = emnVar.f.b;
                    zln zlnVar = new zln(emnVar, continuation, b2);
                    this.i = true;
                    if (uq50.r(ycdVar, zlnVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                boolean z6 = this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = emnVar.C;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, fmn.a((fmn) value2, null, false, null, null, false, false, false, z6, null, 7167)));
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    ycd ycdVar2 = ((pqn) emnVar.n.c).b;
                    zln zlnVar2 = new zln(emnVar, continuation, (byte) 5);
                    this.i = true;
                    if (uq50.r(ycdVar2, zlnVar2, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    g1s g1sVarS = oo3.s(emnVar.o.a);
                    dmn dmnVar3 = new dmn(emnVar, continuation, (byte) 2);
                    this.i = true;
                    if (uq50.r(g1sVarS, dmnVar3, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    g1s g1sVarS2 = oo3.s(emnVar.x.c);
                    dmn dmnVar4 = new dmn(emnVar, continuation, b2);
                    this.i = true;
                    if (uq50.r(g1sVarS2, dmnVar4, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
            default:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    m4w m4wVar2 = emnVar.F;
                    this.i = true;
                    if (m4wVar2.emit(rln.a, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
