package defpackage;

import android.util.Log;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class egt extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ egt(boolean z, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new egt((fgt) obj2, continuation, (byte) 0);
            case 1:
                return new egt((kgt) obj2, continuation, (byte) 1);
            case 2:
                egt egtVar = new egt((bkt) obj2, continuation, (byte) 2);
                egtVar.i = ((Boolean) obj).booleanValue();
                return egtVar;
            case 3:
                return new egt((aot) obj2, continuation, (byte) 3);
            case 4:
                return new egt((ist) obj2, continuation, (byte) 4);
            case 5:
                return new egt((zyt) obj2, continuation, (byte) 5);
            case 6:
                return new egt((ge5) obj2, continuation, (byte) 6);
            case 7:
                return new egt(this.i, (SavedActivity) obj2, continuation, (byte) 7);
            case 8:
                return new egt((uku) obj2, continuation, (byte) 8);
            case 9:
                egt egtVar2 = new egt((mnu) obj2, continuation, (byte) 9);
                egtVar2.i = ((Boolean) obj).booleanValue();
                return egtVar2;
            case 10:
                return new egt(this.i, (iou) obj2, continuation, (byte) 10);
            case 11:
                return new egt((btu) obj2, continuation, (byte) 11);
            case 12:
                return new egt((yuu) obj2, continuation, (byte) 12);
            case 13:
                return new egt((gbv) obj2, continuation, HttpConstants.CR);
            case 14:
                egt egtVar3 = new egt((rgv) obj2, continuation, (byte) 14);
                long j = ((z1o) obj).a;
                return egtVar3;
            case 15:
                return new egt((blv) obj2, continuation, (byte) 15);
            case 16:
                return new egt((orv) obj2, continuation, (byte) 16);
            case 17:
                return new egt((String) obj2, continuation, (byte) 17);
            case 18:
                return new egt((ShareActivity) obj2, continuation, (byte) 18);
            case 19:
                return new egt((t7w) obj2, continuation, (byte) 19);
            case 20:
                return new egt((m45) obj2, continuation, (byte) 20);
            case 21:
                return new egt((d7x) obj2, continuation, (byte) 21);
            case 22:
                return new egt((qbx) obj2, continuation, (byte) 22);
            case 23:
                return new egt((xmx) obj2, continuation, (byte) 23);
            case 24:
                return new egt((s6w) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new egt((m8y) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new egt((x9y) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new egt((euw) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new egt((lly) obj2, continuation, (byte) 28);
            default:
                return new egt((udi) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((egt) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((egt) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                long j = ((z1o) obj).a;
                return new egt((rgv) this.j, (Continuation) obj2, (byte) 14).invokeSuspend(Unit.a);
            case 15:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((egt) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((egt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [mgl, xqi] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objK0;
        Object value;
        ggt ggtVarB6;
        myi myiVar;
        Object value2;
        ggt ggtVarB7;
        kyi kyiVar;
        Object objB;
        Object value3;
        aaa aaaVar;
        Object objO;
        Object obj2;
        Object value4;
        pkv pkvVar;
        Object value5;
        pkv pkvVar2;
        Object value6;
        pkv pkvVar3;
        Object objB2;
        Object objM;
        byte b = 16;
        byte b2 = 4;
        byte b3 = 2;
        int i = 3;
        byte b4 = 1;
        ?? r7 = 0;
        vf1VarC = null;
        vf1VarC = null;
        vf1 vf1VarC = null;
        switch (this.h) {
            case 0:
                fgt fgtVar = (fgt) this.j;
                hgt hgtVar = fgtVar.g;
                b6x b6xVar = fgtVar.c;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ast astVar = fgtVar.f;
                    long j = fgtVar.d;
                    this.i = true;
                    objK0 = ln1.K0(astVar.v, new wrt(astVar, j, null, (byte) 2), this);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                qyi qyiVar = (qyi) objK0;
                if (qyiVar != null) {
                    if (qyiVar instanceof kyi) {
                        b6xVar.getClass();
                        e6x e6xVar = b6xVar.c;
                        do {
                            value2 = e6xVar.getValue();
                            ggtVarB7 = fgtVar.U4();
                            kyiVar = new kyi(((g520) ((kyi) qyiVar).a).getRatingsBreakdown());
                            hgtVar.getClass();
                        } while (!e6xVar.k(value2, hgt.a(ggtVarB7, kyiVar)));
                    } else if (qyiVar instanceof myi) {
                        b6xVar.getClass();
                        e6x e6xVar2 = b6xVar.c;
                        do {
                            value = e6xVar2.getValue();
                            ggtVarB6 = fgtVar.U4();
                            myiVar = new myi(((myi) qyiVar).a);
                            hgtVar.getClass();
                        } while (!e6xVar2.k(value, hgt.a(ggtVarB6, myiVar)));
                    }
                }
                return Unit.a;
            case 1:
                kgt kgtVar = (kgt) this.j;
                Long l = kgtVar.d;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (l != null) {
                        y.a("ReviewCommentViewModel", "Fetching trail reviews for trailId = " + l);
                        xst xstVar = kgtVar.e;
                        long jLongValue = l.longValue();
                        this.i = true;
                        objB = ((gtt) xstVar).b(jLongValue, ttt.AllTrailsSort.getRequestParam(), 1, 30, this);
                        if (objB == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                    return Unit.a;
                }
                if (!z2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objB = obj;
                pyi pyiVar = (pyi) objB;
                if (pyiVar instanceof oyi) {
                    List list = ((yzs) ((oyi) pyiVar).a).a;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(bst.a((wzs) it.next()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (mbj.h0(((fet) obj3).getComment())) {
                            arrayList2.add(obj3);
                        }
                    }
                    List listF0 = CollectionsKt.F0(5, arrayList2);
                    r7 = listF0.isEmpty() ? 0 : listF0;
                    if (r7 != 0) {
                        kgtVar.i.k(r7);
                    }
                }
                return Unit.a;
            case 2:
                boolean z3 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z3) {
                    e6x e6xVar3 = ((bkt) this.j).a;
                    do {
                        value3 = e6xVar3.getValue();
                        aaaVar = aaa.b;
                        aaaVar.getClass();
                    } while (!e6xVar3.k(value3, aaaVar));
                }
                return Unit.a;
            case 3:
                aot aotVar = (aot) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ged gedVarQ = eo1.q(p9q.q(aotVar.e), 1);
                    vkm vkmVar = new vkm(aotVar, b);
                    this.i = true;
                    if (gedVarQ.collect(vkmVar, this) == vo6Var4) {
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
                    ist istVar = (ist) this.j;
                    e6x e6xVar4 = istVar.l;
                    g5t g5tVar = new g5t(istVar, r7, (byte) 9);
                    this.i = true;
                    if (uq50.r(e6xVar4, g5tVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    long j2 = zyt.j;
                    this.i = true;
                    if (cn1.J(j2, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                zyt zytVar = (zyt) this.j;
                int i2 = zyt.k;
                zytVar.a();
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
                ge5 ge5Var = (ge5) this.j;
                this.i = true;
                Object objS = ge5Var.s(this);
                return objS == vo6Var7 ? vo6Var7 : objS;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!this.i) {
                    SavedActivity savedActivity = (SavedActivity) this.j;
                    int i3 = SavedActivity.y1;
                    osu osuVar = (osu) savedActivity.X.getValue();
                    if (osuVar.s) {
                        byte b5 = 0;
                        osuVar.s = false;
                        unm unmVar = osuVar.n;
                        unmVar.getClass();
                        ((hz0) unmVar.c).b(new mo9(mh0.List));
                        y1x y1xVar = osuVar.x;
                        if (y1xVar != null) {
                            y1xVar.a(null);
                        }
                        osuVar.x = ln1.f0(a930.G(osuVar), null, null, new nsu(b5, osuVar, r7), 3);
                    }
                }
                return Unit.a;
            case 8:
                uku ukuVar = (uku) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    nfd nfdVar = new nfd(ukuVar.k, ((zif) ukuVar.h).a(nee.b), new mm(i, r7, b2));
                    ep5 ep5Var = new ep5(ukuVar, null);
                    this.i = true;
                    if (uq50.r(nfdVar, ep5Var, this) == vo6Var9) {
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
                boolean z9 = this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z9) {
                    ((mnu) this.j).y();
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!this.i) {
                    ((epu) ((iou) this.j)).a();
                }
                return Unit.a;
            case 11:
                btu btuVar = (btu) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    ycd ycdVarE = btuVar.c.e();
                    this.i = true;
                    objO = cn3.O(ycdVarE, this);
                    if (objO == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objO = obj;
                }
                List list2 = (List) objO;
                if (list2 != null) {
                    btuVar.d.b(new vmu(list2.size()));
                }
                return Unit.a;
            case 12:
                yuu yuuVar = (yuu) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    byte b6 = 28;
                    w8b w8bVar = new w8b(ued.c(new ced(yuuVar.i, new cb9(b3, r7, b6)), new k1g((Continuation) r7, yuuVar, b6)), (byte) 3);
                    jit jitVar = new jit(yuuVar, (Continuation) r7, b);
                    this.i = true;
                    if (uq50.r(w8bVar, jitVar, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    gbv gbvVar = (gbv) this.j;
                    this.i = true;
                    if (gbvVar.v0(this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                rgv rgvVar = (rgv) this.j;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    Pair pairE = rgvVar.e();
                    if (pairE != null) {
                        vf1 vf1Var = (vf1) pairE.b;
                        long j3 = ((tny) pairE.c).a;
                        pfq pfqVar = rgvVar.w;
                        if (pfqVar != null) {
                            this.i = true;
                            Object objC = pfqVar.c(vf1Var, j3, this);
                            if (objC != vo6Var15) {
                                objC = Unit.a;
                            }
                            if (objC == vo6Var15) {
                                return vo6Var15;
                            }
                        }
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                blv blvVar = (blv) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    wde wdeVar = blvVar.c;
                    this.i = true;
                    Object objA = wdeVar.a(this);
                    if (objA == vo6Var16) {
                        return vo6Var16;
                    }
                    obj2 = objA;
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                e6x e6xVar5 = blvVar.m;
                Throwable thB = gct.b(obj2);
                if (thB == null) {
                    wj4 wj4Var = (wj4) obj2;
                    if (Intrinsics.f(wj4Var, vj4.a)) {
                        do {
                            value6 = e6xVar5.getValue();
                            pkvVar3 = new pkv(ckv.a);
                            ((clv) value6).getClass();
                        } while (!e6xVar5.k(value6, new clv(pkvVar3)));
                    } else {
                        if (!(wj4Var instanceof uj4)) {
                            k530.a();
                            return null;
                        }
                        if (((uj4) wj4Var).a.contains(gee.COURSE_IMPORT)) {
                            do {
                                value5 = e6xVar5.getValue();
                                pkvVar2 = new pkv(gkv.a);
                                ((clv) value5).getClass();
                            } while (!e6xVar5.k(value5, new clv(pkvVar2)));
                            ln1.f0(a930.G(blvVar), null, null, new g5t(blvVar, r7, (byte) 26), 3);
                        } else {
                            do {
                                value4 = e6xVar5.getValue();
                                pkvVar = new pkv(ekv.a);
                                ((clv) value4).getClass();
                            } while (!e6xVar5.k(value4, new clv(pkvVar)));
                        }
                    }
                } else {
                    blv.C6(blvVar, "permission check failed", thB, 1);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    orv orvVar = (orv) this.j;
                    nrv nrvVar = orvVar.d;
                    vkm vkmVar2 = new vkm(orvVar, (byte) 18);
                    this.i = true;
                    if (nrvVar.collect(vkmVar2, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    r4d r4dVar = r4d.a;
                    this.i = true;
                    objB2 = r4dVar.b(this);
                    if (objB2 == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB2 = obj;
                }
                Collection<up6> collectionValues = ((Map) objB2).values();
                String str = (String) this.j;
                for (up6 up6Var : collectionValues) {
                    gtv gtvVar = new gtv(str);
                    up6Var.getClass();
                    String str2 = "App Quality Sessions session changed: " + gtvVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str2, null);
                    }
                    rt60 rt60Var = up6Var.b;
                    synchronized (rt60Var) {
                        if (!Objects.equals((String) rt60Var.d, str)) {
                            rt60.w((lxc) rt60Var.b, (String) rt60Var.c, str);
                            rt60Var.d = str;
                        }
                        break;
                    }
                    Log.d("SessionLifecycleClient", "Notified " + ftv.CRASHLYTICS + " of new session " + str);
                }
                return Unit.a;
            case 18:
                ShareActivity shareActivity = (ShareActivity) this.j;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    int i4 = ShareActivity.I;
                    m4w m4wVar = ((ok00) shareActivity.C.getValue()).l;
                    gx1 gx1Var = new gx1(shareActivity, (byte) 6);
                    this.i = true;
                    m4wVar.getClass();
                    if (m4w.m(m4wVar, gx1Var, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    t7w t7wVar = (t7w) this.j;
                    this.i = true;
                    Object objB3 = hb1.b(t7wVar.g, new Float(1.0f), t7wVar.a, null, this, 12);
                    Object obj4 = objB3;
                    if (objB3 != vo6Var20) {
                        obj4 = Unit.a;
                    }
                    if (obj4 == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (z19) {
                    if (z19) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                tq1 tq1Var = (tq1) ((m45) this.j).h;
                this.i = true;
                Object objB4 = tq1Var.b(this);
                return objB4 == vo6Var21 ? vo6Var21 : objB4;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    d7x d7xVar = (d7x) this.j;
                    g1s g1sVar = d7xVar.h;
                    vkm vkmVar3 = new vkm(d7xVar, (byte) 21);
                    this.i = true;
                    Object objCollect = g1sVar.b.collect(new g96(vkmVar3, b2), this);
                    if (objCollect != vo6Var22) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                qbx qbxVar = (qbx) this.j;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new lbx(qbxVar, b3));
                    gx1 gx1Var2 = new gx1(qbxVar, (byte) 7);
                    this.i = true;
                    if (cguVarN0.collect(gx1Var2, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    cjx cjxVar = ((xmx) this.j).f;
                    this.i = true;
                    if (cjxVar.d(this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    vu9 vu9Var = wu9.c;
                    long jG0 = bb20.G0(500, cv9.MILLISECONDS);
                    this.i = true;
                    if (cn1.J(jG0, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((s6w) this.j).a(f7w.Hidden);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    ycd data = ((m8y) this.j).b.getData();
                    this.i = true;
                    objM = cn3.M(data, this);
                    if (objM == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM = obj;
                }
                return Boolean.valueOf(Intrinsics.f(((ghl) objM).c(m8y.d), Boolean.TRUE));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                x9y x9yVar = (x9y) this.j;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    atu atuVar = new atu(x9yVar.d.u(), b4);
                    vkm vkmVar4 = new vkm(x9yVar, (byte) 25);
                    this.i = true;
                    if (atuVar.collect(vkmVar4, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    r8f r8fVar = (r8f) ((euw) this.j).d;
                    this.i = true;
                    Object objI = r8fVar.a.i(ghu.h, this);
                    if (objI != vo6Var28) {
                        objI = Unit.a;
                    }
                    if (objI == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                lly llyVar = (lly) this.j;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    if (!tny.c(llyVar.l().b) && llyVar.h() && !(llyVar.f instanceof lqp)) {
                        vf1VarC = ha20.c(llyVar.l());
                        vf1 vf1VarE = ha20.e(llyVar.l(), llyVar.l().a.c.length());
                        vf1 vf1VarD = ha20.d(llyVar.l(), llyVar.l().a.c.length());
                        tf1 tf1Var = new tf1(vf1VarE);
                        tf1Var.c(vf1VarD);
                        vf1 vf1VarI = tf1Var.i();
                        int iF = tny.f(llyVar.l().b);
                        llyVar.c.invoke(lly.b(vf1VarI, uny.a(iF, iF)));
                        llyVar.r(rhf.None);
                        llyVar.a.e = true;
                    }
                    if (vf1VarC == null) {
                        return Unit.a;
                    }
                    tq4 tq4Var = llyVar.h;
                    if (tq4Var != null) {
                        sq4 sq4VarJ = uwm.J(vf1VarC);
                        this.i = true;
                        i31 i31Var = ((h31) tq4Var).a;
                        if (sq4VarJ == null) {
                            zvz.C(i31Var.a());
                        } else {
                            i31Var.a().setPrimaryClip(sq4VarJ.a());
                        }
                        if (Unit.a == vo6Var29) {
                            return vo6Var29;
                        }
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    udi udiVar = (udi) this.j;
                    this.i = true;
                    udiVar.getClass();
                    vo6 vo6VarM = m4w.m(udiVar.a.a, new tcb(new ygl(), udiVar, (byte) 22), this);
                    Object obj5 = vo6VarM;
                    if (vo6VarM != vo6Var30) {
                        obj5 = Unit.a;
                    }
                    if (obj5 == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ egt(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
