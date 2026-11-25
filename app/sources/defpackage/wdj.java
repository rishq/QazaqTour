package defpackage;

import com.alltrails.invalid.localmunity.notifications.NotificationsInboxFragment;
import com.alltrails.alltrails.ui.settings.notifications.NotificationSettingsFragment;
import com.alltrails.alltrails.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wdj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdj(boolean z, pur purVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.i = z;
        this.j = purVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new wdj(obj2, continuation, (byte) 0);
            case 1:
                return new wdj(obj2, continuation, (byte) 1);
            case 2:
                wdj wdjVar = new wdj(obj2, continuation, (byte) 2);
                wdjVar.i = ((Boolean) obj).booleanValue();
                return wdjVar;
            case 3:
                return new wdj(obj2, continuation, (byte) 3);
            case 4:
                return new wdj(obj2, continuation, (byte) 4);
            case 5:
                return new wdj(obj2, continuation, (byte) 5);
            case 6:
                return new wdj(this.i, (pur) obj2, continuation);
            case 7:
                return new wdj(obj2, continuation, (byte) 7);
            case 8:
                return new wdj(obj2, continuation, (byte) 8);
            case 9:
                return new wdj(obj2, continuation, (byte) 9);
            case 10:
                return new wdj(obj2, continuation, (byte) 10);
            case 11:
                return new wdj(obj2, continuation, (byte) 11);
            case 12:
                return new wdj(obj2, continuation, (byte) 12);
            case 13:
                return new wdj((n1m) obj2, continuation, HttpConstants.CR);
            case 14:
                return new wdj(obj2, continuation, (byte) 14);
            case 15:
                wdj wdjVar2 = new wdj(obj2, continuation, (byte) 15);
                wdjVar2.i = ((Boolean) obj).booleanValue();
                return wdjVar2;
            case 16:
                return new wdj(obj2, continuation, (byte) 16);
            case 17:
                return new wdj(obj2, continuation, (byte) 17);
            case 18:
                return new wdj(obj2, continuation, (byte) 18);
            case 19:
                return new wdj(obj2, continuation, (byte) 19);
            case 20:
                return new wdj(obj2, continuation, (byte) 20);
            case 21:
                wdj wdjVar3 = new wdj(obj2, continuation, (byte) 21);
                wdjVar3.i = ((Boolean) obj).booleanValue();
                return wdjVar3;
            case 22:
                return new wdj(obj2, continuation, (byte) 22);
            case 23:
                return new wdj(obj2, continuation, (byte) 23);
            case 24:
                return new wdj(obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new wdj(obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new wdj(obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new wdj(obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new wdj(obj2, continuation, (byte) 28);
            default:
                return new wdj(obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((wdj) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((wdj) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((wdj) create(bool3, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((wdj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:216:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:218:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:220:0x05d3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [vo6] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objZ0;
        YearMonth yearMonth;
        b40 b40Var;
        Long l;
        byte b = this.h;
        byte b2 = 6;
        byte b3 = HttpConstants.CR;
        byte b4 = 20;
        byte b5 = 4;
        byte b6 = 5;
        byte b7 = 2;
        byte b8 = 3;
        byte b9 = 0;
        Object obj2 = this.j;
        byte b10 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                xdj xdjVar = (xdj) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    zdj zdjVar = xdjVar.c;
                    this.i = true;
                    objA = ((cej) zdjVar).a(this);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                e6x e6xVar = xdjVar.f;
                e6xVar.getClass();
                ((ydj) e6xVar.getValue()).getClass();
                e6xVar.m(null, ydj.a((r4g) objA, false));
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    if (uq50.q((w8b) obj2, this) == vo6Var2) {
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
                boolean z3 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj.i(((f7k) obj2).e.a(), "MapOverlayEntitlementSharedViewModel", d6e.p("isPreviewInProgress updated: ", z3), null, 12);
                return Unit.a;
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
                tok tokVar = ((uok) obj2).a;
                this.i = true;
                Object objW = tokVar.W(this);
                return objW == vo6Var4 ? vo6Var4 : objW;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    ry7 ry7Var = (ry7) obj2;
                    e6x e6xVar2 = (e6x) ((ko40) ry7Var.h).e;
                    ofb ofbVar = new ofb(ry7Var, (byte) 19);
                    this.i = true;
                    if (e6xVar2.collect(ofbVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ry7 ry7Var2 = (ry7) obj2;
                    e6x e6xVar3 = (e6x) ((mq50) ry7Var2.h).e;
                    ofb ofbVar2 = new ofb(ry7Var2, b4);
                    this.i = true;
                    if (e6xVar3.collect(ofbVar2, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!this.i) {
                    ((pur) obj2).b.h(0.0f);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    rwk rwkVar = (rwk) obj2;
                    rvk rvkVar = rwkVar.e;
                    List list = (List) rwkVar.c.i;
                    this.i = true;
                    if (rvkVar.b(list, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    this.i = true;
                    if (((s9l) obj2).G6(this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                oal oalVar = (oal) obj2;
                ?? arrayList = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    zk zkVar = oalVar.a;
                    s9 s9Var = oalVar.b;
                    s9Var.getClass();
                    this.i = true;
                    objZ0 = khg.z0(zkVar.a, true, false, new n9(s9Var.a.k.n(), (byte) 1), this);
                    if (objZ0 != arrayList) {
                    }
                    return arrayList;
                }
                if (!z9) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objZ0 = obj;
                arrayList = new ArrayList();
                for (String str : (Iterable) objZ0) {
                    oalVar.getClass();
                    try {
                        yearMonth = YearMonth.parse(str);
                    } catch (DateTimeParseException unused) {
                        yearMonth = null;
                    }
                    if (yearMonth != null) {
                        arrayList.add(yearMonth);
                    }
                    break;
                }
                return arrayList;
            case 10:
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
                sm3 sm3Var = ((bcl) obj2).g;
                this.i = true;
                Object objA0 = al6.a0(new tim(sm3Var, continuation, (byte) 10), this);
                return objA0 == vo6Var10 ? vo6Var10 : objA0;
            case 11:
                hpl hplVar = (hpl) obj2;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(1000L, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (hplVar.i) {
                    return Unit.a;
                }
                mxt mxtVar = hplVar.b;
                dpl dplVar = (dpl) mxtVar.b;
                v0s v0sVar = dplVar.b;
                dgh[] dghVarArr = dpl.d;
                boolean zBooleanValue = ((Boolean) v0sVar.getValue(dplVar, dghVarArr[0])).booleanValue();
                long jLongValue = ((Number) dplVar.a.a(cpl.d, 0L, kzq.Apply)).longValue();
                ws10 ws10Var = ((s9) mxtVar.c).a.k;
                ws10Var.getClass();
                boolean zS = ws10Var.s();
                ((duy) ((g4y) mxtVar.d)).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (zS) {
                    if (zBooleanValue) {
                        hz0 hz0Var = hplVar.c;
                        Boolean bool = Boolean.TRUE;
                        b40Var = (b40) ((jtj) hplVar.d).a.K();
                        if (b40Var != null) {
                            l = new Long(b40Var.getTrailId());
                        } else {
                            l = null;
                        }
                        hz0Var.b(new ifm(bool, l, 1));
                        hplVar.e.m(null, fpl.a);
                    } else if (jLongValue == 0) {
                        v0sVar.setValue(dplVar, dghVarArr[0], Boolean.FALSE);
                        dplVar.c.setValue(dplVar, dghVarArr[1], Long.valueOf(jCurrentTimeMillis));
                    } else if (jCurrentTimeMillis - jLongValue >= 31536000000L) {
                        hz0 hz0Var2 = hplVar.c;
                        Boolean bool2 = Boolean.TRUE;
                        b40Var = (b40) ((jtj) hplVar.d).a.K();
                        if (b40Var != null) {
                            l = new Long(b40Var.getTrailId());
                        } else {
                            l = null;
                        }
                        hz0Var2.b(new ifm(bool2, l, 1));
                        hplVar.e.m(null, fpl.a);
                    }
                }
                return Unit.a;
            case 12:
                kwl kwlVar = (kwl) obj2;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    e6x e6xVar4 = kwlVar.k;
                    nfd nfdVar = new nfd(kwlVar.f.a.a(ggc.TrexKeepScreenOnToggle), kwlVar.g.a.a(ggc.TrexNavigatorAutoPause), new iwl(kwlVar, null));
                    ozq ozqVar = kwlVar.e.a;
                    t23 t23VarF0 = ut3.f0(e6xVar4, nfdVar, ut3.e0(new nfd(ozqVar.b(t4m.d, Boolean.FALSE), ozqVar.b(s4m.d, 0), new u4m(b8, continuation, b9)), kwlVar.b.b, kwlVar.c.b, ((ozq) kwlVar.d.b).b(qrm.b, Boolean.TRUE), kwlVar.i.p(), new jwl(kwlVar, null)), new cgu(new tqg(kwlVar, continuation, (byte) 9)), new hwl(b6, continuation, b9));
                    ofb ofbVar3 = new ofb(kwlVar, (byte) 25);
                    this.i = true;
                    if (t23VarF0.collect(ofbVar3, this) == vo6Var12) {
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
            case 13:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    n1m n1mVar = (n1m) obj2;
                    e6x e6xVar5 = n1mVar.j;
                    e6x e6xVar6 = n1mVar.k;
                    this.i = true;
                    zt9 zt9Var = n1mVar.b;
                    ycd ycdVarU = zt9Var.u();
                    ycd ycdVarV = j740.v(new k85(n1mVar.c.a(), b8));
                    ycd ycdVar = (ycd) ((v2y) zt9Var.f).getValue();
                    gsj gsjVar = new gsj(b4);
                    ebu ebuVar = j740.f;
                    p310.e(2, gsjVar);
                    dk9 dk9VarW = j740.w(ycdVar, ebuVar, gsjVar);
                    nfd nfdVar2 = new nfd(e6xVar6, e6xVar5, new m1m(b8, continuation, b9));
                    i1m i1mVar = new i1m(b9);
                    oh5 oh5Var = j740.g;
                    Object objCollect = new s4j(new ycd[]{ycdVarU, ycdVarV, dk9VarW, j740.w(nfdVar2, i1mVar, oh5Var), n1mVar.l, new cgu(new tqg(n1mVar, continuation, (byte) 10)), ued.c(j740.w(new nfd(e6xVar6, e6xVar5, new m1m(b8, continuation, b9)), new i1m(b9), oh5Var), new k1g(continuation, (Object) n1mVar, (byte) 8)), n1mVar.m}, n1mVar, (byte) 11).collect(new ofb(n1mVar, (byte) 26), this);
                    if (objCollect != vo6Var13) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var13) {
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
            case 14:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    p5m p5mVar = (p5m) obj2;
                    this.i = true;
                    Object objQ = uq50.q(ued.c(new ubk(p5mVar.d.a.a(ggc.BatterySaverToast), (byte) 7), new k1g(continuation, (Object) p5mVar, (byte) 9)), this);
                    if (objQ != obj3) {
                        objQ = Unit.a;
                    }
                    if (objQ == obj3) {
                        return obj3;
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
                boolean z15 = this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((s6m) obj2).e.B6(new tzl(Boolean.valueOf(z15)));
                return Unit.a;
            case 16:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    zam zamVar = (zam) obj2;
                    w8b w8bVar = new w8b(zamVar.e, b8);
                    w8l w8lVar = new w8l(zamVar, continuation, (byte) 15);
                    this.i = true;
                    if (uq50.r(w8bVar, w8lVar, this) == vo6Var15) {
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
            case 17:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    this.i = true;
                    dsm dsmVar = (dsm) ((esm) obj2);
                    Object objCollect2 = dsmVar.h.d2.collect(new s23(j6n.b, new rhm(dsmVar, continuation, b6), b6), this);
                    if (objCollect2 != vo6Var16) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 != vo6Var16) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 != vo6Var16) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 == vo6Var16) {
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
            case 18:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    djm djmVar = (djm) obj2;
                    this.i = true;
                    Object objCollect3 = djmVar.b.p.collect(new cjm(djmVar), this);
                    if (objCollect3 != vo6Var17) {
                        objCollect3 = Unit.a;
                    }
                    if (objCollect3 == vo6Var17) {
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
            case 19:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    pim pimVar = (pim) obj2;
                    this.i = true;
                    Object objCollect4 = j740.v(ut3.g0(j740.v(ut3.g0(pimVar.d.b, ((zif) pimVar.e).a(age.b), pimVar.f.o, new ja0(b5, continuation, b2))), j740.v(new ced(new a90(oo3.r(((pcz) pimVar.b).H), (byte) 14), new cb9(b7, continuation, b4))), pimVar.j, new xn7(pimVar, continuation, b10))).collect(new ofb(pimVar, (byte) 29), this);
                    if (objCollect4 != vo6Var18) {
                        objCollect4 = Unit.a;
                    }
                    if (objCollect4 == vo6Var18) {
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
            case 20:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    wkm wkmVar = (wkm) obj2;
                    this.i = true;
                    List list2 = wkm.j;
                    Object objCollect5 = j740.v(ut3.f0(wkmVar.f, wkmVar.h, wkmVar.g, wkmVar.i, new ux1(wkmVar, continuation, b10))).collect(new vkm(wkmVar, b9), this);
                    if (objCollect5 != vo6Var19) {
                        objCollect5 = Unit.a;
                    }
                    if (objCollect5 == vo6Var19) {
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
            case 21:
                boolean z21 = this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((plm) obj2).h.J4(new qko(z21));
                return Unit.a;
            case 22:
                bnm bnmVar = (bnm) obj2;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    ycd ycdVarV2 = j740.v(new nfd(new s4j(j740.v(new w8b((e6x) bnmVar.f, b8)), bnmVar, (byte) 22), ((und) bnmVar.d).e, new d90(bnmVar, continuation, b3)));
                    tim timVar = new tim(bnmVar, continuation, b10);
                    this.i = true;
                    if (uq50.r(ycdVarV2, timVar, this) == vo6Var21) {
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
            case 23:
                qnm qnmVar = (qnm) obj2;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    s4j s4jVar = qnmVar.n;
                    oh4 oh4Var = qnmVar.b.e;
                    e6x e6xVar7 = qnmVar.k;
                    oh4Var.getClass();
                    ycd ycdVarV3 = j740.v(ut3.g0(s4jVar, j740.v(new nfd(oh4Var, e6xVar7, new e6m(b8, continuation, b3))), qnmVar.m, new lnm(qnmVar, null)));
                    vkm vkmVar = new vkm(qnmVar, b7);
                    this.i = true;
                    if (ycdVarV3.collect(vkmVar, this) == vo6Var22) {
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
            case 24:
                NotificationSettingsFragment notificationSettingsFragment = (NotificationSettingsFragment) obj2;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    fv5 fv5Var = NotificationSettingsFragment.g;
                    e1s e1sVar = notificationSettingsFragment.T().c.e;
                    vkm vkmVar2 = new vkm(notificationSettingsFragment, b5);
                    this.i = true;
                    if (e1sVar.b.collect(vkmVar2, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(1000L, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                rxd rxdVar = ((NotificationsInboxFragment) obj2).j;
                if (rxdVar != null) {
                    rxdVar.u.setRefreshing(false);
                    return Unit.a;
                }
                Intrinsics.l("binding");
                throw null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (z26) {
                    if (z26) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xdd xddVarL = ((ecf) obj2).l();
                this.i = true;
                Object objM = cn3.M(xddVarL, this);
                return objM == vo6Var25 ? vo6Var25 : objM;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(500L, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                dgh[] dghVarArr2 = OtherUserReviewsFragment.u;
                ((OtherUserReviewsFragment) obj2).a0().v.setRefreshing(false);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (z28) {
                    if (z28) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                cdo cdoVar = (cdo) obj2;
                long jP = cdoVar.c.k.p();
                this.i = true;
                Object objG = cdoVar.g(jP, this);
                return objG == vo6Var27 ? vo6Var27 : objG;
            default:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    m4w m4wVar = ((geo) obj2).f;
                    this.i = true;
                    if (m4wVar.emit(rdo.a, this) == vo6Var28) {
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wdj(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
