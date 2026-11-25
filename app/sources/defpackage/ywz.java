package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ywz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ n500 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ywz(byte b, n500 n500Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = n500Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        n500 n500Var = this.j;
        switch (b) {
            case 0:
                return new ywz((byte) 0, n500Var, continuation);
            case 1:
                return new ywz((byte) 1, n500Var, continuation);
            case 2:
                return new ywz((byte) 2, n500Var, continuation);
            case 3:
                return new ywz((byte) 3, n500Var, continuation);
            case 4:
                return new ywz((byte) 4, n500Var, continuation);
            case 5:
                return new ywz((byte) 5, n500Var, continuation);
            case 6:
                return new ywz((byte) 6, n500Var, continuation);
            case 7:
                return new ywz((byte) 7, n500Var, continuation);
            default:
                return new ywz((byte) 8, n500Var, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ywz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ywz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ywz) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((ywz) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ywz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ywz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ywz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ywz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ywz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        n500 n500Var = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA = n500Var.e.a(this);
                    if (objA != vo6.COROUTINE_SUSPENDED) {
                        objA = Unit.a;
                    }
                    if (objA == vo6Var) {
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
                    this.i = true;
                    cwz cwzVar = n500Var.e;
                    cwzVar.c = true;
                    Object objA2 = cwzVar.a(this);
                    if (objA2 != vo6.COROUTINE_SUSPENDED) {
                        objA2 = Unit.a;
                    }
                    if (objA2 == vo6Var2) {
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
                    r53 r53Var = n500Var.t;
                    this.i = true;
                    Object objI = r53Var.a.i(pqf.h, this);
                    if (objI != vo6Var3) {
                        objI = Unit.a;
                    }
                    if (objI == vo6Var3) {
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
                    dz2 dz2Var = n500Var.u;
                    this.i = true;
                    Object objI2 = dz2Var.b.i(az2.h, this);
                    if (objI2 != vo6Var4) {
                        objI2 = Unit.a;
                    }
                    if (objI2 == vo6Var4) {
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
                    ycd ycdVarV = j740.v(new atu(n500Var.O, (byte) 9));
                    f400 f400Var = new f400(n500Var, null);
                    this.i = true;
                    if (uq50.r(ycdVarV, f400Var, this) == vo6Var5) {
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
                    yif yifVar = n500Var.p;
                    ofe ofeVar = ofe.b;
                    this.i = true;
                    obj = ((zif) yifVar).b(ofeVar, this);
                    if (obj == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                dl20 dl20Var = n500Var.c;
                byte b2 = 29;
                if (zBooleanValue) {
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    d300 d300Var = d300.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(d300Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, d300Var, continuation, b2), 3);
                } else {
                    dl20Var.getClass();
                    qxa qxaVar2 = dl20Var.c;
                    k300 k300Var = k300.a;
                    if (qxaVar2 != null) {
                        ((p8b) qxaVar2).b(k300Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, k300Var, continuation, b2), 3);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    this.i = true;
                    if (n500Var.e.a(this) == vo6Var7) {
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
                    zct zctVar = n500Var.z;
                    this.i = true;
                    if (zctVar.invoke(ko0.Unknown, this) == vo6Var8) {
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
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    vpn vpnVar = n500Var.O;
                    this.i = true;
                    obj = cn3.M(vpnVar, this);
                    if (obj == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                t60 t60Var = (t60) obj;
                n500Var.k.a.b(new bzz(t60Var.f.b, t60Var.l.a.e));
                return Unit.a;
        }
    }
}
