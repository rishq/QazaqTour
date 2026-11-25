package defpackage;

import com.amplitude.core.platform.plugins.AmplitudeDestination;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ra0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra0(boolean z, vmd vmdVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 11;
        this.i = z;
        this.j = vmdVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = 2;
        switch (this.h) {
            case 0:
                return new ra0(this.j, continuation, (byte) 0);
            case 1:
                return new ra0(this.j, continuation, (byte) 1);
            case 2:
                return new ra0((n72) this.j, continuation, b);
            case 3:
                ra0 ra0Var = new ra0(b, continuation);
                ra0Var.j = obj;
                return ra0Var;
            case 4:
                return new ra0(this.j, continuation, (byte) 4);
            case 5:
                return new ra0(this.j, continuation, (byte) 5);
            case 6:
                return new ra0(this.j, continuation, (byte) 6);
            case 7:
                return new ra0(this.j, continuation, (byte) 7);
            case 8:
                return new ra0(this.j, continuation, (byte) 8);
            case 9:
                return new ra0(this.j, continuation, (byte) 9);
            case 10:
                return new ra0(this.j, continuation, (byte) 10);
            case 11:
                return new ra0(this.i, (vmd) this.j, continuation);
            case 12:
                return new ra0(this.j, continuation, (byte) 12);
            case 13:
                return new ra0((ztv) this.j, continuation, HttpConstants.CR);
            case 14:
                return new ra0(this.j, continuation, (byte) 14);
            case 15:
                return new ra0(this.j, continuation, (byte) 15);
            case 16:
                ra0 ra0Var2 = new ra0(this.j, continuation, (byte) 16);
                ra0Var2.i = ((Boolean) obj).booleanValue();
                return ra0Var2;
            default:
                return new ra0(this.j, continuation, (byte) 17);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ra0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ra0) create((gti) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((ra0) create((zs00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ra0) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ra0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objX;
        Object value;
        Object objK0;
        Object value2;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        Continuation continuation = null;
        switch (this.h) {
            case 0:
                va0 va0Var = (va0) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    et8 et8Var = va0Var.l;
                    this.i = true;
                    if (et8Var.s(this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                va0Var.g.f(qa0.i);
                return Unit.a;
            case 1:
                AmplitudeDestination amplitudeDestination = (AmplitudeDestination) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    hag hagVar = amplitudeDestination.g;
                    if (hagVar == null) {
                        Intrinsics.l("identifyInterceptor");
                        throw null;
                    }
                    this.i = true;
                    if (hagVar.f(this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                iya iyaVar = amplitudeDestination.f;
                if (iyaVar != null) {
                    iyaVar.g.mo44trySendJP2dKIU(new ab30(bb30.FLUSH, null));
                    return Unit.a;
                }
                Intrinsics.l("pipeline");
                throw null;
            case 2:
                n72 n72Var = (n72) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    oh4 oh4VarA = ued.a(ut3.N0(new u8(n72Var, (byte) 23)), new yu1(n72Var, continuation, HttpConstants.CR));
                    gx1 gx1Var = new gx1(n72Var, b3);
                    this.i = true;
                    if (oh4VarA.collect(gx1Var, this) == vo6Var3) {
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
                add addVar = (add) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(vc5.a, this) == vo6Var4) {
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
                    ycd ycdVar = (ycd) this.j;
                    this.i = true;
                    if (uq50.q(ycdVar, this) == vo6Var5) {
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
                i2h i2hVar = (i2h) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    e1s e1sVar = (e1s) i2hVar.c.c.d;
                    oa0 oa0Var = new oa0(i2hVar, continuation, (byte) 19);
                    this.i = true;
                    Object objCollect = e1sVar.b.collect(new s23(j6n.b, oa0Var, (byte) 5), this);
                    if (objCollect != vo6Var6) {
                        objCollect = Unit.a;
                    }
                    if (objCollect != vo6Var6) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var6) {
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
                    e6x e6xVar = ((dti) this.j).e;
                    this.i = true;
                    e6xVar.l(null);
                    if (Unit.a == vo6Var7) {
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
                yti ytiVar = (yti) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    gv6 gv6Var = new gv6(new gv6(new nfd(j740.v(new wti(new ced(ytiVar.a.g(), new ya0((Object) ytiVar, continuation, (byte) 7), (byte) 2), (byte) 0)), j740.v(new w8b(ytiVar.d.u(), (byte) 4)), new nti(3, continuation, b)), (byte) 3), (byte) 4);
                    oa0 oa0Var2 = new oa0(ytiVar, continuation, (byte) 20);
                    this.i = true;
                    if (uq50.r(gv6Var, oa0Var2, this) == vo6Var8) {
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
                gxj gxjVar = (gxj) this.j;
                e6x e6xVar2 = gxjVar.I;
                g7 g7Var = gxjVar.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    y.a("MapDisplayFragmentViewModel", "integrationComplete");
                    if (((jrj) ((g1s) g7Var.f).b.getValue()).k instanceof z34) {
                        gxj.H6(gxjVar, gxjVar.P6((jrj) ((g1s) g7Var.f).b.getValue()), false, 2);
                    }
                    n4k n4kVar = ((hxj) e6xVar2.getValue()).c;
                    n4k n4kVar2 = n4k.INTEGRATED;
                    if (n4kVar != n4kVar2) {
                        hxj hxjVarA = hxj.a((hxj) e6xVar2.getValue(), false, null, n4kVar2, null, null, null, false, false, null, 2043);
                        this.i = true;
                        e6xVar2.getClass();
                        e6xVar2.m(null, hxjVarA);
                        if (Unit.a == vo6Var9) {
                            return vo6Var9;
                        }
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                gxjVar.F6(false);
                return Unit.a;
            case 9:
                zpk zpkVar = (zpk) this.j;
                b6x b6xVar = zpkVar.d;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                try {
                    if (!z10) {
                        hzg.W(obj);
                        zt9 zt9Var = zpkVar.e;
                        this.i = true;
                        objX = zt9Var.x(this);
                        if (objX == vo6Var10) {
                            return vo6Var10;
                        }
                    } else {
                        if (!z10) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objX = obj;
                    }
                    boolean zBooleanValue = ((Boolean) objX).booleanValue();
                    b6xVar.getClass();
                    e6x e6xVar3 = b6xVar.c;
                    do {
                        value = e6xVar3.getValue();
                        zpkVar.g.getClass();
                        break;
                    } while (!e6xVar3.k(value, ysk.c((xsk) b6xVar.d.b.getValue(), zBooleanValue, !zBooleanValue)));
                } catch (Exception e) {
                    y.c("MediaFragmentViewModel", "Error fetching requiresGdprConsent: " + e, true);
                }
                return Unit.a;
            case 10:
                i0o i0oVar = (i0o) this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    oh4 oh4VarC = ued.c(j740.v(new ycn(i0oVar.d.t(), (byte) 4)), new e0o(new zks(), new zks(), i0oVar, null, (byte) 0));
                    vkm vkmVar = new vkm(i0oVar, (byte) 6);
                    this.i = true;
                    if (oh4VarC.collect(vkmVar, this) == vo6Var11) {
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
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i) {
                    vmd.a((vmd) this.j);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    s39 s39Var = (s39) ((z930) this.j).c;
                    this.i = true;
                    objK0 = ln1.K0((io6) s39Var.d, new rv6(s39Var, continuation, b2), this);
                    if (objK0 == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                String str = (String) objK0;
                try {
                    r01.b = str;
                    r01.a.b("installation_id", str);
                    break;
                } catch (Exception e2) {
                    y.b("AnalyticsUtil", "Error setting custom dimensions", e2);
                }
                d6e.C("set analytics installationId: ", str, "SetInstallationIdForAnalytics");
                return Unit.a;
            case 13:
                ztv ztvVar = (ztv) this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(p45.G(c0s.a(ztvVar.a), ztvVar.e));
                    ytv ytvVar = new ytv(ztvVar, null);
                    this.i = true;
                    if (uq50.r(ycdVarV, ytvVar, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    m47 m47Var = (m47) this.j;
                    this.i = true;
                    if (m47Var.a(this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    e6x e6xVar4 = ((q810) this.j).c;
                    this.i = true;
                    e6xVar4.l(null);
                    if (Unit.a == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                boolean z16 = this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z16) {
                    tr10 tr10Var = (tr10) this.j;
                    y.e("UserConnectionsCache", "Purging connections cache");
                    e6x e6xVar5 = tr10Var.c;
                    do {
                        value2 = e6xVar5.getValue();
                    } while (!e6xVar5.k(value2, xr10.c));
                }
                return Unit.a;
            default:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (z17) {
                    if (z17) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ycd ycdVarJ = ((m930) this.j).j();
                this.i = true;
                Object objM = cn3.M(ycdVarJ, this);
                return objM == vo6Var18 ? vo6Var18 : objM;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra0(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra0(int i, Continuation continuation) {
        super(i, continuation);
        this.h = (byte) 3;
    }
}
