package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ddm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ a j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ddm(a aVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = aVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        a aVar = this.j;
        switch (b) {
            case 0:
                return new ddm(aVar, continuation, (byte) 0);
            case 1:
                return new ddm(aVar, continuation, (byte) 1);
            case 2:
                return new ddm(aVar, continuation, (byte) 2);
            case 3:
                return new ddm(aVar, continuation, (byte) 3);
            case 4:
                return new ddm(aVar, continuation, (byte) 4);
            case 5:
                return new ddm(aVar, continuation, (byte) 5);
            case 6:
                return new ddm(aVar, continuation, (byte) 6);
            case 7:
                return new ddm(aVar, continuation, (byte) 7);
            case 8:
                return new ddm(aVar, continuation, (byte) 8);
            case 9:
                return new ddm(aVar, continuation, (byte) 9);
            case 10:
                return new ddm(aVar, continuation, (byte) 10);
            case 11:
                return new ddm(aVar, continuation, (byte) 11);
            case 12:
                return new ddm(aVar, continuation, (byte) 12);
            case 13:
                ddm ddmVar = new ddm(aVar, continuation, HttpConstants.CR);
                ddmVar.i = ((Boolean) obj).booleanValue();
                return ddmVar;
            case 14:
                ddm ddmVar2 = new ddm(aVar, continuation, (byte) 14);
                ddmVar2.i = ((Boolean) obj).booleanValue();
                return ddmVar2;
            case 15:
                ddm ddmVar3 = new ddm(aVar, continuation, (byte) 15);
                ddmVar3.i = ((Boolean) obj).booleanValue();
                return ddmVar3;
            case 16:
                return new ddm(aVar, continuation, (byte) 16);
            case 17:
                return new ddm(aVar, continuation, (byte) 17);
            case 18:
                return new ddm(aVar, continuation, (byte) 18);
            case 19:
                return new ddm(aVar, continuation, (byte) 19);
            case 20:
                ddm ddmVar4 = new ddm(aVar, continuation, (byte) 20);
                ddmVar4.i = ((Boolean) obj).booleanValue();
                return ddmVar4;
            case 21:
                return new ddm(aVar, continuation, (byte) 21);
            case 22:
                return new ddm(aVar, continuation, (byte) 22);
            case 23:
                return new ddm(aVar, continuation, (byte) 23);
            case 24:
                return new ddm(aVar, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ddm(aVar, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ddm(aVar, continuation, (byte) 26);
            default:
                ddm ddmVar5 = new ddm(aVar, continuation, (byte) 27);
                ddmVar5.i = ((Boolean) obj).booleanValue();
                return ddmVar5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ddm) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((ddm) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((ddm) create(bool3, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((ddm) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                return ((ddm) create(bool4, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((ddm) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((ddm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                return ((ddm) create(bool5, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:208:0x03bf  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objT;
        Object objK6;
        Long l;
        b40 map;
        b40 map2;
        Object objD;
        long jQ;
        long jQ2;
        byte b = this.h;
        byte b2 = 12;
        int i = 0;
        byte b3 = 1;
        a aVar = this.j;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e1s e1sVar = ((pom) aVar.X).d;
                    cdm cdmVar = new cdm(aVar, i == true ? (byte) 1 : (byte) 0);
                    this.i = true;
                    if (e1sVar.b.collect(cdmVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ArrayList arrayListR = ((v78) aVar.l).r();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : arrayListR) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        h50 h50VarB = a5i.b((zq20) obj2, i);
                        if (h50VarB != null) {
                            arrayList.add(h50VarB);
                        }
                        i = i2;
                    }
                    this.i = true;
                    if (aVar.h.i5(arrayList, this) == vo6Var2) {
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
                    ycd ycdVarV = j740.v(ued.c(aVar.R1, new k1g((Continuation) (objArr == true ? 1 : 0), (Object) aVar, b2)));
                    cdm cdmVar2 = new cdm(aVar, b3);
                    this.i = true;
                    if (ycdVarV.collect(cdmVar2, this) == vo6Var3) {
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
                    this.i = true;
                    dgh[] dghVarArr = a.q2;
                    if (aVar.S6() == vo6Var4) {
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
                    e9w e9wVar = aVar.S;
                    this.i = true;
                    objA = e9wVar.a(this);
                    if (objA == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                if (((Boolean) objA).booleanValue()) {
                    dgh[] dghVarArr2 = a.q2;
                    aVar.L6(wtm.a);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    anc ancVar = aVar.A1;
                    this.i = true;
                    objT = ancVar.t(this);
                    if (objT == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objT = obj;
                }
                vie vieVar = (vie) objT;
                if (vieVar != null) {
                    dgh[] dghVarArr3 = a.q2;
                    ln1.f0(a930.G(aVar), null, null, new hdm(aVar, vieVar, my0.Map, null), 3);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    i3m i3mVar = aVar.b2;
                    this.i = true;
                    if (i3mVar.j(this) == vo6Var7) {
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
                    i3m i3mVar2 = aVar.b2;
                    this.i = true;
                    if (i3mVar2.g(this) == vo6Var8) {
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
                    this.i = true;
                    dgh[] dghVarArr4 = a.q2;
                    objK6 = aVar.K6(this);
                    if (objK6 == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK6 = obj;
                }
                h40 h40Var = (h40) objK6;
                if (h40Var != null) {
                    Long l2 = new Long(h40Var.a);
                    if (l2.longValue() > 0) {
                        l = l2;
                    } else {
                        l = null;
                    }
                } else {
                    l = null;
                }
                bf20 bf20Var = aVar.U1;
                Long l3 = (bf20Var == null || (map = bf20Var.getMap()) == null) ? null : new Long(map.getLocalId());
                t60 t60Var = (t60) aVar.Q1.b.getValue();
                aVar.L6(new dtm(new MapIdentifier(l, l3, t60Var != null ? new Long(t60Var.f.b) : null, null, 8, null)));
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    bf20 bf20Var2 = aVar.U1;
                    if (bf20Var2 != null && (map2 = bf20Var2.getMap()) != null) {
                        h40 h40VarD = a5i.d(map2);
                        this.i = true;
                        if (aVar.j.c(h40VarD, this) == vo6Var10) {
                            return vo6Var10;
                        }
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    i3m i3mVar3 = aVar.b2;
                    this.i = true;
                    if (i3mVar3.f(this) == vo6Var11) {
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
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    i3m i3mVar4 = aVar.b2;
                    this.i = true;
                    if (i3mVar4.h(this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    i3m i3mVar5 = aVar.b2;
                    Long l4 = aVar.f2;
                    this.i = true;
                    if (i3mVar5.b(l4, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                boolean z14 = this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                aVar.B6(new pzl(z14));
                return Unit.a;
            case 14:
                boolean z15 = this.i;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                aVar.B6(new b0m(z15));
                return Unit.a;
            case 15:
                boolean z16 = this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                aVar.B6(new c0m(z16));
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    i3m i3mVar6 = aVar.b2;
                    this.i = true;
                    if (i3mVar6.a(this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    this.i = true;
                    dgh[] dghVarArr5 = a.q2;
                    if (aVar.S6() == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    g830 g830Var = aVar.T;
                    tee teeVar = tee.b;
                    hp2 hp2Var = new hp2(aVar, (Continuation) null, (byte) 10);
                    gb1 gb1Var = new gb1(aVar, null, (byte) 6);
                    ddm ddmVar = new ddm(aVar, objArr2 == true ? 1 : 0, (byte) 17);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, teeVar, hp2Var, gb1Var, ddmVar, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    zt9 zt9Var = aVar.E1;
                    this.i = true;
                    objD = zt9Var.D(this);
                    if (objD == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objD = obj;
                }
                dez dezVar = (dez) objD;
                sdz stats = dezVar.getStats();
                hz0 hz0Var = aVar.u;
                long distanceTotal = stats != null ? (long) stats.getDistanceTotal() : 0L;
                if (stats != null) {
                    long timeTotal = stats.getTimeTotal();
                    vu9 vu9Var = wu9.c;
                    jQ = wu9.q(timeTotal, cv9.SECONDS);
                } else {
                    jQ = 0;
                }
                if (stats != null) {
                    long timeMoving = stats.getTimeMoving();
                    vu9 vu9Var2 = wu9.c;
                    jQ2 = wu9.q(timeMoving, cv9.SECONDS);
                } else {
                    jQ2 = 0;
                }
                double speedAverage = stats != null ? stats.getSpeedAverage() : 0.0d;
                h40 h40Var2 = dezVar.getB40.PRESENTATION_TYPE_MAP java.lang.String();
                hz0Var.b(new qjm(speedAverage, distanceTotal, new Long(h40Var2 != null ? h40Var2.a : 0L), stats != null ? stats.getSpeedMax() : 0.0d, jQ2, null, jQ));
                return Unit.a;
            case 20:
                boolean z21 = this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z21) {
                    pcz pczVar = aVar.k;
                    eez eezVar = pczVar.W;
                    Object[] objArr6 = (eezVar == eez.PAUSED || eezVar == eez.RECORDING) ? 1 : 0;
                    if (!pczVar.i0 && objArr6 != 0) {
                        tfj.i(aVar.W.a(), "NavigatorFragmentViewModel", "showMapLoadError", null, 12);
                        e6x e6xVar = aVar.g2;
                        Boolean bool = Boolean.TRUE;
                        e6xVar.getClass();
                        e6xVar.m(null, bool);
                        ln1.f0(a930.G(aVar), null, null, new ddm(aVar, objArr3 == true ? 1 : 0, (byte) 24), 3);
                        aVar.k.i0 = true;
                    }
                }
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    ycd ycdVarE = aVar.z.e(aVar.V1);
                    ddm ddmVar2 = new ddm(aVar, objArr4 == true ? 1 : 0, (byte) 20);
                    this.i = true;
                    if (uq50.r(ycdVarE, ddmVar2, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    tnt tntVar = aVar.Z;
                    this.i = true;
                    if (tntVar.r(this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    g2k g2kVar = aVar.G1;
                    qlo qloVar = qlo.NearbyTrailsOverlay;
                    this.i = true;
                    Object objD2 = g2kVar.d(qloVar, false, this);
                    if (objD2 != vo6Var24) {
                        objD2 = Unit.a;
                    }
                    if (objD2 == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(5000L, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                e6x e6xVar2 = aVar.g2;
                Boolean bool2 = Boolean.FALSE;
                e6xVar2.getClass();
                e6xVar2.m(null, bool2);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                spu spuVar = aVar.B;
                ofy ofyVar = aVar.W;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    i3m i3mVar7 = aVar.b2;
                    mm0 mm0VarM6 = aVar.M6();
                    this.i = true;
                    if (i3mVar7.d(mm0VarM6, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                tfj tfjVarA = ofyVar.a();
                spuVar.getClass();
                Integer num = (Integer) spuVar.b.h("entryPoint");
                tfj.i(tfjVarA, "NavigatorFragmentViewModel", "savedStateHandle:ENTRY_POINT: " + (num != null ? mm0.values()[num.intValue()] : null), null, 12);
                tfj tfjVarA2 = ofyVar.a();
                spuVar.getClass();
                tfj.i(tfjVarA2, "NavigatorFragmentViewModel", rr4.j(spuVar.b.h("RECORDER_ACTION"), "savedStateHandle:RECORDER_ACTION: "), null, 12);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    g1s g1sVar = aVar.U.d;
                    ewj ewjVar = new ewj(aVar, objArr5 == true ? 1 : 0, (byte) 28);
                    this.i = true;
                    if (uq50.r(g1sVar, ewjVar, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
            default:
                boolean z28 = this.i;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                aVar.B6(new tzl(Boolean.valueOf(z28)));
                return Unit.a;
        }
    }
}
