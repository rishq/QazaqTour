package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.time.Clock;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o0c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ q3c j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0c(q3c q3cVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = q3cVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        q3c q3cVar = this.j;
        switch (b) {
            case 0:
                return new o0c(q3cVar, continuation, (byte) 0);
            case 1:
                return new o0c(q3cVar, continuation, (byte) 1);
            case 2:
                return new o0c(q3cVar, continuation, (byte) 2);
            case 3:
                return new o0c(q3cVar, continuation, (byte) 3);
            case 4:
                return new o0c(q3cVar, continuation, (byte) 4);
            case 5:
                return new o0c(q3cVar, continuation, (byte) 5);
            case 6:
                return new o0c(q3cVar, continuation, (byte) 6);
            case 7:
                return new o0c(q3cVar, continuation, (byte) 7);
            case 8:
                return new o0c(q3cVar, continuation, (byte) 8);
            case 9:
                return new o0c(q3cVar, continuation, (byte) 9);
            case 10:
                return new o0c(q3cVar, continuation, (byte) 10);
            case 11:
                o0c o0cVar = new o0c(q3cVar, continuation, (byte) 11);
                o0cVar.i = ((Boolean) obj).booleanValue();
                return o0cVar;
            case 12:
                return new o0c(q3cVar, continuation, (byte) 12);
            case 13:
                return new o0c(q3cVar, continuation, HttpConstants.CR);
            case 14:
                return new o0c(q3cVar, continuation, (byte) 14);
            case 15:
                return new o0c(q3cVar, continuation, (byte) 15);
            case 16:
                return new o0c(q3cVar, continuation, (byte) 16);
            case 17:
                return new o0c(q3cVar, continuation, (byte) 17);
            case 18:
                o0c o0cVar2 = new o0c(q3cVar, continuation, (byte) 18);
                o0cVar2.i = ((Boolean) obj).booleanValue();
                return o0cVar2;
            case 19:
                return new o0c(q3cVar, continuation, (byte) 19);
            case 20:
                return new o0c(q3cVar, continuation, (byte) 20);
            case 21:
                return new o0c(q3cVar, continuation, (byte) 21);
            case 22:
                return new o0c(q3cVar, continuation, (byte) 22);
            case 23:
                return new o0c(q3cVar, continuation, (byte) 23);
            case 24:
                return new o0c(q3cVar, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new o0c(q3cVar, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new o0c(q3cVar, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new o0c(q3cVar, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new o0c(q3cVar, continuation, (byte) 28);
            default:
                return new o0c(q3cVar, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((o0c) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((o0c) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((o0c) create(bool3, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((o0c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        f0c f0cVar = f0c.a;
        a0c a0cVar = a0c.a;
        i0c i0cVar = i0c.a;
        byte b2 = 3;
        b0c b0cVar = b0c.a;
        int i = 0;
        Object[] objArr = 0;
        byte b3 = 2;
        q3c q3cVar = this.j;
        byte b4 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                ene eneVar = q3cVar.N;
                aq8 aq8Var = q3cVar.A2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (aq8Var.a()) {
                        return Unit.a;
                    }
                    lxm lxmVarA = eneVar.a();
                    lxmVarA.getClass();
                    boolean z2 = lxmVarA instanceof kxm;
                    boolean zT = c.t(eneVar.a.h(), "T-Mobile", true);
                    q3cVar.d.I4(new v81(q3cVar, z2, zT, b3));
                    if (z2) {
                        q3cVar.n.b(new chu(zT ? qj0.Tmobile : qj0.Generic));
                        long jMillis = Clock.systemDefaultZone().millis();
                        this.i = true;
                        if (aq8Var.b(jMillis, this) == vo6Var) {
                            return vo6Var;
                        }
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
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + b0cVar);
                    sm3 sm3Var = q3cVar.N1;
                    this.i = true;
                    if (sm3Var.send(b0cVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    StringBuilder sb = new StringBuilder("Sending ");
                    mzb mzbVar = mzb.a;
                    sb.append(mzbVar);
                    y.a("ExploreViewModel", sb.toString());
                    sm3 sm3Var2 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var2.send(mzbVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + i0cVar);
                    sm3 sm3Var3 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var3.send(i0cVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    qzb qzbVar = new qzb(new vfb(true));
                    y.a("ExploreViewModel", "Sending " + qzbVar);
                    sm3 sm3Var4 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var4.send(qzbVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + i0cVar);
                    sm3 sm3Var5 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var5.send(i0cVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + a0cVar);
                    sm3 sm3Var6 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var6.send(a0cVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.i = true;
                    int i2 = q3c.V2;
                    ArrayList arrayListR = ((v78) q3cVar.i1).r();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : arrayListR) {
                        int i3 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        h50 h50VarB = a5i.b((zq20) obj2, i);
                        if (h50VarB != null) {
                            arrayList.add(h50VarB);
                        }
                        i = i3;
                    }
                    Object objI5 = q3cVar.g.i5(arrayList, this);
                    if (objI5 != vo6.COROUTINE_SUSPENDED) {
                        objI5 = Unit.a;
                    }
                    if (objI5 == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + f0cVar);
                    sm3 sm3Var7 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var7.send(f0cVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    m4w m4wVar = (m4w) q3cVar.h.e;
                    h1c h1cVar = new h1c(q3cVar, (byte) 0);
                    this.i = true;
                    if (m4w.m(m4wVar, h1cVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    g1s g1sVar = q3cVar.p.b;
                    h1c h1cVar2 = new h1c(q3cVar, (byte) 1);
                    this.i = true;
                    if (g1sVar.b.collect(h1cVar2, this) == vo6Var11) {
                        return vo6Var11;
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
            case 11:
                boolean z13 = this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q3cVar.d.I4(new n0c(q3cVar, z13, (byte) 2));
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    ycd ycdVar = q3cVar.M2;
                    o0c o0cVar = new o0c(q3cVar, continuation, (byte) 11);
                    this.i = true;
                    if (uq50.r(ycdVar, o0cVar, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    nw3 nw3VarI = cn1.i(q3cVar.m.a());
                    h1c h1cVar3 = new h1c(q3cVar, (byte) 2);
                    this.i = true;
                    if (nw3VarI.collect(h1cVar3, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    tab tabVar = q3cVar.B;
                    nfd nfdVar = new nfd((e6x) tabVar.c, ((ybp) tabVar.b).c(), new mse(3, null, (byte) 0));
                    i1c i1cVar = new i1c(q3cVar, continuation, b3);
                    this.i = true;
                    if (uq50.r(nfdVar, i1cVar, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    this.i = true;
                    if (q3cVar.i.a(this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    q3c q3cVar2 = this.j;
                    ycd ycdVarV = j740.v(new ucb(j740.w(new ced(new w8b(q3cVar2.W1, (byte) 3), new y61(2, q3cVar2, q3c.class, "recenterMapForFilterIfAppropriate", "recenterMapForFilterIfAppropriate(Lcom/alltrails/model/filter/Filter;)V", 4, (byte) 8), (byte) 2), new rjb((byte) 15), j740.g), q3cVar2, (byte) 4));
                    i1c i1cVar2 = new i1c(q3cVar2, continuation, b2);
                    this.i = true;
                    if (uq50.r(ycdVarV, i1cVar2, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    x930 x930Var = q3cVar.o;
                    els elsVar = new els();
                    els elsVar2 = new els();
                    els elsVar3 = new els();
                    zks zksVar = new zks();
                    t23 t23Var = new t23(new gv6(new h96(((iek) x930Var.e).a, (byte) 2), (byte) 0), x930Var, (byte) 1);
                    nw3 nw3VarI2 = cn1.i(((dab) ((tbb) x930Var.b)).c());
                    io6 io6Var = (io6) x930Var.a;
                    qv6 qv6Var = new qv6(new t23(ut3.f0(t23Var, p45.G(nw3VarI2, io6Var), new ced(c0s.a(((a4y) x930Var.c).h), new ra0(b3, continuation)), ((nvb) x930Var.i).b, new f85(5, continuation, b4)), x930Var, (byte) 2), elsVar3, elsVar, x930Var, elsVar2, zksVar);
                    qs qsVar = new qs(x930Var, zksVar, continuation, HttpConstants.CR);
                    int i4 = ued.a;
                    nfd nfdVar2 = new nfd(o41.t(p45.G(new xdd(new ced(j740.v(new w8b(new t23(qv6Var, qsVar, (byte) 3), (byte) 2)), new rv6(x930Var, continuation, objArr == true ? 1 : 0)), new sv6(x930Var, null), (byte) 0), io6Var), 100L), c0s.a(((a4y) q3cVar.P1.getValue()).h), u1c.b);
                    v1c v1cVar = new v1c(q3cVar, null);
                    this.i = true;
                    if (uq50.r(nfdVar2, v1cVar, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                boolean z20 = this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q3cVar.d.I4(new n0c(q3cVar, z20, (byte) 4));
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + b0cVar);
                    sm3 sm3Var8 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var8.send(b0cVar, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + b0cVar);
                    sm3 sm3Var9 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var9.send(b0cVar, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + b0cVar);
                    sm3 sm3Var10 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var10.send(b0cVar, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + f0cVar);
                    sm3 sm3Var11 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var11.send(f0cVar, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    StringBuilder sb2 = new StringBuilder("Sending ");
                    g0c g0cVar = g0c.a;
                    sb2.append(g0cVar);
                    y.a("ExploreViewModel", sb2.toString());
                    sm3 sm3Var12 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var12.send(g0cVar, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    StringBuilder sb3 = new StringBuilder("Sending ");
                    e0c e0cVar = e0c.a;
                    sb3.append(e0cVar);
                    y.a("ExploreViewModel", sb3.toString());
                    sm3 sm3Var13 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var13.send(e0cVar, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + i0cVar);
                    sm3 sm3Var14 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var14.send(i0cVar, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    qzb qzbVar2 = new qzb(new vfb(false));
                    y.a("ExploreViewModel", "Sending " + qzbVar2);
                    sm3 sm3Var15 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var15.send(qzbVar2, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + b0cVar);
                    sm3 sm3Var16 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var16.send(b0cVar, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + a0cVar);
                    sm3 sm3Var17 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var17.send(a0cVar, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    y.a("ExploreViewModel", "Sending " + b0cVar);
                    sm3 sm3Var18 = q3cVar.N1;
                    this.i = true;
                    if (sm3Var18.send(b0cVar, this) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
