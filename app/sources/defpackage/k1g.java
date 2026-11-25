package defpackage;

import com.qazaqtour.qazaqtour.track.util.NoRouteLoaded;
import com.qazaqtour.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k1g extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1g(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                k1g k1gVar = new k1g((Continuation) obj3, obj4, (byte) 0);
                k1gVar.j = (add) obj;
                k1gVar.k = obj2;
                return k1gVar.invokeSuspend(Unit.a);
            case 1:
                k1g k1gVar2 = new k1g((Continuation) obj3, obj4, (byte) 1);
                k1gVar2.j = (add) obj;
                k1gVar2.k = obj2;
                return k1gVar2.invokeSuspend(Unit.a);
            case 2:
                k1g k1gVar3 = new k1g((Continuation) obj3, obj4, (byte) 2);
                k1gVar3.j = (add) obj;
                k1gVar3.k = obj2;
                return k1gVar3.invokeSuspend(Unit.a);
            case 3:
                k1g k1gVar4 = new k1g((Continuation) obj3, obj4, (byte) 3);
                k1gVar4.j = (add) obj;
                k1gVar4.k = obj2;
                return k1gVar4.invokeSuspend(Unit.a);
            case 4:
                k1g k1gVar5 = new k1g((Continuation) obj3, obj4, (byte) 4);
                k1gVar5.j = (add) obj;
                k1gVar5.k = obj2;
                return k1gVar5.invokeSuspend(Unit.a);
            case 5:
                k1g k1gVar6 = new k1g((Continuation) obj3, obj4, (byte) 5);
                k1gVar6.j = (add) obj;
                k1gVar6.k = obj2;
                return k1gVar6.invokeSuspend(Unit.a);
            case 6:
                k1g k1gVar7 = new k1g((Continuation) obj3, obj4, (byte) 6);
                k1gVar7.j = (add) obj;
                k1gVar7.k = obj2;
                return k1gVar7.invokeSuspend(Unit.a);
            case 7:
                k1g k1gVar8 = new k1g((Continuation) obj3, obj4, (byte) 7);
                k1gVar8.j = (add) obj;
                k1gVar8.k = obj2;
                return k1gVar8.invokeSuspend(Unit.a);
            case 8:
                k1g k1gVar9 = new k1g((Continuation) obj3, obj4, (byte) 8);
                k1gVar9.j = (add) obj;
                k1gVar9.k = obj2;
                return k1gVar9.invokeSuspend(Unit.a);
            case 9:
                k1g k1gVar10 = new k1g((Continuation) obj3, obj4, (byte) 9);
                k1gVar10.j = (add) obj;
                k1gVar10.k = obj2;
                return k1gVar10.invokeSuspend(Unit.a);
            case 10:
                k1g k1gVar11 = new k1g((Continuation) obj3, obj4, (byte) 10);
                k1gVar11.j = (add) obj;
                k1gVar11.k = (Object[]) obj2;
                return k1gVar11.invokeSuspend(Unit.a);
            case 11:
                k1g k1gVar12 = new k1g((Continuation) obj3, obj4, (byte) 11);
                k1gVar12.j = (add) obj;
                k1gVar12.k = obj2;
                return k1gVar12.invokeSuspend(Unit.a);
            case 12:
                k1g k1gVar13 = new k1g((Continuation) obj3, obj4, (byte) 12);
                k1gVar13.j = (add) obj;
                k1gVar13.k = obj2;
                return k1gVar13.invokeSuspend(Unit.a);
            case 13:
                k1g k1gVar14 = new k1g((Continuation) obj3, (plm) obj4, HttpConstants.CR);
                k1gVar14.j = (add) obj;
                k1gVar14.k = obj2;
                return k1gVar14.invokeSuspend(Unit.a);
            case 14:
                k1g k1gVar15 = new k1g((Continuation) obj3, obj4, (byte) 14);
                k1gVar15.j = (add) obj;
                k1gVar15.k = obj2;
                return k1gVar15.invokeSuspend(Unit.a);
            case 15:
                k1g k1gVar16 = new k1g(obj4, (Continuation) obj3, (byte) 15);
                k1gVar16.j = (add) obj;
                k1gVar16.k = (Throwable) obj2;
                return k1gVar16.invokeSuspend(Unit.a);
            case 16:
                k1g k1gVar17 = new k1g((Continuation) obj3, obj4, (byte) 16);
                k1gVar17.j = (add) obj;
                k1gVar17.k = obj2;
                return k1gVar17.invokeSuspend(Unit.a);
            case 17:
                k1g k1gVar18 = new k1g((Continuation) obj3, obj4, (byte) 17);
                k1gVar18.j = (add) obj;
                k1gVar18.k = (Object[]) obj2;
                return k1gVar18.invokeSuspend(Unit.a);
            case 18:
                k1g k1gVar19 = new k1g((Continuation) obj3, obj4, (byte) 18);
                k1gVar19.j = (add) obj;
                k1gVar19.k = obj2;
                return k1gVar19.invokeSuspend(Unit.a);
            case 19:
                k1g k1gVar20 = new k1g((Continuation) obj3, obj4, (byte) 19);
                k1gVar20.j = (add) obj;
                k1gVar20.k = obj2;
                return k1gVar20.invokeSuspend(Unit.a);
            case 20:
                k1g k1gVar21 = new k1g((Continuation) obj3, obj4, (byte) 20);
                k1gVar21.j = (add) obj;
                k1gVar21.k = obj2;
                return k1gVar21.invokeSuspend(Unit.a);
            case 21:
                k1g k1gVar22 = new k1g((Continuation) obj3, obj4, (byte) 21);
                k1gVar22.j = (add) obj;
                k1gVar22.k = obj2;
                return k1gVar22.invokeSuspend(Unit.a);
            case 22:
                k1g k1gVar23 = new k1g((Continuation) obj3, obj4, (byte) 22);
                k1gVar23.j = (add) obj;
                k1gVar23.k = obj2;
                return k1gVar23.invokeSuspend(Unit.a);
            case 23:
                k1g k1gVar24 = new k1g((Continuation) obj3, obj4, (byte) 23);
                k1gVar24.j = (add) obj;
                k1gVar24.k = obj2;
                return k1gVar24.invokeSuspend(Unit.a);
            case 24:
                k1g k1gVar25 = new k1g((Continuation) obj3, obj4, (byte) 24);
                k1gVar25.j = (add) obj;
                k1gVar25.k = (Object[]) obj2;
                return k1gVar25.invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                k1g k1gVar26 = new k1g((Continuation) obj3, obj4, (byte) 25);
                k1gVar26.j = (add) obj;
                k1gVar26.k = obj2;
                return k1gVar26.invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                k1g k1gVar27 = new k1g((Continuation) obj3, obj4, (byte) 26);
                k1gVar27.j = (add) obj;
                k1gVar27.k = obj2;
                return k1gVar27.invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                k1g k1gVar28 = new k1g(obj4, (Continuation) obj3, (byte) 27);
                k1gVar28.j = (add) obj;
                k1gVar28.k = (Throwable) obj2;
                return k1gVar28.invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                k1g k1gVar29 = new k1g((Continuation) obj3, obj4, (byte) 28);
                k1gVar29.j = (add) obj;
                k1gVar29.k = obj2;
                return k1gVar29.invokeSuspend(Unit.a);
            default:
                k1g k1gVar30 = new k1g(obj4, (Continuation) obj3, (byte) 29);
                k1gVar30.k = obj;
                k1gVar30.j = obj2;
                return k1gVar30.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        ycd ycdVarA;
        ycd gv6Var;
        boolean z;
        ycd gv6Var2;
        Object fhyVar;
        ycd ycdVarF0;
        byte b = this.h;
        byte b2 = 12;
        byte b3 = 16;
        byte b4 = 18;
        byte b5 = 7;
        byte b6 = 19;
        byte b7 = 10;
        byte b8 = 4;
        byte b9 = 5;
        byte b10 = 3;
        byte b11 = 2;
        Object obj2 = this.l;
        byte b12 = 11;
        byte b13 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                n1g n1gVar = (n1g) obj2;
                add addVar = (add) this.j;
                Object obj3 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((Number) obj3).intValue();
                    ced cedVar = new ced(new ucb(n1gVar.e.a(((Number) n1gVar.g.getValue()).longValue(), tmp.HoursContact), n1gVar, (byte) 24), new c2f((Object) n1gVar, continuation, (byte) 19));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, cedVar, this) == vo6Var) {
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
                add addVar2 = (add) this.j;
                Object obj4 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    tfg tfgVar = (tfg) obj4;
                    if (tfgVar.b.isEmpty()) {
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        ycdVarA = new gv6(aaaVar, (byte) 2);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : tfgVar.b) {
                            if (((b40) obj5).getLocalId() > 0) {
                                arrayList.add(obj5);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(b40.c.m29boximpl(b40.c.m30constructorimpl(((b40) it.next()).getLocalId())));
                        }
                        ycdVarA = ((rgg) obj2).h.a(CollectionsKt.Q0(arrayList2));
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, ycdVarA, this) == vo6Var2) {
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
                add addVar3 = (add) this.j;
                Object obj6 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ((Boolean) obj6).getClass();
                    dk9 dk9VarW = j740.w(ut3.N0(new a6h((xtx) obj2, (byte) 14)), x4h.q, j740.g);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    cn1.L(addVar3);
                    Object objCollect = dk9VarW.collect(new g96(addVar3, b8), this);
                    if (objCollect != vo6Var3) {
                        objCollect = Unit.a;
                    }
                    if (objCollect != vo6Var3) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var3) {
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
                add addVar4 = (add) this.j;
                Object obj7 = this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    ced cedVar2 = ((gyi) obj2).d.f;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar4, cedVar2, this) == vo6Var4) {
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
                p5j p5jVar = (p5j) obj2;
                add addVar5 = (add) this.j;
                Object obj8 = this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    Pair pair = (Pair) obj8;
                    String str = (String) pair.b;
                    qyi qyiVar = (qyi) pair.c;
                    if (str.length() > 0) {
                        gv6Var = new qm(p5jVar.j, p5jVar, str, b12);
                    } else if (qyiVar instanceof kyi) {
                        List list = (List) ((kyi) qyiVar).a;
                        vei veiVarB = a.b();
                        veiVarB.add(g7v.a);
                        if (!list.isEmpty()) {
                            veiVarB.add(new d7v(null));
                        }
                        List list2 = list;
                        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(new j7v((y3v) it2.next(), true, null));
                        }
                        veiVarB.addAll(arrayList3);
                        gv6Var = new gv6(new g5j(a.a(veiVarB)), (byte) 2);
                    } else {
                        gv6Var = new gv6(h5j.a, (byte) 2);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar5, gv6Var, this) == vo6Var5) {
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
                add addVar6 = (add) this.j;
                Object obj9 = this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    MapIdentifier mapIdentifier = (MapIdentifier) obj9;
                    ycd gv6Var3 = mapIdentifier == null ? new gv6(jtj.d, (byte) 2) : cn1.i(((jtj) obj2).c.b(mapIdentifier));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar6, gv6Var3, this) == vo6Var6) {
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
                add addVar7 = (add) this.j;
                Object obj10 = this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    ycd ubkVar = ((Boolean) obj10).booleanValue() ? new ubk(((j6b) ((p9b) obj2).d).g(ewk.h), b11) : new gv6(Boolean.FALSE, (byte) 2);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar7, ubkVar, this) == vo6Var7) {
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
                uql uqlVar = (uql) obj2;
                add addVar8 = (add) this.j;
                Object obj11 = this.k;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    b40 b40Var = (b40) obj11;
                    qm qmVar = new qm(j740.v(new s4j(uqlVar.o.e, b40Var, b7)), b40Var, uqlVar, (byte) 14);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar8, qmVar, this) == vo6Var8) {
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
                add addVar9 = (add) this.j;
                Object obj12 = this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    b40 b40Var2 = (b40) obj12;
                    ycd ycdVarB = b40Var2 != null ? ((n1m) obj2).f.b(b40Var2.getLocalId()) : new gv6(null, (byte) 2);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar9, ycdVarB, this) == vo6Var9) {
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
                p5m p5mVar = (p5m) obj2;
                add addVar10 = (add) this.j;
                Object obj13 = this.k;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    ((Boolean) obj13).getClass();
                    s4j s4jVar = new s4j(oo3.r(((pcz) p5mVar.b).H), p5mVar, b2);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar10, s4jVar, this) == vo6Var10) {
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
                add addVar11 = (add) this.j;
                Object[] objArr = (Object[]) this.k;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    Object obj14 = objArr[0];
                    obj14.getClass();
                    d7s d7sVar = (d7s) obj14;
                    Object obj15 = objArr[1];
                    obj15.getClass();
                    ypm ypmVar = (ypm) obj15;
                    Object obj16 = objArr[2];
                    obj16.getClass();
                    boolean zBooleanValue = ((Boolean) obj16).booleanValue();
                    Object obj17 = objArr[3];
                    obj17.getClass();
                    boolean zBooleanValue2 = ((Boolean) obj17).booleanValue();
                    Object obj18 = objArr[4];
                    obj18.getClass();
                    boolean zBooleanValue3 = ((Boolean) obj18).booleanValue();
                    Object obj19 = objArr[5];
                    obj19.getClass();
                    ab9 ab9Var = (ab9) obj19;
                    Object obj20 = objArr[6];
                    obj20.getClass();
                    boolean zBooleanValue4 = ((Boolean) obj20).booleanValue();
                    Object obj21 = objArr[7];
                    obj21.getClass();
                    a4u a4uVar = (a4u) obj21;
                    ifv ifvVar = (ifv) objArr[8];
                    Object obj22 = objArr[9];
                    obj22.getClass();
                    boolean zBooleanValue5 = ((Boolean) obj22).booleanValue();
                    Object obj23 = objArr[10];
                    obj23.getClass();
                    boolean zBooleanValue6 = ((Boolean) obj23).booleanValue();
                    Object obj24 = objArr[11];
                    obj24.getClass();
                    boolean zBooleanValue7 = ((Boolean) obj24).booleanValue();
                    Object obj25 = objArr[12];
                    obj25.getClass();
                    npm npmVarH = ((s6m) obj2).h(ypmVar, d7sVar, zBooleanValue, zBooleanValue2, zBooleanValue3, ab9Var, zBooleanValue4, a4uVar, ifvVar, zBooleanValue5, zBooleanValue6, zBooleanValue7, ((Boolean) obj25).booleanValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar11.emit(npmVarH, this) == vo6Var11) {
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
                add addVar12 = (add) this.j;
                Object obj26 = this.k;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    if (((eez) obj26).isRecording()) {
                        z = true;
                        gv6Var2 = new ucb(new ubk(((z9m) obj2).d.q0, b3), new e27(b10, continuation, true ? 1 : 0), b7);
                    } else {
                        z = true;
                        gv6Var2 = new gv6(null, (byte) 2);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = z;
                    if (uq50.B(addVar12, gv6Var2, this) == vo6Var12) {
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
                add addVar13 = (add) this.j;
                Object obj27 = this.k;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    ycd ycdVar = ((Boolean) obj27).booleanValue() ? ((com.qazaqtour.qazaqtour.ui.navigator.a) obj2).I1.e : w9a.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar13, ycdVar, this) == vo6Var13) {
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
                add addVar14 = (add) this.j;
                Object obj28 = this.k;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    nw3 nw3VarI = cn1.i(((plm) obj2).c.c((i43) obj28, null));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar14, nw3VarI, this) == vo6Var14) {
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
                add addVar15 = (add) this.j;
                Object obj29 = this.k;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    boolean zBooleanValue8 = ((Boolean) obj29).booleanValue();
                    ezn eznVar = new ezn(zBooleanValue8 ? ((gzn) obj2).a.q() : new gv6(y9a.b, (byte) 2), zBooleanValue8);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar15, eznVar, this) == vo6Var15) {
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
                add addVar16 = (add) this.j;
                Throwable th = (Throwable) this.k;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    tfj.h(((ofy) ((dgn) obj2).d).a(), "ObserveSavedTrailIds", "Saved trails flow failed; rendering with no saved state", th, null, null, 24);
                    jaa jaaVar = jaa.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar16.emit(jaaVar, this) == vo6Var16) {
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
                add addVar17 = (add) this.j;
                Object obj30 = this.k;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    fko fkoVar = (fko) obj2;
                    qm qmVar2 = new qm(new w8b(fkoVar.d, (byte) 3), fkoVar, (ZoneId) obj30, (byte) 17);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar17, qmVar2, this) == vo6Var17) {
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
                add addVar18 = (add) this.j;
                Object[] objArr2 = (Object[]) this.k;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    Object obj31 = objArr2[0];
                    Object obj32 = objArr2[1];
                    Object obj33 = objArr2[2];
                    Object obj34 = objArr2[3];
                    Object obj35 = objArr2[4];
                    Object obj36 = objArr2[5];
                    uws uwsVar = (uws) objArr2[6];
                    boolean zBooleanValue9 = ((Boolean) obj36).booleanValue();
                    vws vwsVar = (vws) obj35;
                    tfg tfgVar2 = (tfg) obj34;
                    ygy ygyVar = (ygy) obj33;
                    o6f o6fVar = (o6f) obj32;
                    qgy qgyVar = (qgy) obj31;
                    Object fhyVar2 = hhy.a;
                    if (zBooleanValue9) {
                        if (ygyVar != null) {
                            if (!(ygyVar instanceof wgy)) {
                                if (ygyVar instanceof vgy) {
                                    fhyVar2 = new fhy(qgyVar, ehy.NoSurfaceType);
                                } else {
                                    boolean z20 = ygyVar instanceof xgy;
                                    if (z20) {
                                        xgy xgyVar = z20 ? (xgy) ygyVar : null;
                                        if (qgyVar != null) {
                                            if (qgyVar instanceof ogy) {
                                                fhyVar = new ghy((ogy) qgyVar);
                                            } else if (qgyVar instanceof pgy) {
                                                usu usuVar = ((ipo) obj2).x;
                                                pgy pgyVar = (pgy) qgyVar;
                                                rux ruxVar = xgyVar != null ? xgyVar.b : null;
                                                usuVar.getClass();
                                                o6fVar.getClass();
                                                tfgVar2.getClass();
                                                if (ruxVar != null && (o6fVar instanceof n6f)) {
                                                    fhyVar2 = new ihy(pgyVar, (n6f) o6fVar, ruxVar, tfgVar2, vwsVar, uwsVar);
                                                } else if (o6fVar instanceof l6f) {
                                                    fhyVar2 = new fhy(pgyVar, ehy.NoKeyLoad);
                                                }
                                            } else if (qgyVar instanceof ngy) {
                                                fhyVar = new fhy(qgyVar, ehy.NoKeyLoad);
                                            }
                                            fhyVar2 = fhyVar;
                                        }
                                        k530.a();
                                        return null;
                                    }
                                }
                            }
                        }
                        k530.a();
                        return null;
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar18.emit(fhyVar2, this) == vo6Var18) {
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
                bqp bqpVar = (bqp) obj2;
                add addVar19 = (add) this.j;
                Object obj37 = this.k;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    ((Number) obj37).intValue();
                    ced cedVar3 = new ced(new d1o(bqpVar.e.a(((Number) bqpVar.g.getValue()).longValue(), tmp.PassesFees), bqpVar, (byte) 15), new xko(bqpVar, continuation, (byte) 22));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar19, cedVar3, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    add addVar20 = (add) this.j;
                    ((Number) this.k).intValue();
                    cgu cguVar = new cgu(new tqg((jbq) obj2, continuation, b3));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar20, cguVar, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                add addVar21 = (add) this.j;
                Object obj38 = this.k;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    ycd ycdVarN = ((erq) obj2).l.n(((v30) obj38).a, new w3l(0.5d), zd10.a);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar21, ycdVarN, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                add addVar22 = (add) this.j;
                Object obj39 = this.k;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    d7s d7sVar2 = (d7s) obj39;
                    ycd gv6Var4 = d7sVar2.f == null ? new gv6(NoRouteLoaded.INSTANCE, (byte) 2) : new d1o(((r7s) obj2).m.e, d7sVar2, b4);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar22, gv6Var4, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                b9s b9sVar = (b9s) obj2;
                add addVar23 = (add) this.j;
                Object obj40 = this.k;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    boolean zBooleanValue10 = ((Boolean) obj40).booleanValue();
                    els elsVar = new els();
                    ycd ycdVarV = j740.v(new ycn(b9sVar.e.t(), b4));
                    r110 r110Var = b9sVar.c;
                    ycd[] ycdVarArr = {new d1o(new ced(j740.v(new vpn(new vpn(ut3.f0(ycdVarV, r110Var.k, r110Var.m, b9sVar.i.b, new a85(b9, continuation, b11)), b10), b8)), new q8s(b9sVar, continuation, (byte) 1), b11), elsVar, (byte) 19), new w2f(new ced(b9sVar.d.j, new q8s(b9sVar, continuation, (byte) 0), b11), (byte) 1)};
                    int i = ued.a;
                    hh4 hh4VarB = ued.b(w52.r(ycdVarArr));
                    riq riqVar = new riq(zBooleanValue10, b9sVar, (Continuation) null);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    cn1.L(addVar23);
                    Object objCollect2 = hh4VarB.collect(new s23(addVar23, riqVar, b9), this);
                    if (objCollect2 != vo6Var23) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 != vo6Var23) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                add addVar24 = (add) this.j;
                Object obj41 = this.k;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    ((Boolean) obj41).getClass();
                    dfs dfsVar = (dfs) obj2;
                    vpn vpnVar = new vpn(new d1o(new w8b(new ycn(dfsVar.x, (byte) 20), (byte) 3), dfsVar, (byte) 23), b5);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar24, vpnVar, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                add addVar25 = (add) this.j;
                Object[] objArr3 = (Object[]) this.k;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    Object obj42 = objArr3[0];
                    Object obj43 = objArr3[1];
                    Object obj44 = objArr3[2];
                    Object obj45 = objArr3[3];
                    Object obj46 = objArr3[4];
                    Object obj47 = objArr3[5];
                    Map map = (Map) obj44;
                    Map map2 = (Map) obj43;
                    pyi pyiVar = (pyi) obj42;
                    lst lstVar = new lst(pyiVar, map2, map, ((Boolean) obj45).booleanValue(), (wf9) obj46, ((Boolean) obj47).booleanValue(), (Map) objArr3[6]);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar25.emit(lstVar, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                add addVar26 = (add) this.j;
                Object obj48 = this.k;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    if (((Boolean) obj48).booleanValue()) {
                        zyt zytVar = (zyt) obj2;
                        ycdVarF0 = ut3.f0(zytVar.f, (ubk) zytVar.b.d, zytVar.g, zytVar.c.u(), new k95(b9, continuation, b11));
                    } else {
                        ycdVarF0 = new gv6(Boolean.FALSE, (byte) 2);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar26, ycdVarF0, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                add addVar27 = (add) this.j;
                Object obj49 = this.k;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    ((Boolean) obj49).getClass();
                    e6x e6xVar = ((shu) obj2).o;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    cn1.L(addVar27);
                    Object objCollect3 = e6xVar.collect(new g96(addVar27, b8), this);
                    if (objCollect3 != vo6Var27) {
                        objCollect3 = Unit.a;
                    }
                    if (objCollect3 != vo6Var27) {
                        objCollect3 = Unit.a;
                    }
                    if (objCollect3 == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                add addVar28 = (add) this.j;
                Throwable th2 = (Throwable) this.k;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    tfj.k(((osu) obj2).m.a(), "SavedTabDownloadsViewModel", "Failed to build download cards", th2, null, null, 24);
                    y9a y9aVar = y9a.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar28.emit(y9aVar, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                yuu yuuVar = (yuu) obj2;
                add addVar29 = (add) this.j;
                Object obj50 = this.k;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    e6x e6xVar2 = yuuVar.j;
                    e6x e6xVar3 = yuuVar.k;
                    jy1 jy1Var = new jy1(b10, continuation, b13);
                    sno snoVar = new sno(yuuVar, continuation, b6);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    cn1.L(addVar29);
                    Object objH = ln1.H(new s23(addVar29, snoVar, b9), new ted(jy1Var, continuation, b8), this, va6.e, new ycd[]{e6xVar2, e6xVar3});
                    Object obj51 = objH;
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        obj51 = Unit.a;
                    }
                    if (obj51 != vo6Var29) {
                        obj51 = Unit.a;
                    }
                    if (obj51 != vo6Var29) {
                        obj51 = Unit.a;
                    }
                    if (obj51 == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (z32) {
                    if (z32) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                Object obj52 = this.k;
                Object obj53 = this.j;
                this.k = null;
                this.i = true;
                Object objInvoke = ((y3e) obj2).invoke(obj52, obj53, this);
                return objInvoke == vo6Var30 ? vo6Var30 : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1g(Continuation continuation, Object obj, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }
}
