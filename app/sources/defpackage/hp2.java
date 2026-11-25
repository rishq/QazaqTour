package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.ui.parks.b;
import io.netty.handler.codec.http.HttpConstants;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hp2 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp2(boolean z, n500 n500Var, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 19;
        this.i = z;
        this.j = n500Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.j;
        switch (b) {
            case 0:
                return new hp2(obj, continuation, (byte) 0);
            case 1:
                return new hp2(obj, continuation, (byte) 1);
            case 2:
                return new hp2(obj, continuation, (byte) 2);
            case 3:
                return new hp2(obj, continuation, (byte) 3);
            case 4:
                return new hp2(obj, continuation, (byte) 4);
            case 5:
                return new hp2(obj, continuation, (byte) 5);
            case 6:
                return new hp2(obj, continuation, (byte) 6);
            case 7:
                return new hp2(obj, continuation, (byte) 7);
            case 8:
                return new hp2(obj, continuation, (byte) 8);
            case 9:
                return new hp2(obj, continuation, (byte) 9);
            case 10:
                return new hp2(obj, continuation, (byte) 10);
            case 11:
                return new hp2(obj, continuation, (byte) 11);
            case 12:
                return new hp2(obj, continuation, (byte) 12);
            case 13:
                return new hp2((b) obj, continuation, HttpConstants.CR);
            case 14:
                return new hp2(obj, continuation, (byte) 14);
            case 15:
                return new hp2(obj, continuation, (byte) 15);
            case 16:
                return new hp2(obj, continuation, (byte) 16);
            case 17:
                return new hp2(obj, continuation, (byte) 17);
            case 18:
                return new hp2(obj, continuation, (byte) 18);
            case 19:
                return new hp2(this.i, (n500) obj, continuation);
            case 20:
                return new hp2(obj, continuation, (byte) 20);
            case 21:
                return new hp2(obj, continuation, (byte) 21);
            case 22:
                return new hp2(obj, continuation, (byte) 22);
            default:
                return new hp2(obj, continuation, (byte) 23);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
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
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
        }
        return ((hp2) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        mnc mncVar;
        byte b = this.h;
        Object obj2 = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ip2 ip2Var = (ip2) obj2;
                    this.i = true;
                    Object objCollect = ut3.g0(ip2Var.c.a.a(ggc.TrexNavigatorAutoPause), ip2Var.b.a.b(t4m.d, Boolean.FALSE), ip2Var.e.u(), new gp2(4, null, (byte) 0)).collect(new w8(ip2Var, (byte) 16), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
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
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                bov bovVar = ((jv7) obj2).b;
                this.i = true;
                Object objD = bovVar.d(this);
                return objD == vo6Var2 ? vo6Var2 : objD;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    Object objInvoke = ((u25) obj2).invoke(this);
                    return objInvoke == vo6Var3 ? vo6Var3 : objInvoke;
                }
                if (z3) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vca vcaVar = (vca) ((xs4) obj2).f;
                this.i = true;
                Object objA = vcaVar.a(this);
                return objA == vo6Var4 ? vo6Var4 : objA;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (z5) {
                    if (z5) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                yca ycaVar = (yca) ((pl40) obj2).c;
                this.i = true;
                Object objA2 = ycaVar.a(this);
                return objA2 == vo6Var5 ? vo6Var5 : objA2;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    d2a d2aVar = d2a.f;
                    this.i = true;
                    if (((m2a) obj2).c(d2aVar, this) == vo6Var6) {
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
                if (z7) {
                    if (z7) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                sac sacVar = (sac) obj2;
                wov wovVar = sacVar.a;
                String strB = d6e.B("https://", sacVar.d, "/wmts/overlay/style/fall-foliage");
                this.i = true;
                Object objA3 = wovVar.a(strB, this);
                return objA3 == vo6Var7 ? vo6Var7 : objA3;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (z8) {
                    if (z8) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                aga agaVar = (aga) ((skd) obj2).b;
                this.i = true;
                Object objA4 = agaVar.a(this);
                return objA4 == vo6Var8 ? vo6Var8 : objA4;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (z9) {
                    if (z9) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                h1h h1hVar = (h1h) ((rt60) obj2).b;
                this.i = true;
                Object objA5 = h1hVar.a(this);
                return objA5 == vo6Var9 ? vo6Var9 : objA5;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (z10) {
                    if (z10) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ipv ipvVar = ((xvk) obj2).a;
                this.i = true;
                Object objA6 = ipvVar.a("2026-10-16", this);
                return objA6 == vo6Var10 ? vo6Var10 : objA6;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    this.i = true;
                    dgh[] dghVarArr = a.q2;
                    if (((a) obj2).S6() == vo6Var11) {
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
                if (z12) {
                    if (z12) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                kha khaVar = ((jnn) obj2).a;
                this.i = true;
                Object objA7 = khaVar.a(this);
                return objA7 == vo6Var12 ? vo6Var12 : objA7;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (z13) {
                    if (z13) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vpv vpvVar = (vpv) ((dgn) obj2).c;
                this.i = true;
                Object objB = vpvVar.b(this);
                return objB == vo6Var13 ? vo6Var13 : objB;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    this.i = true;
                    if (((b) obj2).L6(this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (z15) {
                    if (z15) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                npv npvVar = ((dpr) obj2).a;
                this.i = true;
                Object objA8 = npvVar.a(this);
                return objA8 == vo6Var15 ? vo6Var15 : objA8;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (z16) {
                    if (z16) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xda xdaVar = (xda) ((xme) obj2).c;
                this.i = true;
                Object objA9 = xdaVar.a(this);
                return objA9 == vo6Var16 ? vo6Var16 : objA9;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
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
                wfa wfaVar = (wfa) ((phm) obj2).c;
                this.i = true;
                Object objA10 = wfaVar.a(this);
                return objA10 == vo6Var17 ? vo6Var17 : objA10;
            case 17:
                rgv rgvVar = (rgv) obj2;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    Pair pairE = rgvVar.e();
                    if (pairE != null) {
                        vf1 vf1Var = (vf1) pairE.b;
                        long j = ((tny) pairE.c).a;
                        pfq pfqVar = rgvVar.w;
                        if (pfqVar != null) {
                            this.i = true;
                            Object objC = pfqVar.c(vf1Var, j, this);
                            if (objC != vo6Var18) {
                                objC = Unit.a;
                            }
                            if (objC == vo6Var18) {
                                return vo6Var18;
                            }
                        }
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
                    nfw nfwVar = (nfw) obj2;
                    this.i = true;
                    int i = nfw.i;
                    ArrayList arrayList = nfwVar.f.c;
                    hpc hpcVar = (hpc) CollectionsKt.U(arrayList);
                    mnc mncVar2 = nfwVar.g;
                    wic wicVar = mncVar2.i;
                    int size = arrayList.size();
                    long j2 = hpcVar.a;
                    mf0 mf0Var = mf0.Photo;
                    double d = hpcVar.e;
                    String strA = hpcVar.getCreatedAt();
                    long remoteId = hpcVar.d.getRemoteId();
                    long j3 = hpcVar.b;
                    int i2 = nfwVar.e;
                    mf0Var.getClass();
                    wicVar.getClass();
                    wicVar.a.b(new d95(size, String.valueOf(j2), mf0Var, 0L, Double.valueOf(d), strA, String.valueOf(remoteId), String.valueOf(j3), i2));
                    com.alltrails.alltrails.community.service.feed.models.a aVar = nfwVar.h;
                    if ((aVar instanceof com.alltrails.alltrails.community.service.feed.models.a.b ? (com.alltrails.alltrails.community.service.feed.models.a.b) aVar : null) != null) {
                        mncVar = mncVar2;
                        mncVar.i.b(new pc0((Long) null, nfwVar.e, (com.alltrails.alltrails.community.service.feed.models.a.b) aVar, mncVar.p, (of0) null, 49));
                    } else {
                        mncVar = mncVar2;
                    }
                    Object objA11 = mncVar.c.a(0, arrayList, this);
                    if (objA11 != vo6Var19) {
                        objA11 = Unit.a;
                    }
                    if (objA11 == vo6Var19) {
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
                hzg.W(obj);
                boolean z20 = this.i;
                n500 n500Var = (n500) obj2;
                dl20 dl20Var = n500Var.c;
                byte b2 = 29;
                if (z20) {
                    n500Var.F = true;
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    h300 h300Var = h300.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(h300Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, h300Var, continuation, b2), 3);
                } else {
                    dl20Var.getClass();
                    qxa qxaVar2 = dl20Var.c;
                    i300 i300Var = i300.a;
                    if (qxaVar2 != null) {
                        ((p8b) qxaVar2).b(i300Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, i300Var, continuation, b2), 3);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    sm3 sm3Var = ((uw00) obj2).t;
                    this.i = true;
                    if (sm3Var.send(nw00.a, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (z22) {
                    if (z22) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                aw00 aw00Var = ((by00) obj2).a;
                this.i = true;
                Object objA12 = aw00Var.a(this);
                return objA12 == vo6Var22 ? vo6Var22 : objA12;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    sm3 sm3Var2 = ((b020) obj2).t;
                    this.i = true;
                    if (sm3Var2.send(kz10.a, this) == vo6Var23) {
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
            default:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (z24) {
                    if (z24) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ov9 ov9Var = (ov9) obj2;
                v720 v720Var = (v720) ov9Var.c;
                long jP = ((hm2) ov9Var.d).k.p();
                String strH = rr4.h(ZonedDateTime.now().getYear(), "-01-01");
                this.i = true;
                Object objC2 = v720.c(v720Var, jP, strH, this, 4);
                return objC2 == vo6Var24 ? vo6Var24 : objC2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp2(Object obj, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = obj;
    }
}
