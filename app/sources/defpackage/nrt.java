package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.review.flow.ui.ReviewFlowConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nrt extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final cv5 d;
    public final sb60 e;
    public final hz0 f;
    public final qq2 g;
    public final tfj h;
    public final mr5 i;
    public final us5 j;
    public final nxe k;
    public final roe l;
    public final ReviewFlowConfig m;
    public final m4w n;
    public final m4w o;
    public final m4w p;

    public nrt(cv5 cv5Var, sb60 sb60Var, hz0 hz0Var, qq2 qq2Var, tfj tfjVar, mr5 mr5Var, us5 us5Var, nxe nxeVar, roe roeVar, spu spuVar) {
        hz0Var.getClass();
        tfjVar.getClass();
        nxeVar.getClass();
        roeVar.getClass();
        oit oitVar = new oit(null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 262143);
        y9a y9aVar = y9a.b;
        qr0 qr0Var = qr0.Unknown;
        w9w w9wVar = w9w.NOT_YET_PROMPTED;
        jaa jaaVar = jaa.b;
        rc0 rc0Var = new rc0(null, 0, null, qr0Var, null, w9wVar, null, null, jaaVar, null, null, y9aVar, jaaVar, jaaVar, null, 0, false);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        wra entries = xe9.getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : entries) {
            linkedHashMap.put(((xe9) obj).toInputGroup(), obj);
        }
        aaa aaaVar2 = aaa.b;
        aaaVar2.getClass();
        this.c = new b6x(new prt(oitVar, 0, y9aVar, rc0Var, aaaVar, linkedHashMap, aaaVar2, y9a.b, aaaVar2, aaaVar2, aaaVar2, aaaVar2, false));
        this.d = cv5Var;
        this.e = sb60Var;
        this.f = hz0Var;
        this.g = qq2Var;
        this.h = tfjVar;
        this.i = mr5Var;
        this.j = us5Var;
        this.k = nxeVar;
        this.l = roeVar;
        ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) spuVar.b.h("REVIEW_CONFIG");
        this.m = reviewFlowConfig == null ? ReviewFlowConfig.j : reviewFlowConfig;
        this.n = cn1.c(0, 0, null, 7);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.o = m4wVarC;
        this.p = m4wVarC;
        tfj.i(tfjVar, "ReviewViewModel", "Configuring review flow ViewModels on runtime", null, 12);
        ln1.f0(a930.G(this), null, null, new jrt(this, null), 3);
    }

    public final void B6(boolean z, boolean z2) {
        ln1.f0(a930.G(this), null, null, new hrt(this, z, z2, null), 3);
    }

    public final void C6() {
        Object value;
        prt prtVarU4;
        tfj.i(this.h, "ReviewViewModel", "Dismissing close dialog", null, 12);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((prt) b6xVar.U4()).getClass();
            prtVarU4 = U4();
            this.d.getClass();
        } while (!e6xVar.k(value, cv5.j(prtVarU4, false)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object D6(yk6 yk6Var) {
        krt krtVar;
        Object value;
        prt prtVarU4;
        cv5 cv5Var;
        ArrayList arrayList;
        if (yk6Var instanceof krt) {
            krtVar = (krt) yk6Var;
            int i = krtVar.j;
            if ((i & Level.ALL_INT) != 0) {
                krtVar.j = i - Level.ALL_INT;
            } else {
                krtVar = new krt(this, yk6Var);
            }
        } else {
            krtVar = new krt(this, yk6Var);
        }
        Object objC = krtVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = krtVar.j;
        if (i2 == 0) {
            hzg.W(objC);
            if (this.m.c != 0) {
                krtVar.j = 1;
                objC = this.l.c(krtVar);
                if (objC == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objC);
        wf9 wf9Var = (wf9) objC;
        if (wf9Var != null) {
            List list = wf9Var.b;
            Map map = wf9Var.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                List list2 = (List) entry.getValue();
                if (list2 != null) {
                    List list3 = list2;
                    arrayList = new ArrayList(jz4.q(10, list3));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new jl4(((vf9) it.next()).a, null));
                    }
                } else {
                    arrayList = null;
                }
                linkedHashMap.put(key, arrayList);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                te9 te9Var = xe9.Companion;
                Integer num = (Integer) entry2.getKey();
                te9Var.getClass();
                linkedHashMap2.put(te9.a(num), entry2.getValue());
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                if (((xe9) entry3.getKey()) != null) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                }
            }
            List list4 = list;
            int iA = rjk.a(jz4.q(10, list4));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(iA);
            for (Object obj : list4) {
                linkedHashMap4.put(new jl4(((vf9) obj).a, null), obj);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap(rjk.a(linkedHashMap4.size()));
            for (Map.Entry entry4 : linkedHashMap4.entrySet()) {
                linkedHashMap5.put(entry4.getKey(), ((vf9) entry4.getValue()).b);
            }
            b6x b6xVar = this.c;
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
                ((prt) b6xVar.U4()).getClass();
                prtVarU4 = U4();
                cv5Var = this.d;
                cv5Var.getClass();
                prtVarU4.getClass();
            } while (!e6xVar.k(value, prt.c(prtVarU4, null, null, null, null, linkedHashMap3, null, linkedHashMap5, null, null, null, false, 31487)));
            if (!U4().b.q.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list4) {
                    if (U4().b.q.contains(((vf9) obj2).b)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new jl4(((vf9) it2.next()).a, null));
                }
                while (true) {
                    Object value2 = e6xVar.getValue();
                    ((prt) b6xVar.U4()).getClass();
                    prt prtVarU5 = U4();
                    cv5Var.getClass();
                    prtVarU5.getClass();
                    oit oitVar = prtVarU5.b;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        String str = (String) prtVarU5.j.get((jl4) it3.next());
                        if (str != null) {
                            arrayList4.add(str);
                        }
                    }
                    ArrayList arrayList5 = arrayList3;
                    if (e6xVar.k(value2, prt.c(prtVarU5, oit.a(oitVar, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt.Q0(arrayList4), 131071), null, null, null, null, arrayList5, null, null, null, null, false, 32254))) {
                        break;
                    }
                    arrayList3 = arrayList5;
                }
            }
        }
        return Unit.a;
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: E6, reason: merged with bridge method [inline-methods] */
    public final prt U4() {
        return (prt) this.c.U4();
    }

    public final void F6(ift iftVar) {
        hsi m1nVar;
        hsi j1nVar;
        hsi h1nVar;
        tfj.i(this.h, "ReviewViewModel", "onAnalyticsEvent: event " + iftVar, null, 12);
        rc0 rc0Var = U4().e;
        Long l = rc0Var.a;
        String str = U4().b.i;
        if (iftVar instanceof ret) {
            h1nVar = new c1n(l, str);
        } else if (iftVar instanceof tet) {
            h1nVar = new e1n(l, str);
        } else {
            if (iftVar instanceof uet) {
                qq2 qq2Var = this.g;
                ((Boolean) qq2Var.a.getValue(qq2Var, qq2.b[0])).getClass();
                throw null;
            }
            if (iftVar instanceof set) {
                j1nVar = new d1n(((set) iftVar).a, (rpt) CollectionsKt.W(U4().c, U4().d));
            } else if (iftVar instanceof bft) {
                j1nVar = new k1n(((bft) iftVar).a, l, str);
            } else {
                if (iftVar instanceof cft) {
                    Long l2 = rc0Var.a;
                    int size = U4().b.f.size();
                    Integer num = U4().b.c;
                    int iIntValue = num != null ? num.intValue() : 0;
                    String str2 = U4().b.e;
                    int length = str2 != null ? str2.length() : 0;
                    String str3 = rc0Var.c;
                    qr0 qr0Var = rc0Var.d;
                    boolean z = ((cft) iftVar).a;
                    boolean z2 = !U4().b.k.isEmpty();
                    boolean z3 = !U4().b.b().isEmpty();
                    boolean z4 = U4().b.p != null;
                    boolean z5 = !U4().b.d.isEmpty();
                    boolean z6 = rc0Var.q;
                    Set set = U4().b.d;
                    Set set2 = U4().b.k;
                    ArrayList arrayList = new ArrayList(jz4.q(10, set2));
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ljz) it.next()).a);
                    }
                    Set setQ0 = CollectionsKt.Q0(arrayList);
                    List listB = U4().b.b();
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, listB));
                    Iterator it2 = listB.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((snp) it2.next()).getUid());
                    }
                    m1nVar = new l1n(l2, str, size, iIntValue, length, str3, qr0Var, z, z2, z4, z3, z5, z6, set, setQ0, CollectionsKt.Q0(arrayList2), U4().b.p);
                } else if (iftVar.equals(fft.a)) {
                    h1nVar = new o1n(l, str);
                } else {
                    if (iftVar instanceof vet) {
                        throw null;
                    }
                    if (iftVar.equals(wet.a)) {
                        m1nVar = new f1n(l != null ? l.longValue() : 0L, str, U4().c, (rpt) CollectionsKt.W(U4().c, U4().d));
                    } else if (iftVar.equals(xet.a)) {
                        h1nVar = new g1n(l != null ? l.longValue() : 0L, str, (rpt) CollectionsKt.W(U4().c, U4().d));
                    } else if (iftVar.equals(yet.a)) {
                        h1nVar = new h1n(l != null ? l.longValue() : 0L, str, (rpt) CollectionsKt.W(U4().c, U4().d));
                    } else if (iftVar instanceof zet) {
                        j1nVar = new i1n(l, str, ((zet) iftVar).a);
                    } else if (iftVar instanceof aft) {
                        j1nVar = new j1n(l != null ? l.longValue() : 0L, str, ((aft) iftVar).a);
                    } else if (iftVar.equals(eft.a)) {
                        Long l3 = rc0Var.a;
                        Set set3 = U4().b.d;
                        int i = rc0Var.b;
                        String str4 = U4().b.e;
                        m1nVar = new n1n(l3, str, set3, i, str4 != null ? str4.length() : 0);
                    } else {
                        if (iftVar instanceof gft) {
                            throw null;
                        }
                        if (iftVar.equals(hft.a)) {
                            Long l4 = rc0Var.a;
                            String str5 = rc0Var.g;
                            String str6 = U4().b.e;
                            String str7 = rc0Var.h;
                            Set set4 = U4().b.k;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, set4));
                            Iterator it3 = set4.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(((ljz) it3.next()).a);
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList3);
                            Set set5 = rc0Var.i;
                            ArrayList arrayList4 = new ArrayList(jz4.q(10, set5));
                            Iterator it4 = set5.iterator();
                            while (it4.hasNext()) {
                                arrayList4.add(((ljz) it4.next()).a);
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList4);
                            Integer num2 = U4().b.c;
                            m1nVar = new p1n(l4, str, str5, str6, str7, setQ1, setQ2, num2 != null ? num2.intValue() : 0, rc0Var.j, U4().b.a, rc0Var.e, or0.NewViaTrailDetailsSeeAllReviewsCta);
                        } else {
                            if (!iftVar.equals(dft.a)) {
                                k530.a();
                                return;
                            }
                            Long l5 = rc0Var.a;
                            Long l6 = U4().b.a;
                            Integer num3 = U4().b.c;
                            int iIntValue2 = num3 != null ? num3.intValue() : 0;
                            String str8 = U4().b.e;
                            ljz ljzVar = (ljz) CollectionsKt.V(U4().b.k);
                            m1nVar = new m1n(l5, l6, str, iIntValue2, str8, ljzVar != null ? ljzVar.a : null, or0.Unknown, rc0Var.d);
                        }
                    }
                }
                h1nVar = m1nVar;
            }
            h1nVar = j1nVar;
        }
        hz0 hz0Var = this.f;
        hz0Var.getClass();
        hz0Var.b(h1nVar.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G6(final rkt rktVar) {
        Object value;
        prt prtVarU4;
        xe9 xe9Var;
        oit oitVar;
        Object value2;
        prt prtVarU5;
        Continuation continuation = null;
        tfj.i(this.h, "ReviewViewModel", "Handling review event " + rktVar, null, 12);
        boolean z = rktVar instanceof jkt;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        cv5 cv5Var = this.d;
        b6x b6xVar = this.c;
        if (z) {
            Integer num = ((jkt) rktVar).a;
            F6(new bft(num != null ? num.intValue() : 0));
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value2 = e6xVar.getValue();
                ((prt) b6xVar.U4()).getClass();
                prtVarU5 = U4();
                cv5Var.getClass();
            } while (!e6xVar.k(value2, cv5.i(prtVarU5, num)));
            return;
        }
        if (rktVar instanceof kkt) {
            final byte b = 6;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b2 = b;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b2) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        if (rktVar instanceof ikt) {
            final byte b2 = 7;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b3 = b2;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b3) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        if (rktVar instanceof fkt) {
            final byte b3 = 8;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b4 = b3;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b4) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        if (rktVar instanceof qkt) {
            final byte b4 = 9;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b5 = b4;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b5) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        final byte b5 = 3;
        if (rktVar instanceof ekt) {
            ln1.f0(a930.G(this), null, null, new lrt(this, continuation, objArr2 == true ? 1 : 0), 3);
            return;
        }
        if (rktVar instanceof gkt) {
            final Object[] objArr3 = objArr == true ? 1 : 0;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b6 = objArr3;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b6) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        if (rktVar instanceof lkt) {
            final byte b6 = 1;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b7 = b6;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b7) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        if (rktVar instanceof mkt) {
            b6xVar.getClass();
            e6x e6xVar2 = b6xVar.c;
            do {
                value = e6xVar2.getValue();
                ((prt) b6xVar.U4()).getClass();
                prtVarU4 = U4();
                xe9Var = ((mkt) rktVar).a;
                cv5Var.getClass();
                prtVarU4.getClass();
                oitVar = prtVarU4.b;
            } while (!e6xVar2.k(value, prt.c(prtVarU4, oit.a(oitVar, null, null, null, null, null, null, null, null, null, null, xe9Var, null, 196607), null, null, null, null, oitVar.p == xe9Var ? prtVarU4.i : y9a.b, null, null, null, null, false, 32254)));
            return;
        }
        if (rktVar instanceof nkt) {
            final byte b7 = 2;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b8 = b7;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b8) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        if (rktVar instanceof okt) {
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b8 = b5;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b8) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
            return;
        }
        if (rktVar instanceof pkt) {
            final byte b8 = 4;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b9 = b8;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b9) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
        } else if (!(rktVar instanceof hkt)) {
            k530.a();
        } else {
            final byte b9 = 5;
            b6xVar.I4(new Function1(this) { // from class: grt
                public final /* synthetic */ nrt c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b10 = b9;
                    rkt rktVar2 = rktVar;
                    nrt nrtVar = this.c;
                    switch (b10) {
                        case 0:
                            ((prt) obj).getClass();
                            cv5 cv5Var2 = nrtVar.d;
                            int i = ((gkt) rktVar2).a;
                            prt prtVarU6 = nrtVar.U4();
                            cv5Var2.getClass();
                            prtVarU6.getClass();
                            return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, null, i, null, null, null, null, null, null, null, null, null, null, null, null, 131069), null, null, null, null, null, null, null, false, 32751);
                        case 1:
                            ((prt) obj).getClass();
                            cv5 cv5Var3 = nrtVar.d;
                            prt prtVarU7 = nrtVar.U4();
                            List list = ((lkt) rktVar2).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((ljz) sjk.c((jl4) it.next(), nrtVar.U4().f));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList);
                            cv5Var3.getClass();
                            prtVarU7.getClass();
                            setQ0.getClass();
                            return prt.c(prtVarU7, oit.a(prtVarU7.b, null, null, null, null, null, null, setQ0, null, null, null, null, null, 260095), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 2:
                            ((prt) obj).getClass();
                            cv5 cv5Var4 = nrtVar.d;
                            prt prtVarU8 = nrtVar.U4();
                            List list2 = ((nkt) rktVar2).a;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((nnp) sjk.c((jl4) it2.next(), nrtVar.U4().k));
                            }
                            Set setQ1 = CollectionsKt.Q0(arrayList2);
                            cv5Var4.getClass();
                            prtVarU8.getClass();
                            setQ1.getClass();
                            return prt.c(prtVarU8, oit.a(prtVarU8.b, null, null, null, null, null, null, null, setQ1, null, null, null, null, 253951), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 3:
                            ((prt) obj).getClass();
                            cv5 cv5Var5 = nrtVar.d;
                            prt prtVarU9 = nrtVar.U4();
                            List list3 = ((okt) rktVar2).a;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((pnp) sjk.c((jl4) it3.next(), nrtVar.U4().l));
                            }
                            Set setQ2 = CollectionsKt.Q0(arrayList3);
                            cv5Var5.getClass();
                            prtVarU9.getClass();
                            setQ2.getClass();
                            return prt.c(prtVarU9, oit.a(prtVarU9.b, null, null, null, null, null, null, null, null, setQ2, null, null, null, 245759), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 4:
                            ((prt) obj).getClass();
                            cv5 cv5Var6 = nrtVar.d;
                            prt prtVarU10 = nrtVar.U4();
                            gng gngVar = ((pkt) rktVar2).a;
                            qnp qnpVar = gngVar != null ? (qnp) sjk.c(gngVar, nrtVar.U4().m) : null;
                            cv5Var6.getClass();
                            prtVarU10.getClass();
                            return prt.c(prtVarU10, oit.a(prtVarU10.b, null, null, null, null, null, null, null, null, null, qnpVar, null, null, 229375), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 5:
                            ((prt) obj).getClass();
                            cv5 cv5Var7 = nrtVar.d;
                            prt prtVarU11 = nrtVar.U4();
                            w9w w9wVar = ((hkt) rktVar2).a;
                            cv5Var7.getClass();
                            prtVarU11.getClass();
                            w9wVar.getClass();
                            return prt.c(prtVarU11, null, null, rc0.a(prtVarU11.e, null, 0, null, null, w9wVar, null, null, null, null, null, null, null, null, null, 131039), null, null, null, null, null, null, null, false, 32751);
                        case 6:
                            ((prt) obj).getClass();
                            cv5 cv5Var8 = nrtVar.d;
                            prt prtVarU12 = nrtVar.U4();
                            ArrayList arrayList4 = ((kkt) rktVar2).a;
                            cv5Var8.getClass();
                            prtVarU12.getClass();
                            return prt.c(prtVarU12, oit.a(prtVarU12.b, null, CollectionsKt.Q0(arrayList4), null, null, null, null, null, null, null, null, null, null, 262127), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 7:
                            ((prt) obj).getClass();
                            cv5 cv5Var9 = nrtVar.d;
                            prt prtVarU13 = nrtVar.U4();
                            ikt iktVar = (ikt) rktVar2;
                            Set set = iktVar.a;
                            Set set2 = iktVar.b;
                            cv5Var9.getClass();
                            prtVarU13.getClass();
                            set.getClass();
                            set2.getClass();
                            return prt.c(prtVarU13, oit.a(prtVarU13.b, null, null, null, set, null, set2, null, null, null, null, null, null, 261823), null, null, null, null, null, null, null, null, null, false, 32766);
                        case 8:
                            ((prt) obj).getClass();
                            cv5 cv5Var10 = nrtVar.d;
                            prt prtVarU14 = nrtVar.U4();
                            qt qtVar = ((fkt) rktVar2).a;
                            cv5Var10.getClass();
                            prtVarU14.getClass();
                            return prt.c(prtVarU14, oit.a(prtVarU14.b, null, null, null, null, qtVar, null, null, null, null, null, null, null, 262015), null, null, null, null, null, null, null, null, null, false, 32766);
                        default:
                            ((prt) obj).getClass();
                            cv5 cv5Var11 = nrtVar.d;
                            prt prtVarU15 = nrtVar.U4();
                            String str = ((qkt) rktVar2).a;
                            cv5Var11.getClass();
                            prtVarU15.getClass();
                            return prt.c(prtVarU15, oit.a(prtVarU15.b, null, null, str, null, null, null, null, null, null, null, null, null, 262111), null, null, null, null, null, null, null, null, null, false, 32766);
                    }
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H6(boolean z, yk6 yk6Var) throws Throwable {
        mrt mrtVar;
        if (yk6Var instanceof mrt) {
            mrtVar = (mrt) yk6Var;
            int i = mrtVar.k;
            if ((i & Level.ALL_INT) != 0) {
                mrtVar.k = i - Level.ALL_INT;
            } else {
                mrtVar = new mrt(this, yk6Var);
            }
        } else {
            mrtVar = new mrt(this, yk6Var);
        }
        Object obj = mrtVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mrtVar.k;
        tfj tfjVar = this.h;
        if (i2 == 0) {
            hzg.W(obj);
            mrtVar.h = z;
            mrtVar.k = 1;
            tfj.i(tfjVar, "ReviewViewModel", "persistAndSubmitLatestData: currentState.reviewData " + U4().b, null, 12);
            Object objEmit = this.n.emit(new iot(U4().b), mrtVar);
            if (objEmit != vo6Var) {
                objEmit = Unit.a;
            }
            if (objEmit == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = mrtVar.h;
            hzg.W(obj);
        }
        if (this.m.e) {
            F6(hft.a);
        } else {
            F6(new cft(z));
            int size = U4().b.f.size();
            if (size >= 100) {
                tfjVar.l("ReviewViewModel", "review_flow_submitted", rjk.b(new Pair("num_photos", new Integer(size))), luv.b(pfj.a));
            }
        }
        return Unit.a;
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }
}
