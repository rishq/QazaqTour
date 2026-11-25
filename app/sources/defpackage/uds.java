package defpackage;

import androidx.fragment.app.q;
import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uds extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ long j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uds(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                uds udsVar = new uds((o84) this.k, continuation);
                udsVar.j = ((e92) obj).a;
                return udsVar;
            case 1:
                return new uds((zys) this.k, this.j, continuation, (byte) 1);
            case 2:
                return new uds((wlt) this.k, this.j, continuation, (byte) 2);
            case 3:
                return new uds((nst) this.k, this.j, continuation, (byte) 3);
            case 4:
                uds udsVar2 = new uds(this.j, continuation);
                udsVar2.k = obj;
                return udsVar2;
            case 5:
                return new uds((hb1) this.k, this.j, continuation, (byte) 5);
            case 6:
                return new uds((ecf) this.k, this.j, continuation, (byte) 6);
            case 7:
                return new uds((SingleCommunityFeedPostFragment) this.k, this.j, continuation, (byte) 7);
            case 8:
                return new uds((cmw) this.k, this.j, continuation, (byte) 8);
            case 9:
                return new uds((b9y) this.k, this.j, continuation, (byte) 9);
            case 10:
                return new uds((mxt) this.k, this.j, continuation, (byte) 10);
            case 11:
                return new uds((hys) this.k, this.j, continuation, (byte) 11);
            case 12:
                return new uds((rs00) this.k, this.j, continuation, (byte) 12);
            case 13:
                return new uds((dl) this.k, this.j, continuation, HttpConstants.CR);
            case 14:
                return new uds((UserContentListActivity) this.k, this.j, continuation, (byte) 14);
            default:
                return new uds((qf30) this.k, this.j, continuation, (byte) 15);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                long j = ((e92) obj).a;
                uds udsVar = new uds((o84) this.k, (Continuation) obj2);
                udsVar.j = j;
                return udsVar.invokeSuspend(Unit.a);
            case 1:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((uds) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((uds) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objE;
        Object objC;
        Object objO;
        Long lA;
        q activity;
        Object objB;
        Object obj2;
        Object objB2;
        me0 me0VarX;
        Object objP;
        Object value;
        su00 su00VarA;
        Object objQ;
        Object objA;
        byte b = 2;
        Continuation continuation = null;
        switch (this.h) {
            case 0:
                long j = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    o84 o84Var = (o84) this.k;
                    this.j = j;
                    this.i = true;
                    if (o84Var.p(j, this) == vo6Var) {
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
                    zys zysVar = (zys) this.k;
                    long j2 = this.j;
                    this.i = true;
                    objE = zysVar.e(j2, this);
                    if (objE == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objE = obj;
                }
                vys vysVar = (vys) objE;
                if (vysVar instanceof uys) {
                    zys zysVar2 = (zys) this.k;
                    synchronized (zysVar2.k) {
                        zysVar2.m = (uys) vysVar;
                        Unit unit = Unit.a;
                    }
                    zys zysVar3 = (zys) this.k;
                    ln1.f0(zysVar3.c, null, null, new cbq(zysVar3, (uys) vysVar, continuation, (byte) 22), 3);
                }
                return vysVar;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    xst xstVar = ((wlt) this.k).e;
                    long j3 = this.j;
                    this.i = true;
                    if (((gtt) xstVar).f(j3, this) == vo6Var3) {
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
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    nst nstVar = (nst) this.k;
                    long j4 = this.j;
                    this.i = true;
                    xst xstVar2 = nstVar.c;
                    String requestParam = ttt.AllTrailsSort.getRequestParam();
                    gtt gttVar = (gtt) xstVar2;
                    gttVar.getClass();
                    requestParam.getClass();
                    ycd ycdVarV = j740.v(p45.G(new hh4(new so8((Object) gttVar, j4, (Object) requestParam, (Continuation) null, (byte) 7), h.b, -2, im3.SUSPEND, (byte) 0), gttVar.i));
                    g1s g1sVar = nstVar.g.c;
                    g1s g1sVar2 = nstVar.h.h;
                    ycd ycdVarB = nstVar.i.b(0L);
                    roe roeVar = nstVar.j;
                    roeVar.getClass();
                    Object objR = uq50.r(new d1o(new ycd[]{ycdVarV, g1sVar, g1sVar2, ycdVarB, new cgu(new ia((Object) roeVar, continuation, (byte) 27)), nstVar.k.a.a(ggc.MarkReviewAsHelpful), nstVar.l.b}, nstVar, (byte) 26), new moq(nstVar, continuation, (byte) 9), this);
                    if (objR != obj3) {
                        objR = Unit.a;
                    }
                    if (objR == obj3) {
                        return obj3;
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
                add addVar = (add) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    v30 v30Var = new v30(this.j);
                    this.k = null;
                    this.i = true;
                    if (addVar.emit(v30Var, this) == vo6Var4) {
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
            case 5:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    hb1 hb1Var = (hb1) this.k;
                    z1o z1oVar = new z1o(this.j);
                    qzw qzwVar = ogv.d;
                    this.i = true;
                    if (hb1.b(hb1Var, z1oVar, qzwVar, null, this, 12) == vo6Var5) {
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
            case 6:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    zfk zfkVar = (zfk) ((ecf) this.k).c;
                    long j5 = this.j;
                    this.i = true;
                    objC = zfkVar.c(j5, this);
                    if (objC == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = obj;
                }
                akk akkVar = (akk) objC;
                if (akkVar != null) {
                    if (akkVar instanceof zjk) {
                        return ((zjk) akkVar).a;
                    }
                    if (akkVar instanceof yjk) {
                        k530.f("Could not load map");
                        return null;
                    }
                }
                k530.a();
                return null;
            case 7:
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = (SingleCommunityFeedPostFragment) this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    usu usuVar = SingleCommunityFeedPostFragment.D;
                    g1s g1sVar3 = singleCommunityFeedPostFragment.g0().k;
                    this.i = true;
                    objO = cn3.O(g1sVar3, this);
                    if (objO == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objO = obj;
                }
                pew pewVar = (pew) objO;
                if (pewVar != null && (lA = pewVar.a()) != null && this.j == lA.longValue() && (activity = singleCommunityFeedPostFragment.getActivity()) != null) {
                    activity.finish();
                }
                return Unit.a;
            case 8:
                cmw cmwVar = (cmw) this.k;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    tq1 tq1Var = cmwVar.h;
                    this.i = true;
                    objB = tq1Var.b(this);
                    if (objB == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                return Boolean.valueOf(((Boolean) objB).booleanValue() ? ((Boolean) khg.x0(cmwVar.a.a, true, false, new jc8(this.j, b))).booleanValue() : false);
            case 9:
                long j6 = this.j;
                b9y b9yVar = (b9y) this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    htc htcVar = b9yVar.g;
                    this.i = true;
                    Object objA2 = htcVar.a(j6, this);
                    if (objA2 == vo6Var9) {
                        return vo6Var9;
                    }
                    obj2 = objA2;
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                Throwable thB = gct.b(obj2);
                if (thB == null) {
                    dl20 dl20Var = b9yVar.c;
                    p8y p8yVar = new p8y(((v7y) obj2).a, b9yVar.k.a.k.m());
                    qxa qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(p8yVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) p8yVar, continuation, (byte) 29), 3);
                } else {
                    tfj.h(b9yVar.f.a(), "TagalongViewModel", "Error fetching tagalong invitation link for map " + j6 + ", " + thB, null, null, null, 28);
                    b9yVar.F6();
                }
                return Unit.a;
            case 10:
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
                nq00 nq00Var = (nq00) ((mxt) this.k).b;
                String remoteModelId = mq00.ObservationSafety.getRemoteModelId();
                String remoteAttributeId = lq00.ObservationSafety.getRemoteAttributeId();
                long j7 = this.j;
                this.i = true;
                Object objA3 = nq00Var.a(remoteModelId, remoteAttributeId, j7, this);
                return objA3 == vo6Var10 ? vo6Var10 : objA3;
            case 11:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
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
                nq00 nq00Var2 = (nq00) ((hys) this.k).c;
                String remoteModelId2 = mq00.TrailReviews.getRemoteModelId();
                String remoteAttributeId2 = lq00.ReviewComment.getRemoteAttributeId();
                long j8 = this.j;
                this.i = true;
                Object objA4 = nq00Var2.a(remoteModelId2, remoteAttributeId2, j8, this);
                return objA4 == vo6Var11 ? vo6Var11 : objA4;
            case 12:
                long j9 = this.j;
                rs00 rs00Var = (rs00) this.k;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    qt4 qt4Var = rs00Var.b;
                    this.i = true;
                    objB2 = qt4Var.b(j9, this);
                    if (objB2 == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB2 = obj;
                }
                nt4 nt4Var = (nt4) objB2;
                wcj wcjVar = rs00Var.d;
                wcjVar.getClass();
                nt4Var.getClass();
                if ((nt4Var instanceof kt4) && (me0VarX = nat.X(((kt4) nt4Var).a.c)) != null) {
                    wcjVar.a.b(new su4((String) null, String.valueOf(j9), me0VarX, (Boolean) null, 25));
                }
                rs00Var.a(new kii(j9), nt4Var, false);
                return Unit.a;
            case 13:
                long j10 = this.j;
                dl dlVar = (dl) this.k;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    this.i = true;
                    objP = dlVar.p(j10, this);
                    if (objP == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objP = obj;
                }
                puq puqVar = (puq) objP;
                e6x e6xVar = (e6x) dlVar.h;
                do {
                    value = e6xVar.getValue();
                    su00VarA = (su00) value;
                    v30 v30Var2 = su00VarA.c;
                    if (v30Var2 == null ? false : v30.b(v30Var2.a, j10)) {
                        su00VarA = su00.a(su00VarA, null, null, puqVar, 7);
                    }
                } while (!e6xVar.k(value, su00VarA));
                return Unit.a;
            case 14:
                UserContentListActivity userContentListActivity = (UserContentListActivity) this.k;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    s7s s7sVar = userContentListActivity.A;
                    if (s7sVar == null) {
                        Intrinsics.l("recorderContentManager");
                        throw null;
                    }
                    long j11 = this.j;
                    sgm sgmVar = sgm.MAP_CARD;
                    this.i = true;
                    objQ = ((r7s) s7sVar).q(j11, sgmVar, this);
                    if (objQ == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objQ = obj;
                }
                if (((Boolean) objQ).booleanValue()) {
                    gn.g(userContentListActivity, mm0.Unknown, null, null, 122);
                }
                return Unit.a;
            default:
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    qf30 qf30Var = (qf30) this.k;
                    pw7 pw7Var = qf30Var.s;
                    z2s z2sVar = qf30Var.r;
                    long j12 = this.j;
                    this.i = true;
                    pw7Var.getClass();
                    n2s n2sVar = (n2s) z2sVar.a.getValue();
                    if (!n2sVar.a) {
                        n2sVar = null;
                    }
                    if (n2sVar == null) {
                        objA = Unit.a;
                    } else {
                        float f = z2sVar.i().a;
                        if (f - fuu.a(n2sVar.b) < 0.05f) {
                            qzw qzwVarB0 = uq50.b0(400.0f, 5, null);
                            ske skeVarD = z2sVar.d();
                            if (skeVarD == null || (objA = rf30.a(z2sVar, cb60.D(skeVarD.b), 0L, qzwVarB0, this, 2)) != obj4) {
                                objA = Unit.a;
                            }
                            if (objA != obj4) {
                                objA = Unit.a;
                            }
                        } else {
                            objA = rf30.a(z2sVar, f, j12, null, this, 4);
                            if (objA != obj4) {
                                objA = Unit.a;
                            }
                        }
                    }
                    if (objA == obj4) {
                        return obj4;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uds(o84 o84Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = o84Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uds(long j, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.j = j;
    }
}
