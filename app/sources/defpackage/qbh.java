package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qbh implements su, bfq {
    public static final /* synthetic */ dgh[] i = {new lkr(qbh.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0), new lkr(qbh.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0), new lkr(qbh.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0)};
    public final z9l b;
    public final bcj c;
    public final vcw d;
    public final bcj e;
    public final ybj f;
    public final bcj g;
    public final ybj h;

    public qbh(aal aalVar, fcj fcjVar, a6h a6hVar) {
        aalVar.getClass();
        this.b = aalVar;
        this.c = new bcj(fcjVar, a6hVar);
        fn4 fn4Var = new fn4(new pbh(aalVar, new evd("java.io")), ckl.e("Serializable"), i6l.ABSTRACT, ln4.INTERFACE, a.c(new j2i(fcjVar, new lbh(this, (byte) 1))), fcjVar);
        fn4Var.r0(juk.b, jaa.b, null);
        this.d = fn4Var.H();
        this.e = new bcj(fcjVar, new y5h(this, fcjVar, (byte) 4));
        this.f = new ybj(fcjVar, new ConcurrentHashMap(3, 1.0f, 2), new dy8((byte) 22), (byte) 0);
        this.g = new bcj(fcjVar, new lbh(this, (byte) 0));
        this.h = fcjVar.b(new c1(this, (byte) 15));
    }

    @Override // defpackage.su
    public final Collection A(x9l x9lVar) {
        Set setA;
        x9lVar.getClass();
        c().getClass();
        kxh kxhVarA = a(x9lVar);
        if (kxhVarA == null || (setA = kxhVarA.t0().a()) == null) {
            setA = jaa.b;
        }
        return setA;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x02b5  */
    @Override // defpackage.su
    public final Collection D0(ckl cklVar, x9l x9lVar) throws Throwable {
        List listB;
        Iterable<gcw> iterable;
        boolean zBooleanValue;
        gcw gcwVar;
        zg1 zg1Var;
        x9lVar.getClass();
        ckl cklVar2 = kr4.e;
        boolean zEquals = cklVar.equals(o2o.v());
        dgh[] dghVarArr = i;
        if (zEquals && (x9lVar instanceof n79) && (zkh.b(x9lVar, j2x.g) || zkh.s(x9lVar) != null)) {
            n79 n79Var = (n79) x9lVar;
            List list = n79Var.f.r;
            list.getClass();
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ckl cklVarY = szr.y((dkl) n79Var.m.b, ((xlr) it.next()).g);
                    ckl cklVar3 = kr4.e;
                    if (cklVarY.equals(o2o.v())) {
                        return y9a.b;
                    }
                }
            }
            p4e p4eVarB0 = ((gcw) CollectionsKt.w0(((vcw) bb20.V(this.e, dghVarArr[1])).w().b(cklVar, y3n.FROM_BUILTINS))).b0();
            p4eVarB0.E(n79Var);
            p4eVarB0.l(a79.e);
            p4eVarB0.U(n79Var.H());
            p4eVarB0.q(n79Var.f0());
            q4e q4eVarBuild = p4eVarB0.build();
            q4eVarBuild.getClass();
            return a.c((gcw) q4eVarBuild);
        }
        c().getClass();
        mbh mbhVar = new mbh(cklVar, (byte) 0);
        kxh kxhVarA = a(x9lVar);
        if (kxhVarA == null) {
            iterable = y9a.b;
        } else {
            evd evdVarG = y69.g(kxhVarA);
            hbc hbcVar = hbc.f;
            hbc hbcVarE = tb20.E();
            hbcVarE.getClass();
            String str = v6h.a;
            jn4 jn4VarF = v6h.f(evdVarG);
            x9l x9lVarJ = jn4VarF != null ? hbcVarE.j(jn4VarF.a()) : null;
            if (x9lVarJ == null) {
                listB = jaa.b;
            } else {
                fvd fvdVarF = w69.f(x9lVarJ);
                fvdVarF.getClass();
                evd evdVar = (evd) v6h.k.get(fvdVarF);
                listB = evdVar == null ? luv.b(x9lVarJ) : iz4.j(x9lVarJ, hbcVarE.j(evdVar));
            }
            Iterable iterable2 = listB;
            x9l x9lVar2 = (x9l) CollectionsKt.e0(iterable2);
            if (x9lVar2 == null) {
                iterable = y9a.b;
            } else {
                int i2 = cnw.d;
                ArrayList arrayList = new ArrayList(jz4.q(10, iterable2));
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(y69.g((x9l) it2.next()));
                }
                cnw cnwVarI = p2j.I(arrayList);
                String str2 = v6h.a;
                boolean zContainsKey = v6h.j.containsKey(w69.f(x9lVar));
                evd evdVarG2 = y69.g(kxhVarA);
                y5h y5hVar = new y5h(kxhVarA, x9lVar2, (byte) 5);
                ybj ybjVar = this.f;
                ybjVar.getClass();
                Object objInvoke = ybjVar.invoke(new zbj(evdVarG2, y5hVar));
                if (objInvoke == null) {
                    ybj.a(3);
                    throw null;
                }
                kuk kukVarH0 = ((x9l) objInvoke).h0();
                kukVarH0.getClass();
                Iterable iterable3 = (Iterable) mbhVar.invoke(kukVarH0);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : iterable3) {
                    gcw gcwVar2 = (gcw) obj;
                    if (gcwVar2.b() == ew3.DECLARATION && gcwVar2.getVisibility().a.b && !zkh.D(gcwVar2)) {
                        Collection collectionI = gcwVar2.i();
                        if (!(collectionI instanceof Collection) || !collectionI.isEmpty()) {
                            Iterator it3 = collectionI.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    eh8 eh8VarH = ((q4e) it3.next()).h();
                                    eh8VarH.getClass();
                                    if (cnwVarI.contains(y69.g(eh8VarH))) {
                                    }
                                }
                            }
                        }
                        eh8 eh8VarH2 = gcwVar2.h();
                        eh8VarH2.getClass();
                        String strF = rzi.F(gcwVar2, 3);
                        LinkedHashSet linkedHashSet = tbh.a;
                        if (tbh.b().contains(syi.P((x9l) eh8VarH2, strF)) ^ zContainsKey) {
                            zBooleanValue = true;
                        } else {
                            Boolean boolD0 = keh.d0(a.c(gcwVar2), s2l.k, new x79(this, (byte) 1));
                            boolD0.getClass();
                            zBooleanValue = boolD0.booleanValue();
                        }
                        if (!zBooleanValue) {
                            arrayList2.add(obj);
                        }
                    }
                }
                iterable = arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (gcw gcwVar3 : iterable) {
            eh8 eh8VarH3 = gcwVar3.h();
            eh8VarH3.getClass();
            q4e q4eVarE = gcwVar3.e(new m410(lwi.S((x9l) eh8VarH3, x9lVar)));
            q4eVarE.getClass();
            p4e p4eVarB1 = ((gcw) q4eVarE).b0();
            p4eVarB1.E(x9lVar);
            p4eVarB1.q(x9lVar.f0());
            p4eVarB1.M();
            eh8 eh8VarH4 = gcwVar3.h();
            eh8VarH4.getClass();
            Object objC = keh.C(a.c((x9l) eh8VarH4), new swf(this, (byte) 3), new dx7(rzi.F(gcwVar3, 3), new els(), (byte) 2));
            objC.getClass();
            int i3 = obh.a[((nbh) objC).ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    ckl name = gcwVar3.getName();
                    boolean zF = Intrinsics.f(name, rbh.a);
                    ybj ybjVar2 = this.h;
                    if (zF) {
                        zg1Var = (zg1) ybjVar2.invoke(new Pair(gcwVar3.getName().b(), "first"));
                    } else {
                        if (!Intrinsics.f(name, rbh.b)) {
                            bwm.v(gcwVar3.getName(), "Unexpected name: ");
                            return null;
                        }
                        zg1Var = (zg1) ybjVar2.invoke(new Pair(gcwVar3.getName().b(), "last"));
                    }
                    p4eVarB1.w(zg1Var);
                } else if (i3 == 3) {
                    p4eVarB1.w((zg1) bb20.V(this.g, dghVarArr[2]));
                } else if (i3 == 4) {
                    gcwVar = null;
                } else {
                    if (i3 != 5) {
                        k530.a();
                        return null;
                    }
                    Unit unit = Unit.a;
                }
                q4e q4eVarBuild2 = p4eVarB1.build();
                q4eVarBuild2.getClass();
                gcwVar = (gcw) q4eVarBuild2;
            } else if (s2j.X(x9lVar)) {
                gcwVar = null;
            } else {
                p4eVarB1.v();
                q4e q4eVarBuild3 = p4eVarB1.build();
                q4eVarBuild3.getClass();
                gcwVar = (gcw) q4eVarBuild3;
            }
            if (gcwVar != null) {
                arrayList3.add(gcwVar);
            }
        }
        return arrayList3;
    }

    @Override // defpackage.su
    public final Collection F(x9l x9lVar) {
        int i2 = y69.a;
        fvd fvdVarF = w69.f(x9lVar);
        fvdVarF.getClass();
        LinkedHashSet linkedHashSet = tbh.a;
        boolean zD = tbh.d(fvdVarF);
        vcw vcwVar = this.d;
        if (zD) {
            return iz4.j((vcw) bb20.V(this.e, i[1]), vcwVar);
        }
        return tbh.e(fvdVarF) ? a.c(vcwVar) : y9a.b;
    }

    public final kxh a(x9l x9lVar) {
        evd evdVarA;
        if (x9lVar == null) {
            zkh.a(108);
            throw null;
        }
        if (!zkh.b(x9lVar, j2x.a) && zkh.K(x9lVar)) {
            int i2 = y69.a;
            fvd fvdVarF = w69.f(x9lVar);
            fvdVarF.getClass();
            if (fvdVarF.d()) {
                String str = v6h.a;
                jn4 jn4VarG = v6h.g(fvdVarF);
                if (jn4VarG != null && (evdVarA = jn4VarG.a()) != null) {
                    x9l x9lVarI = coj.I(c().a(), evdVarA, y3n.FROM_BUILTINS);
                    if (x9lVarI instanceof kxh) {
                        return (kxh) x9lVarI;
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.bfq
    public final boolean b(x9l x9lVar, a89 a89Var) {
        x9lVar.getClass();
        kxh kxhVarA = a(x9lVar);
        if (kxhVarA == null || !a89Var.getAnnotations().u0(cfq.a())) {
            return true;
        }
        c().getClass();
        String strF = rzi.F(a89Var, 3);
        oxh oxhVarT0 = kxhVarA.t0();
        ckl name = a89Var.getName();
        name.getClass();
        Collection collectionB = oxhVarT0.b(name, y3n.FROM_BUILTINS);
        if ((collectionB instanceof Collection) && collectionB.isEmpty()) {
            return false;
        }
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            if (rzi.F((gcw) it.next(), 3).equals(strF)) {
                return true;
            }
        }
        return false;
    }

    public final ibh c() {
        return (ibh) bb20.V(this.c, i[0]);
    }

    @Override // defpackage.su
    public final Collection e0(x9l x9lVar) {
        fvd fvdVarF;
        if (x9lVar.L() != ln4.CLASS) {
            return y9a.b;
        }
        c().getClass();
        kxh kxhVarA = a(x9lVar);
        if (kxhVarA == null) {
            return y9a.b;
        }
        evd evdVarG = y69.g(kxhVarA);
        hbc hbcVar = hbc.f;
        hbc hbcVarE = tb20.E();
        hbcVarE.getClass();
        String str = v6h.a;
        jn4 jn4VarF = v6h.f(evdVarG);
        x9l x9lVarJ = jn4VarF != null ? hbcVarE.j(jn4VarF.a()) : null;
        if (x9lVarJ == null) {
            return y9a.b;
        }
        m410 m410Var = new m410(lwi.S(x9lVarJ, kxhVarA));
        List listL = kxhVarA.l();
        ArrayList<zm4> arrayList = new ArrayList();
        for (Object obj : listL) {
            zm4 zm4Var = (zm4) obj;
            if (zm4Var.getVisibility().a.b) {
                Collection collectionL = x9lVarJ.l();
                collectionL.getClass();
                Collection collection = collectionL;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            zm4 zm4Var2 = (zm4) it.next();
                            zm4Var2.getClass();
                            if (rqo.j(zm4Var2, zm4Var.e(m410Var)) == pqo.OVERRIDABLE) {
                            }
                        }
                    }
                }
                if (zm4Var.x().size() == 1) {
                    List listX = zm4Var.x();
                    listX.getClass();
                    do4 do4VarC = ((lc20) CollectionsKt.x0(listX)).getType().c0().C();
                    if (do4VarC != null) {
                        int i2 = y69.a;
                        fvdVarF = w69.f(do4VarC);
                        fvdVarF.getClass();
                    } else {
                        fvdVarF = null;
                    }
                    fvd fvdVarF2 = w69.f(x9lVar);
                    fvdVarF2.getClass();
                    if (Intrinsics.f(fvdVarF, fvdVarF2)) {
                    }
                }
                if (!zkh.D(zm4Var)) {
                    LinkedHashSet linkedHashSet = tbh.a;
                    if (!tbh.a().contains(syi.P(kxhVarA, rzi.F(zm4Var, 3)))) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (zm4 zm4Var3 : arrayList) {
            zm4Var3.getClass();
            r4e r4eVarW0 = zm4Var3.w0(m410.b);
            r4eVarW0.E(x9lVar);
            r4eVarW0.U(x9lVar.H());
            r4eVarW0.M();
            r4eVarW0.m(m410Var.a);
            LinkedHashSet linkedHashSet2 = tbh.a;
            if (!tbh.c().contains(syi.P(kxhVarA, rzi.F(zm4Var3, 3)))) {
                r4eVarW0.w((zg1) bb20.V(this.g, i[2]));
            }
            q4e q4eVarBuild = r4eVarW0.build();
            q4eVarBuild.getClass();
            arrayList2.add((zm4) q4eVarBuild);
        }
        return arrayList2;
    }
}
