package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xvj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ gxj j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xvj(gxj gxjVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = gxjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        gxj gxjVar = this.j;
        switch (b) {
            case 0:
                return new xvj(gxjVar, continuation, (byte) 0);
            case 1:
                return new xvj(gxjVar, continuation, (byte) 1);
            case 2:
                return new xvj(gxjVar, continuation, (byte) 2);
            case 3:
                return new xvj(gxjVar, continuation, (byte) 3);
            case 4:
                return new xvj(gxjVar, continuation, (byte) 4);
            case 5:
                return new xvj(gxjVar, continuation, (byte) 5);
            case 6:
                return new xvj(gxjVar, continuation, (byte) 6);
            case 7:
                return new xvj(gxjVar, continuation, (byte) 7);
            case 8:
                return new xvj(gxjVar, continuation, (byte) 8);
            case 9:
                return new xvj(gxjVar, continuation, (byte) 9);
            default:
                return new xvj(gxjVar, continuation, (byte) 10);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((xvj) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((xvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        gxj gxjVar = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    m4w m4wVar = gxjVar.L;
                    this.i = true;
                    if (m4wVar.emit(kxj.a, this) == vo6Var) {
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
                    m4w m4wVar2 = gxjVar.L;
                    this.i = true;
                    if (m4wVar2.emit(lxj.a, this) == vo6Var2) {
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
                    skd skdVar = gxjVar.v;
                    this.i = true;
                    if (skdVar.B(this) == vo6Var3) {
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    e6x e6xVar = gxjVar.H1;
                    Boolean bool = Boolean.FALSE;
                    this.i = true;
                    e6xVar.getClass();
                    e6xVar.m(null, bool);
                    if (Unit.a == vo6Var4) {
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
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    e6x e6xVar2 = gxjVar.H1;
                    Boolean bool2 = Boolean.FALSE;
                    this.i = true;
                    e6xVar2.getClass();
                    e6xVar2.m(null, bool2);
                    if (Unit.a == vo6Var5) {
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
                g7 g7Var = gxjVar.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    this.i = true;
                    if (g7Var.n(oqj.a) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                jrj jrjVar = (jrj) ((g1s) g7Var.f).b.getValue();
                if (jrjVar.o) {
                    gxjVar.y.setValue(gxjVar, gxj.M1[1], Boolean.valueOf(jrjVar.k instanceof e44));
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    m4w m4wVar3 = gxjVar.L;
                    this.i = true;
                    if (m4wVar3.emit(oxj.a, this) == vo6Var7) {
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
                    g830 g830Var = gxjVar.q;
                    ufe ufeVar = ufe.b;
                    dwj dwjVar = new dwj(gxjVar, continuation, (byte) 0);
                    dwj dwjVar2 = new dwj(gxjVar, continuation, b2);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.i(g830Var, ufeVar, dwjVar, dwjVar2, this) == vo6Var8) {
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
                    m4w m4wVar4 = gxjVar.L;
                    this.i = true;
                    if (m4wVar4.emit(nxj.a, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    n030 n030Var = gxjVar.w;
                    this.i = true;
                    yn10 yn10Var = (yn10) n030Var.b;
                    yn10Var.getClass();
                    Object objE = yn10Var.e(zx2.ShowNextSession.getValue(), this);
                    if (objE != vo6Var10) {
                        objE = Unit.a;
                    }
                    if (objE != vo6Var10) {
                        objE = Unit.a;
                    }
                    if (objE == vo6Var10) {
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
            default:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    g7 g7Var2 = gxjVar.i;
                    y34 y34Var = new y34();
                    this.i = true;
                    if (g7Var2.v(y34Var) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
