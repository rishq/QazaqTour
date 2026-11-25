package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fx1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ky1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx1(ky1 ky1Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ky1Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ky1 ky1Var = this.j;
        switch (b) {
            case 0:
                return new fx1(ky1Var, continuation, (byte) 0);
            case 1:
                return new fx1(ky1Var, continuation, (byte) 1);
            case 2:
                return new fx1(ky1Var, continuation, (byte) 2);
            case 3:
                return new fx1(ky1Var, continuation, (byte) 3);
            case 4:
                return new fx1(ky1Var, continuation, (byte) 4);
            case 5:
                return new fx1(ky1Var, continuation, (byte) 5);
            case 6:
                return new fx1(ky1Var, continuation, (byte) 6);
            case 7:
                return new fx1(ky1Var, continuation, (byte) 7);
            case 8:
                return new fx1(ky1Var, continuation, (byte) 8);
            default:
                return new fx1(ky1Var, continuation, (byte) 9);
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return ((fx1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 0;
        ky1 ky1Var = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    w8b w8bVar = new w8b(new k0(ky1Var.g.a(), (byte) 4), (byte) 3);
                    cx1 cx1Var = new cx1(ky1Var, continuation, b2);
                    this.i = true;
                    if (uq50.r(w8bVar, cx1Var, this) == vo6Var) {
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
                    t23 t23Var = ky1Var.I;
                    gx1 gx1Var = new gx1(ky1Var, b2);
                    this.i = true;
                    Object objCollect = t23Var.collect(new g96(gx1Var, (byte) 4), this);
                    if (objCollect != vo6Var2) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var2) {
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
                    m4w m4wVar = ky1Var.v;
                    this.i = true;
                    if (m4wVar.emit(vw1.a, this) == vo6Var3) {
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
                    t4x t4xVar = ky1.P;
                    g830 g830Var = ky1Var.k;
                    xee xeeVar = xee.b;
                    g830Var.getClass();
                    oh4 oh4VarC = ued.c(j740.v(new nfd(((zif) g830Var.a).a(xeeVar), ky1Var.l.b, new vx1(ky1Var, null))), new v8(continuation, (Object) ky1Var, (byte) 8));
                    jx1 jx1Var = new jx1(ky1Var, b3);
                    this.i = true;
                    if (oh4VarC.collect(jx1Var, this) == vo6Var4) {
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
                    t4x t4xVar2 = ky1.P;
                    ky1Var.B6();
                    m4w m4wVar2 = ky1Var.G;
                    this.i = true;
                    if (m4wVar2.emit(b84.a, this) == vo6Var5) {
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
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    m4w m4wVar3 = ky1Var.M;
                    this.i = true;
                    if (m4wVar3.emit(ry1.a, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    m4w m4wVar4 = ky1Var.v;
                    this.i = true;
                    if (m4wVar4.emit(xw1.a, this) == vo6Var7) {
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
                    m4w m4wVar5 = ky1Var.G;
                    this.i = true;
                    if (m4wVar5.emit(z74.a, this) == vo6Var8) {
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
                    m4w m4wVar6 = ky1Var.M;
                    this.i = true;
                    if (m4wVar6.emit(sy1.a, this) == vo6Var9) {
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
            default:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    m4w m4wVar7 = ky1Var.v;
                    this.i = true;
                    if (m4wVar7.emit(ww1.a, this) == vo6Var10) {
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
