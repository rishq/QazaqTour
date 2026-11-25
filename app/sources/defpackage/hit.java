package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.mapbox.bindgen.Value;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hit implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Serializable n;

    public /* synthetic */ hit(prt prtVar, nyr nyrVar, Function0 function0, myr myrVar, Function1 function1, Function1 function2, Function0 function3, wbq wbqVar, Function1 function4, ib30 ib30Var, Function1 function5, LinkedHashMap linkedHashMap) {
        this.c = prtVar;
        this.d = nyrVar;
        this.e = function0;
        this.g = myrVar;
        this.h = function1;
        this.i = function2;
        this.f = function3;
        this.l = wbqVar;
        this.j = function4;
        this.m = ib30Var;
        this.k = function5;
        this.n = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x024a  */
    /* JADX WARN: Type inference failed for: r10v15, types: [iit] */
    /* JADX WARN: Type inference failed for: r11v14, types: [iit] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        myr myrVar;
        Function0 function0;
        Iterator it;
        wbq wbqVar;
        prt prtVar;
        LinkedHashMap linkedHashMap;
        byte b = this.b;
        Serializable serializable = this.n;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        Object obj9 = this.f;
        Object obj10 = this.e;
        Object obj11 = this.d;
        Object obj12 = this.c;
        switch (b) {
            case 0:
                prt prtVar2 = (prt) obj12;
                nyr nyrVar = (nyr) obj11;
                final Function0 function1 = (Function0) obj10;
                myr myrVar2 = (myr) obj8;
                final Function1 function2 = (Function1) obj7;
                final Function1 function3 = (Function1) obj6;
                Function0 function4 = (Function0) obj9;
                wbq wbqVar2 = (wbq) obj3;
                final Function1 function5 = (Function1) obj5;
                ib30 ib30Var = (ib30) obj2;
                Function1 function6 = (Function1) obj4;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) serializable;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                List list = prtVar2.d;
                v2y v2yVar = prtVar2.p;
                v2y v2yVar2 = prtVar2.o;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    v2y v2yVar3 = v2yVar2;
                    rpt rptVar = (rpt) it2.next();
                    v2y v2yVar4 = v2yVar;
                    boolean z = rptVar instanceof ppt;
                    l7l l7lVar = l7l.b;
                    if (z) {
                        bpy bpyVar = new bpy(R.string.review_rating);
                        zfx.b.getClass();
                        swi.K(m0iVar, bpyVar, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, y29.E, 5));
                        git gitVar = new git(function1, nyrVar, myrVar2, function2);
                        git gitVar2 = new git(function1, myrVar2, function2, nyrVar);
                        myrVar = myrVar2;
                        it = it2;
                        wrr wrrVar = new wrr(function1, function3, function4, (byte) 7);
                        nyrVar.getClass();
                        function0 = function4;
                        m0i.e(m0iVar, null, null, new gh5(true, -1664915340, new ggm(nyrVar, gitVar, gitVar2, HttpConstants.CR)), 3);
                        if (nyrVar.i != 0) {
                            IntRange intRange = new IntRange(1, 2, 1);
                            Integer num = nyrVar.b;
                            if (num != null && intRange.n(num.intValue())) {
                                m0i.e(m0iVar, null, null, new gh5(true, -489502215, new pqg((Object) wrrVar, (byte) 24)), 3);
                            }
                        }
                        prtVar = prtVar2;
                        linkedHashMap = linkedHashMap2;
                        wbqVar = wbqVar2;
                    } else {
                        myrVar = myrVar2;
                        function0 = function4;
                        it = it2;
                        byte b2 = 8;
                        if (rptVar instanceof npt) {
                            Set set = wbqVar2.b;
                            final byte b3 = 0;
                            ?? r10 = new Function1() { // from class: iit
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    byte b4 = b3;
                                    Function1 function7 = function2;
                                    Function1 function8 = function5;
                                    Function0 function9 = function1;
                                    qt qtVar = (qt) obj13;
                                    switch (b4) {
                                        case 0:
                                            qtVar.getClass();
                                            function9.invoke();
                                            function8.invoke(new l7q(qtVar));
                                            function7.invoke(new fkt(qtVar));
                                            break;
                                        default:
                                            qtVar.getClass();
                                            function9.invoke();
                                            function8.invoke(tet.a);
                                            function7.invoke(new f7q(qtVar));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            final byte b4 = 1;
                            ?? r11 = new Function1() { // from class: iit
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    byte b5 = b4;
                                    Function1 function7 = function5;
                                    Function1 function8 = function3;
                                    Function0 function9 = function1;
                                    qt qtVar = (qt) obj13;
                                    switch (b5) {
                                        case 0:
                                            qtVar.getClass();
                                            function9.invoke();
                                            function8.invoke(new l7q(qtVar));
                                            function7.invoke(new fkt(qtVar));
                                            break;
                                        default:
                                            qtVar.getClass();
                                            function9.invoke();
                                            function8.invoke(tet.a);
                                            function7.invoke(new f7q(qtVar));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wrr wrrVar2 = new wrr(function1, function3, function5, (byte) 8);
                            boolean z2 = wbqVar2.c && set.isEmpty();
                            s80 s80Var = new s80(function1, function5, (byte) 4);
                            set.getClass();
                            wbqVar = wbqVar2;
                            bpy bpyVar2 = new bpy(R.string.review_photos);
                            zfx.b.getClass();
                            swi.K(m0iVar, bpyVar2, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, y29.E, 5));
                            m0i.e(m0iVar, null, null, new gh5(true, 175864923, new wjb(set, (iit) r10, (iit) r11, wrrVar2, z2, s80Var)), 3);
                        } else {
                            wbqVar = wbqVar2;
                            if (rptVar instanceof qpt) {
                                bpy bpyVar3 = new bpy(R.string.review_tips_and_insights);
                                zfx.b.getClass();
                                swi.K(m0iVar, bpyVar3, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, y29.E, 5));
                                o7l o7lVarG = phw.g(l7lVar, 100.0f);
                                i4g i4gVar = new i4g(function6, function2, (byte) 6);
                                o7lVarG.getClass();
                                ib30Var.getClass();
                                m0i.e(m0iVar, null, null, new gh5(true, -1538261422, new ggm(ib30Var, o7lVarG, i4gVar, (byte) 18)), 3);
                            } else if (Intrinsics.f(rptVar, lpt.a)) {
                                bpy bpyVar4 = new bpy(R.string.review_conditions);
                                zfx.b.getClass();
                                swi.K(m0iVar, bpyVar4, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, y29.E, 5));
                                m0i.e(m0iVar, null, null, new gh5(true, -237511388, new pk(((rqt) v2yVar3.getValue()).b, ((rqt) v2yVar3.getValue()).a, new s80(function1, function2, (byte) 1), b2)), 3);
                            } else if (Intrinsics.f(rptVar, mpt.a)) {
                                bpy bpyVar5 = new bpy(R.string.review_difficulty);
                                zfx.b.getClass();
                                swi.K(m0iVar, bpyVar5, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, y29.E, 5));
                                m0i.e(m0iVar, null, null, new gh5(true, 1629416932, new kzh(((pht) v2yVar4.getValue()).a, ((pht) v2yVar4.getValue()).b, new qks(function1, function2, linkedHashMap2, (byte) 3), l7lVar)), 3);
                            } else {
                                if (!Intrinsics.f(rptVar, opt.a)) {
                                    k530.a();
                                    return null;
                                }
                                bpy bpyVar6 = new bpy(R.string.review_compose_parking_access);
                                zfx.b.getClass();
                                swi.K(m0iVar, bpyVar6, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, y29.E, 5));
                                final wnt wntVar = (wnt) prtVar2.q.getValue();
                                final s80 s80Var2 = new s80(function1, function2, (byte) 2);
                                final s80 s80Var3 = new s80(function1, function2, (byte) 3);
                                final qks qksVar = new qks(function1, prtVar2, function2, (byte) 4);
                                wntVar.getClass();
                                prtVar = prtVar2;
                                m0i.e(m0iVar, null, null, u8o.n, 3);
                                final byte b5 = 0;
                                linkedHashMap = linkedHashMap2;
                                final byte b6 = 1;
                                m0i.e(m0iVar, null, null, new gh5(true, 114941642, new y3e() { // from class: unp
                                    @Override // defpackage.y3e
                                    public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                        byte b7 = b5;
                                        wnt wntVar2 = wntVar;
                                        switch (b7) {
                                            case 0:
                                                exh exhVar = (exh) obj13;
                                                rk5 rk5Var = (rk5) obj14;
                                                int iIntValue = ((Integer) obj15).intValue();
                                                exhVar.getClass();
                                                if ((iIntValue & 6) == 0) {
                                                    iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
                                                }
                                                wce wceVar = (wce) rk5Var;
                                                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                    egc egcVar = egc.j;
                                                    zfx.b.getClass();
                                                    egcVar.r(wntVar2.a, exh.a(exhVar, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7), s80Var2, wntVar2.b, null, wceVar, 1572864, 36);
                                                } else {
                                                    wceVar.w0();
                                                }
                                                break;
                                            case 1:
                                                exh exhVar2 = (exh) obj13;
                                                rk5 rk5Var2 = (rk5) obj14;
                                                int iIntValue2 = ((Integer) obj15).intValue();
                                                exhVar2.getClass();
                                                if ((iIntValue2 & 6) == 0) {
                                                    iIntValue2 |= ((wce) rk5Var2).h(exhVar2) ? 4 : 2;
                                                }
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                    egc egcVar2 = egc.j;
                                                    zfx.b.getClass();
                                                    egcVar2.A(wntVar2.c, exh.a(exhVar2, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7), (jl4) CollectionsKt.V(wntVar2.d), s80Var2, null, wceVar2, 1572864, 36);
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                break;
                                            default:
                                                exh exhVar3 = (exh) obj13;
                                                rk5 rk5Var3 = (rk5) obj14;
                                                int iIntValue3 = ((Integer) obj15).intValue();
                                                exhVar3.getClass();
                                                if ((iIntValue3 & 6) == 0) {
                                                    iIntValue3 |= ((wce) rk5Var3).h(exhVar3) ? 4 : 2;
                                                }
                                                wce wceVar3 = (wce) rk5Var3;
                                                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                    ss4 ss4Var = ss4.l;
                                                    zfx.b.getClass();
                                                    o7l o7lVarA = exh.a(exhVar3, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7);
                                                    tfg tfgVar = wntVar2.e;
                                                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                                                    Iterator it3 = tfgVar.b.iterator();
                                                    while (it3.hasNext()) {
                                                        arrayList.add(((tnp) it3.next()).a);
                                                    }
                                                    tfg tfgVarC0 = isg.c0(arrayList);
                                                    tnp tnpVar = wntVar2.f;
                                                    ss4Var.r(tfgVarC0, o7lVarA, null, false, tnpVar != null ? tnpVar.a : null, s80Var2, wceVar3, 0, 12);
                                                } else {
                                                    wceVar3.w0();
                                                }
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                }), 3);
                                m0i.e(m0iVar, null, null, u8o.o, 3);
                                m0i.e(m0iVar, null, null, new gh5(true, -671056248, new y3e() { // from class: unp
                                    @Override // defpackage.y3e
                                    public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                        byte b7 = b6;
                                        wnt wntVar2 = wntVar;
                                        switch (b7) {
                                            case 0:
                                                exh exhVar = (exh) obj13;
                                                rk5 rk5Var = (rk5) obj14;
                                                int iIntValue = ((Integer) obj15).intValue();
                                                exhVar.getClass();
                                                if ((iIntValue & 6) == 0) {
                                                    iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
                                                }
                                                wce wceVar = (wce) rk5Var;
                                                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                    egc egcVar = egc.j;
                                                    zfx.b.getClass();
                                                    egcVar.r(wntVar2.a, exh.a(exhVar, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7), s80Var3, wntVar2.b, null, wceVar, 1572864, 36);
                                                } else {
                                                    wceVar.w0();
                                                }
                                                break;
                                            case 1:
                                                exh exhVar2 = (exh) obj13;
                                                rk5 rk5Var2 = (rk5) obj14;
                                                int iIntValue2 = ((Integer) obj15).intValue();
                                                exhVar2.getClass();
                                                if ((iIntValue2 & 6) == 0) {
                                                    iIntValue2 |= ((wce) rk5Var2).h(exhVar2) ? 4 : 2;
                                                }
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                    egc egcVar2 = egc.j;
                                                    zfx.b.getClass();
                                                    egcVar2.A(wntVar2.c, exh.a(exhVar2, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7), (jl4) CollectionsKt.V(wntVar2.d), s80Var3, null, wceVar2, 1572864, 36);
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                break;
                                            default:
                                                exh exhVar3 = (exh) obj13;
                                                rk5 rk5Var3 = (rk5) obj14;
                                                int iIntValue3 = ((Integer) obj15).intValue();
                                                exhVar3.getClass();
                                                if ((iIntValue3 & 6) == 0) {
                                                    iIntValue3 |= ((wce) rk5Var3).h(exhVar3) ? 4 : 2;
                                                }
                                                wce wceVar3 = (wce) rk5Var3;
                                                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                    ss4 ss4Var = ss4.l;
                                                    zfx.b.getClass();
                                                    o7l o7lVarA = exh.a(exhVar3, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7);
                                                    tfg tfgVar = wntVar2.e;
                                                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                                                    Iterator it3 = tfgVar.b.iterator();
                                                    while (it3.hasNext()) {
                                                        arrayList.add(((tnp) it3.next()).a);
                                                    }
                                                    tfg tfgVarC0 = isg.c0(arrayList);
                                                    tnp tnpVar = wntVar2.f;
                                                    ss4Var.r(tfgVarC0, o7lVarA, null, false, tnpVar != null ? tnpVar.a : null, s80Var3, wceVar3, 0, 12);
                                                } else {
                                                    wceVar3.w0();
                                                }
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                }), 3);
                                m0i.e(m0iVar, null, null, u8o.p, 3);
                                tnp tnpVar = wntVar.f;
                                final byte b7 = 2;
                                m0i.e(m0iVar, Boolean.valueOf(tnpVar != null), null, new gh5(true, -1457054138, new y3e() { // from class: unp
                                    @Override // defpackage.y3e
                                    public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                        byte b8 = b7;
                                        wnt wntVar2 = wntVar;
                                        switch (b8) {
                                            case 0:
                                                exh exhVar = (exh) obj13;
                                                rk5 rk5Var = (rk5) obj14;
                                                int iIntValue = ((Integer) obj15).intValue();
                                                exhVar.getClass();
                                                if ((iIntValue & 6) == 0) {
                                                    iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
                                                }
                                                wce wceVar = (wce) rk5Var;
                                                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                    egc egcVar = egc.j;
                                                    zfx.b.getClass();
                                                    egcVar.r(wntVar2.a, exh.a(exhVar, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7), qksVar, wntVar2.b, null, wceVar, 1572864, 36);
                                                } else {
                                                    wceVar.w0();
                                                }
                                                break;
                                            case 1:
                                                exh exhVar2 = (exh) obj13;
                                                rk5 rk5Var2 = (rk5) obj14;
                                                int iIntValue2 = ((Integer) obj15).intValue();
                                                exhVar2.getClass();
                                                if ((iIntValue2 & 6) == 0) {
                                                    iIntValue2 |= ((wce) rk5Var2).h(exhVar2) ? 4 : 2;
                                                }
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                    egc egcVar2 = egc.j;
                                                    zfx.b.getClass();
                                                    egcVar2.A(wntVar2.c, exh.a(exhVar2, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7), (jl4) CollectionsKt.V(wntVar2.d), qksVar, null, wceVar2, 1572864, 36);
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                break;
                                            default:
                                                exh exhVar3 = (exh) obj13;
                                                rk5 rk5Var3 = (rk5) obj14;
                                                int iIntValue3 = ((Integer) obj15).intValue();
                                                exhVar3.getClass();
                                                if ((iIntValue3 & 6) == 0) {
                                                    iIntValue3 |= ((wce) rk5Var3).h(exhVar3) ? 4 : 2;
                                                }
                                                wce wceVar3 = (wce) rk5Var3;
                                                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                    ss4 ss4Var = ss4.l;
                                                    zfx.b.getClass();
                                                    o7l o7lVarA = exh.a(exhVar3, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, 0.0f, 13), null, 7);
                                                    tfg tfgVar = wntVar2.e;
                                                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                                                    Iterator it3 = tfgVar.b.iterator();
                                                    while (it3.hasNext()) {
                                                        arrayList.add(((tnp) it3.next()).a);
                                                    }
                                                    tfg tfgVarC0 = isg.c0(arrayList);
                                                    tnp tnpVar2 = wntVar2.f;
                                                    ss4Var.r(tfgVarC0, o7lVarA, null, false, tnpVar2 != null ? tnpVar2.a : null, qksVar, wceVar3, 0, 12);
                                                } else {
                                                    wceVar3.w0();
                                                }
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                }), 2);
                                if (tnpVar != null) {
                                    m0i.e(m0iVar, null, null, new gh5(true, 290876815, new pqg((Object) tnpVar, (byte) 19)), 3);
                                }
                            }
                        }
                        prtVar = prtVar2;
                        linkedHashMap = linkedHashMap2;
                    }
                    v2yVar = v2yVar4;
                    v2yVar2 = v2yVar3;
                    prtVar2 = prtVar;
                    linkedHashMap2 = linkedHashMap;
                    myrVar2 = myrVar;
                    it2 = it;
                    function4 = function0;
                    wbqVar2 = wbqVar;
                }
                return Unit.a;
            default:
                mf00 mf00Var = (mf00) obj12;
                String str = (String) obj2;
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                ((nqw) cyxVar.e).setValue(new peg(yg8.b0(new l4g((uex) obj11, (uex) obj10, (uex) obj9, (uex) obj8, (uex) obj7, (uex) obj6, (uex) obj5, (uex) obj4, (uex) obj3, (byte) 2)), null));
                y4c y4cVar = new y4c("case");
                y4c y4cVar2 = new y4c("==");
                jg3.l(p9d.TrailStatus, y4cVar2, "Closed");
                Unit unit = Unit.a;
                b5c b5cVarC = y4cVar2.c();
                ArrayList arrayList = y4cVar.b;
                arrayList.add(b5cVarC);
                y4cVar.h(str);
                y4c y4cVar3 = new y4c("==");
                y4cVar3.e(p9d.Viewed.getKey());
                y4cVar3.j(true);
                arrayList.add(y4cVar3.c());
                y4cVar.h(str);
                y4cVar.h((String) serializable);
                ((nqw) cyxVar.x0).setValue(new s05((Value) y4cVar.c()));
                if (mf00Var != null) {
                    tfg tfgVar = mf00Var.b;
                    tfg tfgVar2 = mf00Var.d;
                    List listJ = iz4.j(Double.valueOf(((Number) tfgVar2.b.get(0)).doubleValue() + ((Number) tfgVar.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar2.b.get(1)).doubleValue() + ((Number) tfgVar.b.get(1)).doubleValue()));
                    y4c y4cVar4 = new y4c("case");
                    y4cVar4.d(new j900((byte) 24));
                    y4cVar4.i(listJ);
                    y4cVar4.d(new j900((byte) 25));
                    y4cVar4.i(listJ);
                    y4cVar4.d(new j900((byte) 26));
                    y4cVar4.i(listJ);
                    y4cVar4.i(tfgVar);
                    Unit unit2 = Unit.a;
                    ((nqw) cyxVar.I).setValue(new ml9(y4cVar4.c()));
                    ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var.c)));
                }
                String key = p9d.Priority.getKey();
                key.getClass();
                b5c[] b5cVarArr = {new b5c(key)};
                y4c y4cVar5 = new y4c("get");
                y4cVar5.a(b5cVarArr[0]);
                ((nqw) cyxVar.t).setValue(new rl9((Value) y4cVar5.c()));
                return Unit.a;
        }
    }

    public /* synthetic */ hit(mf00 mf00Var, uex uexVar, uex uexVar2, uex uexVar3, uex uexVar4, uex uexVar5, uex uexVar6, uex uexVar7, uex uexVar8, uex uexVar9, String str, String str2) {
        this.c = mf00Var;
        this.d = uexVar;
        this.e = uexVar2;
        this.f = uexVar3;
        this.g = uexVar4;
        this.h = uexVar5;
        this.i = uexVar6;
        this.j = uexVar7;
        this.k = uexVar8;
        this.l = uexVar9;
        this.m = str;
        this.n = str2;
    }
}
