package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xd6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ re6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xd6(re6 re6Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = re6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        re6 re6Var = this.j;
        switch (b) {
            case 0:
                return new xd6(re6Var, continuation, (byte) 0);
            case 1:
                return new xd6(re6Var, continuation, (byte) 1);
            case 2:
                return new xd6(re6Var, continuation, (byte) 2);
            case 3:
                return new xd6(re6Var, continuation, (byte) 3);
            case 4:
                return new xd6(re6Var, continuation, (byte) 4);
            case 5:
                return new xd6(re6Var, continuation, (byte) 5);
            case 6:
                return new xd6(re6Var, continuation, (byte) 6);
            case 7:
                return new xd6(re6Var, continuation, (byte) 7);
            default:
                return new xd6(re6Var, continuation, (byte) 8);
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
        }
        return ((xd6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object value;
        byte b = this.h;
        re6 re6Var = this.j;
        byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    qvy qvyVar = re6Var.x;
                    qzi qziVar = re6Var.h;
                    this.i = true;
                    qvyVar.getClass();
                    if (qziVar instanceof kzi) {
                        long j = ((kzi) qziVar).g;
                        if (j != 0) {
                            ((rs00) qvyVar.c).b(j);
                        }
                    }
                    if (Unit.a == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ov9 ov9Var = re6Var.N;
                    this.i = true;
                    Object objH = ov9Var.H(this);
                    if (objH == vo6Var2) {
                        return vo6Var2;
                    }
                    obj2 = objH;
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                ect ectVar = gct.c;
                if (!(obj2 instanceof fct)) {
                    e6x e6xVar = re6Var.H1;
                    z620 z620VarU = re6Var.O.u((c720) obj2);
                    e6xVar.getClass();
                    e6xVar.m(null, z620VarU);
                }
                Throwable thB = gct.b(obj2);
                if (thB != null) {
                    tfj.k(re6Var.L, "ContentListFragmentViewModel", "Failed to load user stats", thB, null, null, 24);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    g830 g830Var = re6Var.G;
                    tee teeVar = tee.b;
                    gb1 gb1Var = new gb1(re6Var, z2 ? 1 : 0, b2);
                    ce6 ce6Var = new ce6(re6Var, null);
                    qd6 qd6Var = new qd6(re6Var, z ? 1 : 0, (byte) 2);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, teeVar, gb1Var, ce6Var, qd6Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                e6x e6xVar2 = re6Var.T;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    if (((lg6) e6xVar2.getValue()).j) {
                        bh10 bh10Var = re6Var.M;
                        this.i = true;
                        bh10Var.getClass();
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        bx8 bx8Var = bx8.s;
                        String string = bh10Var.a.getString(R.string.upload_route_finished);
                        string.getClass();
                        bh10Var.b.a(e3o.v, new b810(bx8Var, string, a810.Info, null, null, SyslogConstants.LOG_ALERT));
                        if (Unit.a == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                    return Unit.a;
                }
                if (!z8) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, lg6.a((lg6) value, null, null, false, false, false, false, null, null, false, 2047)));
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    e1s e1sVar = re6Var.s.e;
                    this.i = true;
                    obj = cn3.M(e1sVar, this);
                    if (obj == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Object obj3 = ((gct) obj).b;
                j020 j020Var = (j020) (obj3 instanceof fct ? null : obj3);
                if (j020Var != null) {
                    ((qhx) re6Var.F1.getValue()).a(new nhx(new kii(j020Var.b())), false);
                    hpr hprVar = re6Var.W;
                    re6Var.j.getClass();
                    hprVar.g(new v4o((byte) 6));
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    ky10 ky10Var = re6Var.r;
                    long j2 = ((kzi) re6Var.h).f;
                    this.i = true;
                    Object objK0 = ln1.K0(ky10Var.a, new c4t(ky10Var, j2, (Continuation) null), this);
                    Object obj4 = objK0;
                    if (objK0 != vo6Var6) {
                        obj4 = Unit.a;
                    }
                    if (obj4 == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    ky10 ky10Var2 = re6Var.r;
                    this.i = true;
                    Object objK1 = ln1.K0(ky10Var2.a, new lhy((Object) ky10Var2, (Continuation) (z3 ? 1 : 0), (byte) 24), this);
                    Object obj5 = objK1;
                    if (objK1 != vo6Var7) {
                        obj5 = Unit.a;
                    }
                    if (obj5 == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    e1s e1sVar2 = re6Var.s.d;
                    fe6 fe6Var = new fe6(re6Var, b2);
                    this.i = true;
                    if (e1sVar2.b.collect(fe6Var, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    x46 x46Var = re6Var.A1;
                    List list = re6Var.I6().b;
                    this.i = true;
                    Object objK2 = ln1.K0((io6) x46Var.e, new zz0((Object) x46Var, (Object) list, (Continuation) (z4 ? 1 : 0), b2), this);
                    Object obj6 = objK2;
                    if (objK2 != vo6Var9) {
                        obj6 = Unit.a;
                    }
                    if (obj6 == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                hpr hprVar2 = re6Var.Y;
                Unit unit = Unit.a;
                hprVar2.g(unit);
                return unit;
        }
    }
}
