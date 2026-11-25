package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsAuthenticationService;
import com.alltrails.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.alltrails.infra.map.area.download.AreaDownloadWorker;
import com.alltrails.infra.wear.datalayer.AllTrailsWearableListenerService;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new l0((m0) obj2, continuation, (byte) 0);
            case 1:
                return new l0((b9) obj2, continuation, (byte) 1);
            case 2:
                return new l0((fa) obj2, continuation, (byte) 2);
            case 3:
                return new l0((jm) obj2, continuation, (byte) 3);
            case 4:
                return new l0((AddOrEditReviewBottomSheet) obj2, continuation, (byte) 4);
            case 5:
                return new l0((lw) obj2, continuation, (byte) 5);
            case 6:
                return new l0((ty) obj2, continuation, (byte) 6);
            case 7:
                return new l0((j10) obj2, continuation, (byte) 7);
            case 8:
                return new l0((AllTrailsWearableListenerService) obj2, continuation, (byte) 8);
            case 9:
                return new l0((ka0) obj2, continuation, (byte) 9);
            case 10:
                return new l0((lz0) obj2, continuation, (byte) 10);
            case 11:
                return new l0((tar) obj2, continuation, (byte) 11);
            case 12:
                return new l0((n640) obj2, continuation, (byte) 12);
            case 13:
                return new l0((AreaDownloadWorker) obj2, continuation, HttpConstants.CR);
            case 14:
                return new l0((u22) obj2, continuation, (byte) 14);
            case 15:
                return new l0((a42) obj2, continuation, (byte) 15);
            case 16:
                return new l0((fh2) obj2, continuation, (byte) 16);
            case 17:
                return new l0((pk2) obj2, continuation, (byte) 17);
            case 18:
                return new l0((dm2) obj2, continuation, (byte) 18);
            case 19:
                return new l0((en2) obj2, continuation, (byte) 19);
            case 20:
                return new l0((ip2) obj2, continuation, (byte) 20);
            case 21:
                return new l0((ftg) obj2, continuation, (byte) 21);
            case 22:
                return new l0((rk3) obj2, continuation, (byte) 22);
            case 23:
                return new l0((n640) obj2, continuation, (byte) 23);
            case 24:
                return new l0((lo4) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new l0((mo4) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new l0((wo4) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new l0((uu4) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new l0((bw4) obj2, continuation, (byte) 28);
            default:
                return new l0((v9n) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((l0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((l0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:349:0x064e  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM;
        Object objO;
        Object objS;
        Object objB6;
        Object fctVar;
        Object objLogout;
        Object obj2;
        byte b = this.h;
        byte b2 = 4;
        byte b3 = 12;
        byte b4 = 2;
        byte b5 = 3;
        byte b6 = 29;
        boolean z = false;
        Object obj3 = this.j;
        byte b7 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k0 k0Var = new k0(((m0) obj3).g.u(), z ? (byte) 1 : (byte) 0);
                    this.i = true;
                    objM = cn3.M(k0Var, this);
                    if (objM == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM = obj;
                }
                return Boolean.valueOf(objM != eez.OFF);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    b9 b9Var = (b9) obj3;
                    this.i = true;
                    Object objCollect = ued.c(b9Var.h, new v8(continuation, b9Var, z ? (byte) 1 : (byte) 0)).collect(new w8(b9Var, z ? (byte) 1 : (byte) 0), this);
                    if (objCollect != vo6Var2) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var2) {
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
                fa faVar = (fa) obj3;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    y.a("PerformLogout", "Performing logout for monolith");
                    faVar.d.e(faVar.a);
                    rf2 rf2Var = faVar.f;
                    this.i = true;
                    if (rf2Var.c(this) == vo6Var3) {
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
                jm jmVar = (jm) obj3;
                spu spuVar = jmVar.e;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    phm phmVar = jmVar.c;
                    this.i = true;
                    objO = phmVar.O(this);
                    if (objO == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objO = obj;
                }
                List list = (List) objO;
                al alVarB6 = jm.B6(spuVar, "activity_tabs_selected_tab_id");
                if (alVarB6 == null) {
                    alVarB6 = jm.B6(spuVar, "activity_tabs_initial_tab_id");
                }
                if (alVarB6 == null) {
                    alVarB6 = (al) CollectionsKt.firstOrNull(list);
                } else {
                    if (!list.contains(alVarB6)) {
                        alVarB6 = null;
                    }
                    if (alVarB6 == null) {
                        alVarB6 = (al) CollectionsKt.firstOrNull(list);
                    }
                }
                if (alVarB6 != null) {
                    spuVar.c(alVarB6.name(), "activity_tabs_selected_tab_id");
                    jmVar.d.b = alVarB6 == al.Community;
                }
                e6x e6xVar = jmVar.f;
                im imVar = new im(list, alVarB6);
                e6xVar.getClass();
                e6xVar.m(null, imVar);
                return Unit.a;
            case 4:
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = (AddOrEditReviewBottomSheet) obj3;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ecf ecfVar = addOrEditReviewBottomSheet.t;
                    if (ecfVar == null) {
                        Intrinsics.l("setupRecordingViewModelsForInitialState");
                        throw null;
                    }
                    long jLongValue = ((Number) addOrEditReviewBottomSheet.B.getValue()).longValue();
                    Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                    boolean zBooleanValue = ((Boolean) addOrEditReviewBottomSheet.C.getValue()).booleanValue();
                    ihs ihsVarC0 = addOrEditReviewBottomSheet.c0();
                    dfs dfsVar = (dfs) addOrEditReviewBottomSheet.x.getValue();
                    this.i = true;
                    if (ecfVar.g(jLongValue, l, zBooleanValue, ihsVarC0, dfsVar, this) == vo6Var5) {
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
                    lw lwVar = (lw) obj3;
                    m4w m4wVar = lwVar.c;
                    w8 w8Var = new w8(lwVar, (byte) 5);
                    this.i = true;
                    m4wVar.getClass();
                    if (m4w.m(m4wVar, w8Var, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    ty tyVar = (ty) obj3;
                    this.i = true;
                    Object objCollect2 = ued.c(tyVar.j, new v8(continuation, tyVar, b2)).collect(new w8(tyVar, (byte) 6), this);
                    if (objCollect2 != vo6Var7) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 == vo6Var7) {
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
                j10 j10Var = (j10) obj3;
                dl20 dl20Var = j10Var.d;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    d10 d10Var = d10.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(d10Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, d10Var, continuation, b6), 3);
                    skd skdVar = j10Var.k;
                    this.i = true;
                    objS = skdVar.s(this);
                    if (objS == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objS = obj;
                }
                boolean zBooleanValue2 = ((Boolean) objS).booleanValue();
                dl20Var.getClass();
                qxa qxaVar2 = dl20Var.c;
                c10 c10Var = c10.a;
                if (qxaVar2 != null) {
                    ((p8b) qxaVar2).b(c10Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, c10Var, continuation, b6), 3);
                dl20Var.getClass();
                f10 f10Var = new f10(zBooleanValue2);
                qxa qxaVar3 = dl20Var.c;
                if (qxaVar3 != null) {
                    ((p8b) qxaVar3).b(f10Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, f10Var, continuation, b6), 3);
                return Unit.a;
            case 8:
                AllTrailsWearableListenerService allTrailsWearableListenerService = (AllTrailsWearableListenerService) obj3;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    odz odzVarH = allTrailsWearableListenerService.h();
                    hm2 hm2Var = allTrailsWearableListenerService.l;
                    if (hm2Var == null) {
                        Intrinsics.l("authenticationStatusReader");
                        throw null;
                    }
                    boolean zT = hm2Var.k.t();
                    hm2 hm2Var2 = allTrailsWearableListenerService.l;
                    if (hm2Var2 == null) {
                        Intrinsics.l("authenticationStatusReader");
                        throw null;
                    }
                    Long l2 = new Long(hm2Var2.k.p());
                    this.i = true;
                    if (odzVarH.f(zT, l2, this) == vo6Var9) {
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
                ka0 ka0Var = (ka0) obj3;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(ut3.g0(ka0Var.b.a.a(ggc.SearchAlongTheTrail), ((zif) ka0Var.c).a(mfe.b), ka0Var.g, new ja0(b2, continuation, z ? (byte) 1 : (byte) 0)));
                    w8 w8Var2 = new w8(ka0Var, (byte) 7);
                    this.i = true;
                    if (ycdVarV.collect(w8Var2, this) == vo6Var10) {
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
                lz0 lz0Var = (lz0) obj3;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    g1s g1sVarS = oo3.s(lz0Var.a.c);
                    w8 w8Var3 = new w8(lz0Var, (byte) 8);
                    this.i = true;
                    if (g1sVarS.b.collect(w8Var3, this) == vo6Var11) {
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
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    this.i = true;
                    pi9 pi9Var = pi9.a;
                    Object objK0 = ln1.K0(boj.a, new sar((tar) obj3, continuation, z ? (byte) 1 : (byte) 0), this);
                    Object obj4 = objK0;
                    if (objK0 != vo6Var12) {
                        obj4 = Unit.a;
                    }
                    if (obj4 == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                n640 n640Var = (n640) obj3;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    eh4 eh4VarS = j740.S((sm3) n640Var.f);
                    w8 w8Var4 = new w8(n640Var, b3);
                    this.i = true;
                    if (eh4VarS.collect(w8Var4, this) == vo6Var13) {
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
                    AreaDownloadWorker areaDownloadWorker = (AreaDownloadWorker) obj3;
                    this.i = true;
                    tfj.b(areaDownloadWorker.j.a(), "AreaDownloadWorker", "Cleaning up failed download", null, 12);
                    Object objM2 = ((sb60) ((ov9) areaDownloadWorker.n).g).m(areaDownloadWorker.e().a.d().a, false, false, this);
                    if (objM2 != vo6Var14) {
                        objM2 = Unit.a;
                    }
                    if (objM2 != vo6Var14) {
                        objM2 = Unit.a;
                    }
                    if (objM2 == vo6Var14) {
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
                u22 u22Var = (u22) obj3;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    vhi vhiVar = u22Var.d;
                    long j = u22Var.b;
                    this.i = true;
                    if (vhiVar.a(j, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                u22Var.b(q32.a);
                return Unit.a;
            case 15:
                a42 a42Var = (a42) obj3;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    oh4 oh4VarA = ((zif) a42Var.k).a(nee.b);
                    w8 w8Var5 = new w8(a42Var, HttpConstants.CR);
                    this.i = true;
                    if (oh4VarA.collect(w8Var5, this) == vo6Var16) {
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
                if (z18) {
                    if (z18) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                hpv hpvVar = ((fh2) obj3).a;
                this.i = true;
                Object objA = hpvVar.a(this);
                return objA == vo6Var17 ? vo6Var17 : objA;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    pk2 pk2Var = (pk2) obj3;
                    e6x e6xVar2 = (e6x) pk2Var.n.e;
                    w8 w8Var6 = new w8(pk2Var, (byte) 15);
                    this.i = true;
                    if (e6xVar2.collect(w8Var6, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 18:
                dm2 dm2Var = (dm2) obj3;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    zl2 zl2VarC6 = dm2Var.U4();
                    this.i = true;
                    objB6 = dm2Var.B6(zl2VarC6, this);
                    if (objB6 == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB6 = obj;
                }
                yl2 yl2Var = (yl2) objB6;
                dl20 dl20Var2 = dm2Var.d;
                dl20Var2.getClass();
                qxa qxaVar4 = dl20Var2.c;
                if (qxaVar4 != null) {
                    ((p8b) qxaVar4).b(yl2Var);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, yl2Var, continuation, b6), 3);
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                try {
                    if (!z21) {
                        hzg.W(obj);
                        y.e("AuthenticationWorker", "Starting Network Logout");
                        en2 en2Var = (en2) obj3;
                        ect ectVar = gct.c;
                        IAllTrailsAuthenticationService iAllTrailsAuthenticationService = en2Var.a;
                        this.i = true;
                        objLogout = iAllTrailsAuthenticationService.logout(this);
                        if (objLogout == vo6Var20) {
                            return vo6Var20;
                        }
                    } else {
                        if (!z21) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objLogout = obj;
                    }
                    fctVar = (pbt) objLogout;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    y.b("AuthenticationWorker", "Error logging out", thB);
                }
                return new gct(fctVar);
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    ip2 ip2Var = (ip2) obj3;
                    hp2 hp2Var = new hp2(ip2Var, continuation, z ? (byte) 1 : (byte) 0);
                    this.i = true;
                    if (ip2Var.b(hp2Var, this) == vo6Var21) {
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
                ftg ftgVar = (ftg) obj3;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    ftgVar.getClass();
                    this.i = true;
                    if (cn1.I(5000L, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (((no6) ftgVar.c).c <= 0) {
                    y1x y1xVar = (y1x) ftgVar.g;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    ftgVar.g = null;
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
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
                td8 td8Var = ((rk3) obj3).d;
                this.i = true;
                Object objK1 = ln1.K0(td8Var.b, new sd8(td8Var, continuation, b7), this);
                return objK1 == vo6Var23 ? vo6Var23 : objK1;
            case 23:
                n640 n640Var2 = (n640) obj3;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    yza yzaVar = (yza) n640Var2.d;
                    z0 z0Var = new z0(1, (vf4) n640Var2.c, vf4.class, "getChallenges", "getChallenges(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 26);
                    tr1 tr1Var = new tr1(b4, continuation, b5);
                    this.i = true;
                    Object objA2 = yzaVar.a(z0Var, tr1Var, this);
                    if (objA2 == vo6Var24) {
                        return vo6Var24;
                    }
                    obj2 = objA2;
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(obj2);
                if (thB2 != null) {
                    tfj.k(((ofy) n640Var2.e).a(), "ChallengesRepositoryImpl", "failed to fetch challenges", thB2, null, luv.b(pfj.a), 8);
                    return rf4.a;
                }
                List list2 = (List) obj2;
                boolean zIsEmpty = list2.isEmpty();
                if (zIsEmpty) {
                    return sf4.a;
                }
                if (!zIsEmpty) {
                    return new tf4(list2);
                }
                k530.a();
                return null;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    dsn dsnVar = ((lo4) obj3).a;
                    this.i = true;
                    if (((jnn) dsnVar).a(this) == vo6Var25) {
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
                    ov9 ov9Var = ((mo4) obj3).a;
                    this.i = true;
                    Object objZ0 = khg.z0(((dc8) ov9Var.d).a, false, true, new xb8(b4), this);
                    Object obj5 = objZ0;
                    if (objZ0 != vo6Var26) {
                        obj5 = Unit.a;
                    }
                    if (obj5 != vo6Var26) {
                        obj5 = Unit.a;
                    }
                    if (obj5 == vo6Var26) {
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
                    this.i = true;
                    if (((wo4) obj3).b(this) == vo6Var27) {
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
                    pyx pyxVar = ((uu4) obj3).a;
                    p2y p2yVar = p2y.CollabListPollDetectedChange;
                    this.i = true;
                    if (pyxVar.a(p2yVar, this) == vo6Var28) {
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
                    otq otqVar = (otq) ((bw4) obj3).k.get();
                    this.i = true;
                    if (otqVar.b(this) == vo6Var29) {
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
                    this.i = true;
                    if (((v9n) obj3).t(this) == vo6Var30) {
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
