package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pa1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa1(g4k g4kVar, Continuation continuation, long j) {
        super(2, continuation);
        this.h = (byte) 18;
        this.k = g4kVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new pa1((ra1) obj2, this.j, continuation, (byte) 0);
            case 1:
                return new pa1((vhi) obj2, this.j, continuation, (byte) 1);
            case 2:
                return new pa1((k64) obj2, this.j, continuation, (byte) 2);
            case 3:
                return new pa1((n640) obj2, this.j, continuation, (byte) 3);
            case 4:
                return new pa1((mq50) obj2, this.j, continuation, (byte) 4);
            case 5:
                return new pa1((re6) obj2, this.j, continuation, (byte) 5);
            case 6:
                return new pa1((yq7) obj2, this.j, continuation, (byte) 6);
            case 7:
                return new pa1((jv7) obj2, this.j, continuation, (byte) 7);
            case 8:
                return new pa1((ftg) obj2, this.j, continuation, (byte) 8);
            case 9:
                return new pa1((o38) obj2, this.j, continuation, (byte) 9);
            case 10:
                return new pa1((fo9) obj2, this.j, continuation, (byte) 10);
            case 11:
                return new pa1((ueb) obj2, this.j, continuation, (byte) 11);
            case 12:
                return new pa1((bfb) obj2, this.j, continuation, (byte) 12);
            case 13:
                return new pa1((x1e) obj2, this.j, continuation, HttpConstants.CR);
            case 14:
                return new pa1((ine) obj2, this.j, continuation, (byte) 14);
            case 15:
                return new pa1((s7f) obj2, this.j, continuation, (byte) 15);
            case 16:
                return new pa1((vif) obj2, this.j, continuation, (byte) 16);
            case 17:
                return new pa1((yti) obj2, this.j, continuation, (byte) 17);
            case 18:
                return new pa1((g4k) obj2, continuation, this.j);
            case 19:
                return new pa1((ydk) obj2, this.j, continuation, (byte) 19);
            case 20:
                return new pa1((zfk) obj2, this.j, continuation, (byte) 20);
            case 21:
                return new pa1((a) obj2, this.j, continuation, (byte) 21);
            case 22:
                return new pa1((zt9) obj2, this.j, continuation, (byte) 22);
            case 23:
                return new pa1((htn) obj2, this.j, continuation, (byte) 23);
            case 24:
                return new pa1((dzp) obj2, this.j, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new pa1((ncq) obj2, this.j, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new pa1((hmq) obj2, this.j, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new pa1((boq) obj2, this.j, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new pa1((r7s) obj2, this.j, continuation, (byte) 28);
            default:
                return new pa1((vge) obj2, this.j, continuation, (byte) 29);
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
            case 23:
                break;
            case 24:
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                break;
        }
        return ((pa1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objL;
        Object obj2;
        Object objK0;
        Object obj3;
        Object obj4;
        Object objB;
        Object obj5;
        Object objB2;
        byte b = this.h;
        int i = 2;
        boolean z = false;
        long j = this.j;
        Object obj6 = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    qvm qvmVar = ((ra1) obj6).b;
                    this.i = true;
                    if (qvmVar.b(j, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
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
                    sb60 sb60Var = (sb60) ((vhi) obj6).h;
                    this.i = true;
                    if (sb60Var.m(this.j, true, true, this) == vo6Var2) {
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
                k64 k64Var = (k64) obj6;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    anc ancVar = k64Var.b;
                    this.i = true;
                    objL = ancVar.l(j, this);
                    if (objL == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objL = obj;
                }
                ogk ogkVar = (ogk) objL;
                if (ogkVar != null) {
                    rb20 rb20Var = k64Var.a.i;
                    rb20Var.getClass();
                    rb20Var.a(ogkVar);
                }
                return Unit.a;
            case 3:
                n640 n640Var = (n640) obj6;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    yza yzaVar = (yza) n640Var.d;
                    Continuation continuation2 = null;
                    ii1 ii1Var = new ii1(n640Var, this.j, continuation2, (byte) 2);
                    tr1 tr1Var = new tr1(i, continuation2, (byte) 4);
                    this.i = true;
                    Object objA = yzaVar.a(ii1Var, tr1Var, this);
                    if (objA == vo6Var4) {
                        return vo6Var4;
                    }
                    obj2 = objA;
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                Throwable thB = gct.b(obj2);
                if (thB != null) {
                    tfj.k(((ofy) n640Var.e).a(), "ChallengesRepositoryImpl", "failed to fetch activity challenges", thB, null, luv.b(pfj.a), 8);
                    return mh.a;
                }
                List list = (List) obj2;
                boolean zIsEmpty = list.isEmpty();
                if (zIsEmpty) {
                    return nh.a;
                }
                if (!zIsEmpty) {
                    return new oh(list);
                }
                k530.a();
                return null;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ow4 ow4Var = (ow4) ((mq50) obj6).c;
                String strValueOf = String.valueOf(j);
                this.i = true;
                Object objC = ow4Var.c(strValueOf, this);
                return objC == vo6Var5 ? vo6Var5 : objC;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    jpi jpiVar = ((re6) obj6).i;
                    jpiVar.getClass();
                    ne5 ne5VarK = new de5(new toi(jpiVar, j, (byte) 3), (byte) 1).k(jpiVar.z);
                    this.i = true;
                    if (p45.m(ne5VarK, this) == vo6Var6) {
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
                yq7 yq7Var = (yq7) obj6;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    r0u r0uVarY7 = yq7Var.y7(j);
                    if (r0uVarY7 != null) {
                        List list2 = r0uVarY7.d;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            oz4.w(arrayList, x2j.j0((cci) it.next()));
                        }
                        e6x e6xVar = yq7Var.Y1;
                        cg7 cg7Var = new cg7(arrayList);
                        this.i = true;
                        e6xVar.getClass();
                        e6xVar.m(null, cg7Var);
                        if (Unit.a == vo6Var7) {
                            return vo6Var7;
                        }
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
                    Object objA2 = ((jv7) obj6).h.a(j, this);
                    return objA2 == vo6Var8 ? vo6Var8 : objA2;
                }
                if (z9) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    k3l k3lVar = (k3l) ((ftg) obj6).f;
                    this.i = true;
                    if (k3lVar.p(j, this) == vo6Var9) {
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
                if (z11) {
                    if (z11) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                o38 o38Var = (o38) obj6;
                qhn qhnVarG0 = ((jpi) o38Var.j).g0(this.j, ((s9) o38Var.m).a.k.p(), false);
                this.i = true;
                Object objO = p45.o(qhnVarG0, k6l.FIRST, this);
                return objO == vo6Var10 ? vo6Var10 : objO;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    slw slwVar = ((fo9) obj6).c;
                    this.i = true;
                    if (((cmw) slwVar).a(j, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                ueb uebVar = (ueb) obj6;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    bfb bfbVar = uebVar.g;
                    this.i = true;
                    objK0 = ln1.K0(bfbVar.c, new pa1(bfbVar, this.j, null, (byte) 12), this);
                    if (objK0 == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                veb vebVar = (veb) objK0;
                if (vebVar != null) {
                    ((dab) uebVar.f).f(vebVar);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    this.i = true;
                    Object objB3 = ((bfb) obj6).b(j, this);
                    return objB3 == vo6Var13 ? vo6Var13 : objB3;
                }
                if (z14) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 13:
                x1e x1eVar = (x1e) obj6;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    x1eVar.b.debug("Starting UI change signal collection for dead click detection");
                    e1s e1sVar = x1eVar.a.r;
                    hol holVar = new hol((byte) 2);
                    this.i = true;
                    if (e1sVar.b.collect(holVar, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    ine ineVar = (ine) obj6;
                    zfk zfkVar = ineVar.a;
                    s9 s9Var = ineVar.b;
                    s9Var.getClass();
                    long jN = s9Var.a.k.n();
                    this.i = true;
                    Object objA3 = zfkVar.a(jN, this, "track");
                    if (objA3 == vo6Var15) {
                        return vo6Var15;
                    }
                    obj3 = objA3;
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj3 = ((gct) obj).b;
                }
                ect ectVar = gct.c;
                if (obj3 instanceof fct) {
                    obj3 = null;
                }
                List list3 = (List) obj3;
                if (list3 != null) {
                    List list4 = list3;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            pbk pbkVarC = cv5.c((b40) it2.next(), null);
                            if ((pbkVarC != null ? pbkVarC.f : 0L) >= j) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 15:
                s7f s7fVar = (s7f) obj6;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    z3t z3tVar = s7fVar.c;
                    this.i = true;
                    Object objB4 = ((k4t) z3tVar).b(j, this);
                    if (objB4 == vo6Var16) {
                        return vo6Var16;
                    }
                    obj4 = objB4;
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj4 = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(obj4);
                if (thB2 != null) {
                    tfj.k(s7fVar.f.a(), "GroundReportsViewModel", "Failed to delete condition report", thB2, null, null, 24);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    vif vifVar = (vif) obj6;
                    rf30 rf30Var = vifVar.p;
                    j39 j39Var = ln1.y0(vifVar).z;
                    long jB = hzg.b(j39Var.x0(Float.intBitsToFloat((int) (j >> 32))), j39Var.x0(Float.intBitsToFloat((int) (j & 4294967295L))));
                    opw opwVar = new opw(0);
                    this.i = true;
                    Object objY = ((z2s) rf30Var).n.y(fil.UserInput, new ji1(jB, (Object) opwVar, (Continuation) null, (byte) 18), this);
                    if (objY != vo6Var17) {
                        objY = Unit.a;
                    }
                    if (objY == vo6Var17) {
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
                    pui puiVar = ((yti) obj6).b;
                    this.i = true;
                    if (puiVar.i(j, this) == vo6Var18) {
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
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    sm3 sm3Var = ((g4k) obj6).C;
                    l3k l3kVar = new l3k(j);
                    this.i = true;
                    if (sm3Var.send(l3kVar, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    m4w m4wVar = ((ydk) obj6).b;
                    l40 l40Var = new l40(j);
                    this.i = true;
                    if (m4wVar.emit(l40Var, this) == vo6Var20) {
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
                    de5 de5VarI0 = ((zfk) obj6).a.i0(j);
                    this.i = true;
                    if (p45.m(de5VarI0, this) == vo6Var21) {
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
                a aVar = (a) obj6;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    ycd ycdVarE = aVar.z.e(j);
                    ddm ddmVar = new ddm(aVar, continuation, (byte) 27);
                    this.i = true;
                    if (uq50.r(ycdVarE, ddmVar, this) == vo6Var22) {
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
                    this.i = true;
                    if (((zt9) obj6).b(j, this) == vo6Var23) {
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
                htn htnVar = (htn) obj6;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    sm3 sm3Var2 = htnVar.y;
                    xqn xqnVar = new xqn(j);
                    this.i = true;
                    if (sm3Var2.send(xqnVar, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                htnVar.i.a.b(new chz(ov0.ObservationIdResultsPage, null, null, null, null, null, null, null, null, null, String.valueOf(j), 1835005));
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    dzp dzpVar = (dzp) obj6;
                    y1q y1qVar = dzpVar.c;
                    long j2 = dzpVar.h;
                    this.i = true;
                    if (y1qVar.a(j2, this.j, this) == vo6Var25) {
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
                ncq ncqVar = (ncq) obj6;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    ti00 ti00Var = ncqVar.c;
                    yh00 yh00Var = new yh00(this.j, null, null, null, 30);
                    this.i = true;
                    objB = ti00Var.b(yh00Var, this);
                    if (objB == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                t60 t60VarO = aij.O((xkz) objB);
                if (t60VarO != null) {
                    ncqVar.q.k(t60VarO.c.c);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                hmq hmqVar = (hmq) obj6;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                Continuation continuation3 = null;
                if (!z28) {
                    hzg.W(obj);
                    yza yzaVar2 = hmqVar.d;
                    zlq zlqVar = new zlq(hmqVar, this.j, continuation3, (byte) 0);
                    yz0 yz0Var = new yz0((Object) hmqVar, continuation3, (byte) 20);
                    this.i = true;
                    Object objA4 = yzaVar2.a(zlqVar, yz0Var, this);
                    if (objA4 == vo6Var27) {
                        return vo6Var27;
                    }
                    obj5 = objA4;
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj5 = ((gct) obj).b;
                }
                Throwable thB3 = gct.b(obj5);
                if (thB3 == null) {
                    return new upq((List) obj5, null);
                }
                return thB3 instanceof NetworkDisconnectedException ? spq.a : new qpq(thB3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                boq boqVar = (boq) obj6;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    boqVar.l.a.b(new chz(ov0.PoiPage, ae0.PoiPage, null, null, null, null, null, null, null, cv0.Card, String.valueOf(j), 1703929));
                    sm3 sm3Var3 = boqVar.o;
                    vnq vnqVar = new vnq(j);
                    this.i = true;
                    if (sm3Var3.send(vnqVar, this) == vo6Var28) {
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
                if (z30) {
                    if (z30) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vf3 vf3VarF0 = ((r7s) obj6).c.f0(j);
                this.i = true;
                Object objO2 = p45.o(vf3VarF0, k6l.FIRST, this);
                return objO2 == vo6Var29 ? vo6Var29 : objO2;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    ti00 ti00Var2 = (ti00) ((vge) obj6).c;
                    yh00 yh00Var2 = new yh00(this.j, oxe.RecorderContentManagerShouldRunVerifier, null, di00.c, 12);
                    this.i = true;
                    objB2 = ti00Var2.b(yh00Var2, this);
                    if (objB2 == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB2 = obj;
                }
                xkz xkzVar = (xkz) objB2;
                if (!(xkzVar instanceof rkz)) {
                    return aij.O(xkzVar);
                }
                k530.f(((rkz) xkzVar).a);
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pa1(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
    }
}
