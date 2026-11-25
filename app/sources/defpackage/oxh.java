package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class oxh extends byh {
    public static final /* synthetic */ int v = 0;
    public final x9l n;
    public final f5h o;
    public final boolean p;
    public final bcj q;
    public final bcj r;
    public final bcj s;
    public final bcj t;
    public final ccj u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oxh(opv opvVar, x9l x9lVar, f5h f5hVar, boolean z, oxh oxhVar) {
        super(opvVar, oxhVar);
        opvVar.getClass();
        f5hVar.getClass();
        this.n = x9lVar;
        this.o = f5hVar;
        this.p = z;
        fcj fcjVar = (fcj) ((b00) opvVar.b).a;
        this.q = new bcj(fcjVar, new lxh(this, opvVar));
        this.r = new bcj(fcjVar, new mxh(this, (byte) 0));
        this.s = new bcj(fcjVar, new lxh(opvVar, this));
        this.t = new bcj(fcjVar, new mxh(this, (byte) 1));
        this.u = fcjVar.c(new z5(this, opvVar, (byte) 17));
    }

    public static gcw A(gcw gcwVar, q4e q4eVar, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return gcwVar;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            gcw gcwVar2 = (gcw) it.next();
            if (!gcwVar.equals(gcwVar2) && gcwVar2.D == null && D(gcwVar2, q4eVar)) {
                q4e q4eVarBuild = gcwVar.b0().D().build();
                q4eVarBuild.getClass();
                return (gcw) q4eVarBuild;
            }
        }
        return gcwVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    public static gcw B(gcw gcwVar) {
        evd evdVarI;
        List listX = gcwVar.x();
        listX.getClass();
        lc20 lc20Var = (lc20) CollectionsKt.f0(listX);
        if (lc20Var != null) {
            do4 do4VarC = lc20Var.getType().c0().C();
            if (do4VarC != null) {
                int i = y69.a;
                fvd fvdVarF = w69.f(do4VarC);
                fvdVarF.getClass();
                if (!fvdVarF.d()) {
                    fvdVarF = null;
                }
                if (fvdVarF != null) {
                    evdVarI = fvdVarF.i();
                } else {
                    evdVarI = null;
                }
            } else {
                evdVarI = null;
            }
            if (!Intrinsics.f(evdVarI, k2x.g)) {
                lc20Var = null;
            }
            if (lc20Var != null) {
                p4e p4eVarB0 = gcwVar.b0();
                List listX2 = gcwVar.x();
                listX2.getClass();
                gcw gcwVar2 = (gcw) p4eVarB0.j(CollectionsKt.R(1, listX2)).U(((c410) lc20Var.getType().R().get(0)).b()).build();
                if (gcwVar2 != null) {
                    gcwVar2.w = true;
                }
                return gcwVar2;
            }
        }
        return null;
    }

    public static boolean D(q4e q4eVar, q4e q4eVar2) {
        pqo pqoVarC = rqo.c.n(q4eVar2, q4eVar, true).c();
        pqoVarC.getClass();
        return pqoVarC == pqo.OVERRIDABLE && !ln1.M(q4eVar2, q4eVar);
    }

    public static boolean E(gcw gcwVar, gcw gcwVar2) {
        int i = cp3.l;
        gcwVar.getClass();
        if (Intrinsics.f(gcwVar.getName().b(), "removeAt") && Intrinsics.f(rzi.G(gcwVar), tww.g.e)) {
            gcwVar2 = gcwVar2.a();
        }
        gcwVar2.getClass();
        return D(gcwVar2, gcwVar);
    }

    public static gcw F(ekr ekrVar, String str, Function1 function1) {
        gcw gcwVar;
        Iterator it = ((Iterable) function1.invoke(ckl.e(str))).iterator();
        do {
            gcwVar = null;
            if (!it.hasNext()) {
                break;
            }
            gcw gcwVar2 = (gcw) it.next();
            if (gcwVar2.x().size() == 0) {
                b1n b1nVar = xmh.a;
                vmh vmhVar = gcwVar2.i;
                if (vmhVar == null ? false : b1nVar.b(vmhVar, ekrVar.getType())) {
                    gcwVar = gcwVar2;
                }
            }
        } while (gcwVar == null);
        return gcwVar;
    }

    public static gcw H(ekr ekrVar, Function1 function1) {
        gcw gcwVar;
        vmh vmhVar;
        String strB = ekrVar.getName().b();
        strB.getClass();
        Iterator it = ((Iterable) function1.invoke(ckl.e(abh.b(strB)))).iterator();
        do {
            gcwVar = null;
            if (!it.hasNext()) {
                break;
            }
            gcw gcwVar2 = (gcw) it.next();
            if (gcwVar2.x().size() == 1 && (vmhVar = gcwVar2.i) != null) {
                ckl cklVar = zkh.e;
                if (zkh.E(vmhVar, j2x.d)) {
                    b1n b1nVar = xmh.a;
                    List listX = gcwVar2.x();
                    listX.getClass();
                    if (b1nVar.a(((lc20) CollectionsKt.x0(listX)).getType(), ekrVar.getType())) {
                        gcwVar = gcwVar2;
                    }
                }
            }
        } while (gcwVar == null);
        return gcwVar;
    }

    public static boolean K(gcw gcwVar, q4e q4eVar) {
        String strF = rzi.F(gcwVar, 2);
        q4e q4eVarQ0 = q4eVar.q0();
        q4eVarQ0.getClass();
        return strF.equals(rzi.F(q4eVarQ0, 2)) && !D(gcwVar, q4eVar);
    }

    public final boolean C(ekr ekrVar, Function1 function1) {
        if (dl5.I(ekrVar)) {
            return false;
        }
        gcw gcwVarG = G(ekrVar, function1);
        gcw gcwVarH = H(ekrVar, function1);
        if (gcwVarG == null) {
            return false;
        }
        if (ekrVar.C()) {
            return gcwVarH != null && gcwVarH.k() == gcwVarG.k();
        }
        return true;
    }

    public final gcw G(ekr ekrVar, Function1 function1) {
        ckl cklVar;
        hkr getter = ekrVar.getGetter();
        String strB = null;
        hkr hkrVar = getter != null ? (hkr) mcj.S(getter) : null;
        if (hkrVar != null) {
            zkh.A(hkrVar);
            fw3 fw3VarB = y69.b(y69.j(hkrVar), f6.s);
            if (fw3VarB != null && (cklVar = (ckl) ep3.a.get(y69.g(fw3VarB))) != null) {
                strB = cklVar.b();
            }
        }
        if (strB != null && !mcj.V(this.n, hkrVar)) {
            return F(ekrVar, strB, function1);
        }
        String strB2 = ekrVar.getName().b();
        strB2.getClass();
        return F(ekrVar, abh.a(strB2), function1);
    }

    public final LinkedHashSet I(ckl cklVar) {
        Collection collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            oz4.w(linkedHashSet, ((vmh) it.next()).w().b(cklVar, y3n.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    public final Set J(ckl cklVar) {
        Collection collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionD = ((vmh) it.next()).w().d(cklVar, y3n.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, collectionD));
            Iterator it2 = collectionD.iterator();
            while (it2.hasNext()) {
                arrayList2.add((ekr) it2.next());
            }
            oz4.w(arrayList, arrayList2);
        }
        return CollectionsKt.Q0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0168 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0134  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0164  */
    /* JADX WARN: Code duplicated, block: B:73:0x016e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0181 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[LOOP:1: B:41:0x00dd->B:87:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:3: B:59:0x0138->B:95:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x017a A[SYNTHETIC] */
    public final boolean L(gcw gcwVar) {
        ckl cklVar;
        ckl name;
        gcw gcwVarB;
        LinkedHashSet<gcw> linkedHashSetI;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        q4e q4eVarA;
        ArrayList arrayList2;
        gcw gcwVar2;
        Iterator it3;
        gcw gcwVar3;
        ckl name2 = gcwVar.getName();
        name2.getClass();
        List listU = vzd.u(name2);
        if ((listU instanceof Collection) && listU.isEmpty()) {
            ArrayList arrayList3 = tww.a;
            ckl name3 = gcwVar.getName();
            name3.getClass();
            cklVar = (ckl) tww.k.get(name3);
            if (cklVar == null) {
                int i = dp3.l;
                name = gcwVar.getName();
                name.getClass();
                if (!tww.e.contains(name)) {
                    gcwVarB = B(gcwVar);
                    if (gcwVarB == null) {
                        return true;
                    }
                    ckl name4 = gcwVar.getName();
                    name4.getClass();
                    linkedHashSetI = I(name4);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    for (gcw gcwVar4 : linkedHashSetI) {
                        if (gcwVar4.isSuspend()) {
                        }
                    }
                    return true;
                }
                ckl name5 = gcwVar.getName();
                name5.getClass();
                LinkedHashSet linkedHashSetI2 = I(name5);
                arrayList = new ArrayList();
                it = linkedHashSetI2.iterator();
                while (it.hasNext()) {
                    q4eVarA = dp3.a((gcw) it.next());
                    if (q4eVarA != null) {
                        arrayList.add(q4eVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    gcwVarB = B(gcwVar);
                    if (gcwVarB == null) {
                        return true;
                    }
                    ckl name6 = gcwVar.getName();
                    name6.getClass();
                    linkedHashSetI = I(name6);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r6.hasNext()) {
                        if (gcwVar4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(gcwVar, (q4e) it2.next())) {
                    }
                }
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name7 = gcwVar.getName();
                name7.getClass();
                linkedHashSetI = I(name7);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            LinkedHashSet linkedHashSetI3 = I(cklVar);
            arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI3) {
                gcwVar3 = (gcw) obj;
                gcwVar3.getClass();
                if (mcj.S(gcwVar3) != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                int i2 = dp3.l;
                name = gcwVar.getName();
                name.getClass();
                if (!tww.e.contains(name)) {
                    gcwVarB = B(gcwVar);
                    if (gcwVarB == null) {
                        return true;
                    }
                    ckl name8 = gcwVar.getName();
                    name8.getClass();
                    linkedHashSetI = I(name8);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r6.hasNext()) {
                        if (gcwVar4.isSuspend()) {
                        }
                    }
                    return true;
                }
                ckl name9 = gcwVar.getName();
                name9.getClass();
                LinkedHashSet linkedHashSetI4 = I(name9);
                arrayList = new ArrayList();
                it = linkedHashSetI4.iterator();
                while (it.hasNext()) {
                    q4eVarA = dp3.a((gcw) it.next());
                    if (q4eVarA != null) {
                        arrayList.add(q4eVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    gcwVarB = B(gcwVar);
                    if (gcwVarB == null) {
                        return true;
                    }
                    ckl name10 = gcwVar.getName();
                    name10.getClass();
                    linkedHashSetI = I(name10);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r6.hasNext()) {
                        if (gcwVar4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(gcwVar, (q4e) it2.next())) {
                    }
                }
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name11 = gcwVar.getName();
                name11.getClass();
                linkedHashSetI = I(name11);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            p4e p4eVarB0 = gcwVar.b0();
            p4eVarB0.I(cklVar);
            p4eVarB0.V();
            p4eVarB0.M();
            q4e q4eVarBuild = p4eVarB0.build();
            q4eVarBuild.getClass();
            gcwVar2 = (gcw) q4eVarBuild;
            if (arrayList2.isEmpty()) {
                int i3 = dp3.l;
                name = gcwVar.getName();
                name.getClass();
                if (!tww.e.contains(name)) {
                    gcwVarB = B(gcwVar);
                    if (gcwVarB == null) {
                        return true;
                    }
                    ckl name12 = gcwVar.getName();
                    name12.getClass();
                    linkedHashSetI = I(name12);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r6.hasNext()) {
                        if (gcwVar4.isSuspend()) {
                        }
                    }
                    return true;
                }
                ckl name13 = gcwVar.getName();
                name13.getClass();
                LinkedHashSet linkedHashSetI5 = I(name13);
                arrayList = new ArrayList();
                it = linkedHashSetI5.iterator();
                while (it.hasNext()) {
                    q4eVarA = dp3.a((gcw) it.next());
                    if (q4eVarA != null) {
                        arrayList.add(q4eVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    gcwVarB = B(gcwVar);
                    if (gcwVarB == null) {
                        return true;
                    }
                    ckl name14 = gcwVar.getName();
                    name14.getClass();
                    linkedHashSetI = I(name14);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r6.hasNext()) {
                        if (gcwVar4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(gcwVar, (q4e) it2.next())) {
                    }
                }
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name15 = gcwVar.getName();
                name15.getClass();
                linkedHashSetI = I(name15);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (E((gcw) it3.next(), gcwVar2)) {
                }
            }
            int i4 = dp3.l;
            name = gcwVar.getName();
            name.getClass();
            if (!tww.e.contains(name)) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name16 = gcwVar.getName();
                name16.getClass();
                linkedHashSetI = I(name16);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            ckl name17 = gcwVar.getName();
            name17.getClass();
            LinkedHashSet linkedHashSetI6 = I(name17);
            arrayList = new ArrayList();
            it = linkedHashSetI6.iterator();
            while (it.hasNext()) {
                q4eVarA = dp3.a((gcw) it.next());
                if (q4eVarA != null) {
                    arrayList.add(q4eVarA);
                }
            }
            if (arrayList.isEmpty()) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name18 = gcwVar.getName();
                name18.getClass();
                linkedHashSetI = I(name18);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(gcwVar, (q4e) it2.next())) {
                }
            }
            gcwVarB = B(gcwVar);
            if (gcwVarB == null) {
                return true;
            }
            ckl name19 = gcwVar.getName();
            name19.getClass();
            linkedHashSetI = I(name19);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r6.hasNext()) {
                if (gcwVar4.isSuspend()) {
                }
            }
            return true;
        }
        Iterator it4 = listU.iterator();
        while (it4.hasNext()) {
            Set<ekr> setJ = J((ckl) it4.next());
            if (!(setJ instanceof Collection) || !setJ.isEmpty()) {
                for (ekr ekrVar : setJ) {
                    if (C(ekrVar, new z5(gcwVar, this, (byte) 18))) {
                        if (!ekrVar.C()) {
                            String strB = gcwVar.getName().b();
                            strB.getClass();
                            evd evdVar = abh.a;
                            if (!c.t(strB, "set", false)) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = tww.a;
        ckl name20 = gcwVar.getName();
        name20.getClass();
        cklVar = (ckl) tww.k.get(name20);
        if (cklVar == null) {
            int i5 = dp3.l;
            name = gcwVar.getName();
            name.getClass();
            if (!tww.e.contains(name)) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name110 = gcwVar.getName();
                name110.getClass();
                linkedHashSetI = I(name110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend() || !D(gcwVarB, gcwVar4)) {
                    }
                }
                return true;
            }
            ckl name111 = gcwVar.getName();
            name111.getClass();
            LinkedHashSet linkedHashSetI7 = I(name111);
            arrayList = new ArrayList();
            it = linkedHashSetI7.iterator();
            while (it.hasNext()) {
                q4eVarA = dp3.a((gcw) it.next());
                if (q4eVarA != null) {
                    arrayList.add(q4eVarA);
                }
            }
            if (arrayList.isEmpty()) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name112 = gcwVar.getName();
                name112.getClass();
                linkedHashSetI = I(name112);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(gcwVar, (q4e) it2.next())) {
                }
            }
            gcwVarB = B(gcwVar);
            if (gcwVarB == null) {
                return true;
            }
            ckl name113 = gcwVar.getName();
            name113.getClass();
            linkedHashSetI = I(name113);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r6.hasNext()) {
                if (gcwVar4.isSuspend()) {
                }
            }
            return true;
        }
        LinkedHashSet linkedHashSetI8 = I(cklVar);
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            gcwVar3 = (gcw) obj;
            gcwVar3.getClass();
            if (mcj.S(gcwVar3) != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            int i6 = dp3.l;
            name = gcwVar.getName();
            name.getClass();
            if (!tww.e.contains(name)) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name114 = gcwVar.getName();
                name114.getClass();
                linkedHashSetI = I(name114);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            ckl name115 = gcwVar.getName();
            name115.getClass();
            LinkedHashSet linkedHashSetI9 = I(name115);
            arrayList = new ArrayList();
            it = linkedHashSetI9.iterator();
            while (it.hasNext()) {
                q4eVarA = dp3.a((gcw) it.next());
                if (q4eVarA != null) {
                    arrayList.add(q4eVarA);
                }
            }
            if (arrayList.isEmpty()) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name116 = gcwVar.getName();
                name116.getClass();
                linkedHashSetI = I(name116);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(gcwVar, (q4e) it2.next())) {
                }
            }
            gcwVarB = B(gcwVar);
            if (gcwVarB == null) {
                return true;
            }
            ckl name117 = gcwVar.getName();
            name117.getClass();
            linkedHashSetI = I(name117);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r6.hasNext()) {
                if (gcwVar4.isSuspend()) {
                }
            }
            return true;
        }
        p4e p4eVarB1 = gcwVar.b0();
        p4eVarB1.I(cklVar);
        p4eVarB1.V();
        p4eVarB1.M();
        q4e q4eVarBuild2 = p4eVarB1.build();
        q4eVarBuild2.getClass();
        gcwVar2 = (gcw) q4eVarBuild2;
        if (arrayList2.isEmpty()) {
            int i7 = dp3.l;
            name = gcwVar.getName();
            name.getClass();
            if (!tww.e.contains(name)) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name118 = gcwVar.getName();
                name118.getClass();
                linkedHashSetI = I(name118);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            ckl name119 = gcwVar.getName();
            name119.getClass();
            LinkedHashSet linkedHashSetI10 = I(name119);
            arrayList = new ArrayList();
            it = linkedHashSetI10.iterator();
            while (it.hasNext()) {
                q4eVarA = dp3.a((gcw) it.next());
                if (q4eVarA != null) {
                    arrayList.add(q4eVarA);
                }
            }
            if (arrayList.isEmpty()) {
                gcwVarB = B(gcwVar);
                if (gcwVarB == null) {
                    return true;
                }
                ckl name1110 = gcwVar.getName();
                name1110.getClass();
                linkedHashSetI = I(name1110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r6.hasNext()) {
                    if (gcwVar4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(gcwVar, (q4e) it2.next())) {
                }
            }
            gcwVarB = B(gcwVar);
            if (gcwVarB == null) {
                return true;
            }
            ckl name1111 = gcwVar.getName();
            name1111.getClass();
            linkedHashSetI = I(name1111);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r6.hasNext()) {
                if (gcwVar4.isSuspend()) {
                }
            }
            return true;
        }
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            if (E((gcw) it3.next(), gcwVar2)) {
            }
        }
        int i8 = dp3.l;
        name = gcwVar.getName();
        name.getClass();
        if (!tww.e.contains(name)) {
            gcwVarB = B(gcwVar);
            if (gcwVarB == null) {
                return true;
            }
            ckl name1112 = gcwVar.getName();
            name1112.getClass();
            linkedHashSetI = I(name1112);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r6.hasNext()) {
                if (gcwVar4.isSuspend()) {
                }
            }
            return true;
        }
        ckl name1113 = gcwVar.getName();
        name1113.getClass();
        LinkedHashSet linkedHashSetI11 = I(name1113);
        arrayList = new ArrayList();
        it = linkedHashSetI11.iterator();
        while (it.hasNext()) {
            q4eVarA = dp3.a((gcw) it.next());
            if (q4eVarA != null) {
                arrayList.add(q4eVarA);
            }
        }
        if (arrayList.isEmpty()) {
            gcwVarB = B(gcwVar);
            if (gcwVarB == null) {
                return true;
            }
            ckl name1114 = gcwVar.getName();
            name1114.getClass();
            linkedHashSetI = I(name1114);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r6.hasNext()) {
                if (gcwVar4.isSuspend()) {
                }
            }
            return true;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (K(gcwVar, (q4e) it2.next())) {
            }
        }
        gcwVarB = B(gcwVar);
        if (gcwVarB == null) {
            return true;
        }
        ckl name1115 = gcwVar.getName();
        name1115.getClass();
        linkedHashSetI = I(name1115);
        if (linkedHashSetI.isEmpty()) {
            return true;
        }
        while (r6.hasNext()) {
            if (gcwVar4.isSuspend()) {
            }
        }
        return true;
        return false;
    }

    public final void M(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        Object obj = this.b.b;
        this.n.getClass();
    }

    public final ArrayList N(ckl cklVar) {
        Collection collectionD = ((lh8) this.e.invoke()).d(cklVar);
        ArrayList arrayList = new ArrayList(jz4.q(10, collectionD));
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(t((uns) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(ckl cklVar) {
        LinkedHashSet linkedHashSetI = I(cklVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            gcw gcwVar = (gcw) obj;
            gcwVar.getClass();
            if (mcj.S(gcwVar) == null && dp3.a(gcwVar) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.byh, defpackage.luk, defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        M(cklVar, y3nVar);
        return super.b(cklVar, y3nVar);
    }

    @Override // defpackage.luk, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        ccj ccjVar;
        x9l x9lVar;
        cklVar.getClass();
        y3nVar.getClass();
        M(cklVar, y3nVar);
        oxh oxhVar = (oxh) this.c;
        return (oxhVar == null || (ccjVar = oxhVar.u) == null || (x9lVar = (x9l) ccjVar.invoke(cklVar)) == null) ? (do4) this.u.invoke(cklVar) : x9lVar;
    }

    @Override // defpackage.byh, defpackage.luk, defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        M(cklVar, y3nVar);
        return super.d(cklVar, y3nVar);
    }

    @Override // defpackage.byh
    public final Set h(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return nuv.h((Set) this.r.invoke(), ((Map) this.t.invoke()).keySet());
    }

    @Override // defpackage.byh
    public final Set i(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        x9l x9lVar = this.n;
        Collection collectionC = x9lVar.f().c();
        collectionC.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            oz4.w(linkedHashSet, ((vmh) it.next()).w().a());
        }
        bcj bcjVar = this.e;
        linkedHashSet.addAll(((lh8) bcjVar.invoke()).a());
        linkedHashSet.addAll(((lh8) bcjVar.invoke()).b());
        linkedHashSet.addAll(h(g69Var, function1));
        opv opvVar = this.b;
        linkedHashSet.addAll(((pl5) ((y2y) ((b00) opvVar.b).o)).e(x9lVar, opvVar));
        return linkedHashSet;
    }

    @Override // defpackage.byh
    public final void j(ckl cklVar, ArrayList arrayList) throws IllegalAccessException, InvocationTargetException {
        boolean zJ = ((kns) this.o).j();
        x9l x9lVar = this.n;
        opv opvVar = this.b;
        if (zJ) {
            bcj bcjVar = this.e;
            if (((lh8) bcjVar.invoke()).e(cklVar) != null) {
                if (arrayList.isEmpty()) {
                    xns xnsVarE = ((lh8) bcjVar.invoke()).e(cklVar);
                    xnsVarE.getClass();
                    n6h n6hVarF0 = n6h.F0(x9lVar, o41.R(opvVar, xnsVarE), xnsVarE.d(), jy9.J(xnsVarE), true);
                    vmh vmhVarN = ((rt60) opvVar.e).N(xnsVarE.j(), oie.I(q410.COMMON, false, null, 6));
                    e3s e3sVarP = p();
                    y9a y9aVar = y9a.b;
                    i6l.Companion.getClass();
                    n6hVarF0.E0(null, e3sVarP, y9aVar, y9aVar, y9aVar, vmhVarN, i6l.OPEN, a79.e, null);
                    n6hVarF0.G0(false, false);
                    arrayList.add(n6hVarF0);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((gcw) it.next()).x().isEmpty()) {
                        }
                    }
                    xns xnsVarE2 = ((lh8) bcjVar.invoke()).e(cklVar);
                    xnsVarE2.getClass();
                    n6h n6hVarF1 = n6h.F0(x9lVar, o41.R(opvVar, xnsVarE2), xnsVarE2.d(), jy9.J(xnsVarE2), true);
                    vmh vmhVarN2 = ((rt60) opvVar.e).N(xnsVarE2.j(), oie.I(q410.COMMON, false, null, 6));
                    e3s e3sVarP2 = p();
                    y9a y9aVar2 = y9a.b;
                    i6l.Companion.getClass();
                    n6hVarF1.E0(null, e3sVarP2, y9aVar2, y9aVar2, y9aVar2, vmhVarN2, i6l.OPEN, a79.e, null);
                    n6hVarF1.G0(false, false);
                    arrayList.add(n6hVarF1);
                }
            }
        }
        ((pl5) ((y2y) ((b00) opvVar.b).o)).b(x9lVar, cklVar, arrayList, opvVar);
    }

    @Override // defpackage.byh
    public final lh8 k() {
        return new cn4(this.o, x4h.s);
    }

    @Override // defpackage.byh
    public final void m(LinkedHashSet linkedHashSet, ckl cklVar) {
        LinkedHashSet linkedHashSetI = I(cklVar);
        ArrayList arrayList = tww.a;
        if (!tww.j.contains(cklVar)) {
            int i = dp3.l;
            if (!tww.e.contains(cklVar)) {
                if (!linkedHashSetI.isEmpty()) {
                    Iterator it = linkedHashSetI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((q4e) it.next()).isSuspend()) {
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : linkedHashSetI) {
                    if (L((gcw) obj)) {
                        arrayList2.add(obj);
                    }
                }
                w(linkedHashSet, cklVar, arrayList2, false);
                return;
            }
        }
        cnw cnwVar = new cnw();
        LinkedHashSet linkedHashSetZ = psg.Z(cklVar, linkedHashSetI, y9a.b, this.n, zta.n0, ((b1n) ((a1n) ((b00) this.b.b).l)).d);
        Class<oxh> cls = oxh.class;
        x(cklVar, linkedHashSet, linkedHashSetZ, linkedHashSet, new xef(1, this, cls, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, (byte) 20));
        x(cklVar, linkedHashSet, linkedHashSetZ, cnwVar, new xef(1, this, cls, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, (byte) 21));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((gcw) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(linkedHashSet, cklVar, CollectionsKt.s0(arrayList3, cnwVar), true);
    }

    @Override // defpackage.byh
    public final void n(ckl cklVar, ArrayList arrayList) {
        ckl cklVar2;
        boolean zIsAnnotation = ((kns) this.o).a.isAnnotation();
        opv opvVar = this.b;
        if (zIsAnnotation) {
            cklVar2 = cklVar;
            uns unsVar = (uns) CollectionsKt.y0(((lh8) this.e.invoke()).d(cklVar2));
            if (unsVar != null) {
                i6l i6lVar = i6l.FINAL;
                q6h q6hVarZ0 = q6h.z0(this.n, o41.R(opvVar, unsVar), i6lVar, qri.Y(unsVar.f()), false, unsVar.d(), jy9.J(unsVar), false);
                hkr hkrVarT = c0f.t(q6hVarZ0, ofj.d);
                q6hVarZ0.v0(hkrVarT, null, null, null);
                opvVar.getClass();
                vmh vmhVarL = byh.l(unsVar, new opv((b00) opvVar.b, new zez(opvVar, q6hVarZ0, unsVar, 0), (xvh) opvVar.d));
                y9a y9aVar = y9a.b;
                q6hVarZ0.y0(vmhVarL, y9aVar, p(), null, y9aVar);
                hkrVarT.o = vmhVarL;
                arrayList.add(q6hVarZ0);
            }
        } else {
            cklVar2 = cklVar;
        }
        Set setJ = J(cklVar);
        if (setJ.isEmpty()) {
            return;
        }
        cnw cnwVar = new cnw();
        cnw cnwVar2 = new cnw();
        y(setJ, arrayList, cnwVar, new nxh(this, (byte) 0));
        y(nuv.f(setJ, cnwVar), cnwVar2, null, new nxh(this, (byte) 1));
        LinkedHashSet linkedHashSetH = nuv.h(setJ, cnwVar2);
        b00 b00Var = (b00) opvVar.b;
        ckl cklVar3 = cklVar2;
        arrayList.addAll(psg.Z(cklVar3, linkedHashSetH, arrayList, this.n, hct.p, ((b1n) ((a1n) b00Var.l)).d));
    }

    @Override // defpackage.byh
    public final Set o(g69 g69Var) {
        g69Var.getClass();
        if (((kns) this.o).a.isAnnotation()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((lh8) this.e.invoke()).c());
        Collection collectionC = this.n.f().c();
        collectionC.getClass();
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            oz4.w(linkedHashSet, ((vmh) it.next()).w().g());
        }
        return linkedHashSet;
    }

    @Override // defpackage.byh
    public final e3s p() {
        x9l x9lVar = this.n;
        if (x9lVar != null) {
            int i = w69.a;
            return x9lVar.f0();
        }
        w69.a(0);
        throw null;
    }

    @Override // defpackage.byh
    public final eh8 q() {
        return this.n;
    }

    @Override // defpackage.byh
    public final boolean r(n6h n6hVar) {
        if (((kns) this.o).a.isAnnotation()) {
            return false;
        }
        return L(n6hVar);
    }

    @Override // defpackage.byh
    public final zxh s(uns unsVar, ArrayList arrayList, vmh vmhVar, List list) {
        unsVar.getClass();
        vmhVar.getClass();
        list.getClass();
        Object obj = this.b.b;
        if (this.n == null) {
            vbh.a(1);
            throw null;
        }
        List list2 = Collections.EMPTY_LIST;
        if (list2 != null) {
            return new zxh(vmhVar, list, arrayList, list2);
        }
        i1f.o("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"});
        return null;
    }

    @Override // defpackage.byh
    public final String toString() {
        return "Lazy Java member scope for " + ((kns) this.o).d();
    }

    public final void v(ArrayList arrayList, g5h g5hVar, int i, uns unsVar, vmh vmhVar, vmh vmhVar2) {
        bns mnsVar;
        yg1 yg1Var = ofj.d;
        ckl cklVarD = unsVar.d();
        if (vmhVar == null) {
            t410.a(2);
            throw null;
        }
        od10 od10VarH = t410.h(vmhVar, false);
        Object defaultValue = unsVar.a.getDefaultValue();
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List list = zms.a;
            if (Enum.class.isAssignableFrom(cls)) {
                mnsVar = new qns(null, (Enum) defaultValue);
            } else if (defaultValue instanceof Annotation) {
                mnsVar = new cns(null, (Annotation) defaultValue);
            } else if (defaultValue instanceof Object[]) {
                mnsVar = new dns(null, (Object[]) defaultValue);
            } else {
                mnsVar = defaultValue instanceof Class ? new mns(null, (Class) defaultValue) : new sns(null, defaultValue);
            }
        } else {
            mnsVar = null;
        }
        boolean z = mnsVar != null;
        od10 od10VarH2 = vmhVar2 != null ? t410.h(vmhVar2, false) : null;
        Object obj = this.b.b;
        arrayList.add(new lc20(g5hVar, null, i, yg1Var, cklVarD, od10VarH, z, false, false, od10VarH2, jy9.J(unsVar)));
    }

    public final void w(LinkedHashSet linkedHashSet, ckl cklVar, ArrayList arrayList, boolean z) {
        b00 b00Var = (b00) this.b.b;
        LinkedHashSet<gcw> linkedHashSetZ = psg.Z(cklVar, arrayList, linkedHashSet, this.n, hct.p, ((b1n) ((a1n) b00Var.l)).d);
        if (!z) {
            linkedHashSet.addAll(linkedHashSetZ);
            return;
        }
        ArrayList arrayListS0 = CollectionsKt.s0(linkedHashSet, linkedHashSetZ);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, linkedHashSetZ));
        for (gcw gcwVarA : linkedHashSetZ) {
            gcw gcwVar = (gcw) mcj.T(gcwVarA);
            if (gcwVar != null) {
                gcwVarA = A(gcwVarA, gcwVar, arrayListS0);
            }
            arrayList2.add(gcwVarA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x(ckl cklVar, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, Function1 function1) {
        gcw gcwVarA;
        Object next;
        gcw gcwVar;
        gcw gcwVarA2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            gcw gcwVar2 = (gcw) it.next();
            gcw gcwVar3 = (gcw) mcj.S(gcwVar2);
            gcw gcwVar4 = null;
            if (gcwVar3 != null) {
                String strP = mcj.P(gcwVar3);
                strP.getClass();
                Iterator it2 = ((Collection) function1.invoke(ckl.e(strP))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        gcwVarA = null;
                        break;
                    }
                    p4e p4eVarB0 = ((gcw) it2.next()).b0();
                    p4eVarB0.I(cklVar);
                    p4eVarB0.V();
                    p4eVarB0.M();
                    q4e q4eVarBuild = p4eVarB0.build();
                    q4eVarBuild.getClass();
                    gcw gcwVar5 = (gcw) q4eVarBuild;
                    if (E(gcwVar3, gcwVar5)) {
                        gcwVarA = A(gcwVar5, gcwVar3, linkedHashSet);
                        break;
                    }
                }
            } else {
                gcwVarA = null;
                break;
            }
            if (gcwVarA != null) {
                abstractSet.add(gcwVarA);
            }
            q4e q4eVarA = dp3.a(gcwVar2);
            if (q4eVarA == 0) {
                gcwVarA2 = null;
            } else {
                ckl name = ((fh8) q4eVarA).getName();
                name.getClass();
                Iterator it3 = ((Iterable) function1.invoke(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!K((gcw) next, q4eVarA));
                gcw gcwVar6 = (gcw) next;
                if (gcwVar6 != null) {
                    p4e p4eVarB1 = gcwVar6.b0();
                    List listX = q4eVarA.x();
                    listX.getClass();
                    List list = listX;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((lc20) it4.next()).getType());
                    }
                    List listX2 = gcwVar6.x();
                    listX2.getClass();
                    p4eVarB1.j(uhj.v(arrayList, listX2, q4eVarA));
                    p4eVarB1.V();
                    p4eVarB1.M();
                    p4eVarB1.P();
                    gcwVar = (gcw) p4eVarB1.build();
                } else {
                    gcwVar = null;
                }
                if (gcwVar == null) {
                    gcwVarA2 = null;
                } else {
                    if (!L(gcwVar)) {
                        gcwVar = null;
                    }
                    if (gcwVar != null) {
                        gcwVarA2 = A(gcwVar, q4eVarA, linkedHashSet);
                    } else {
                        gcwVarA2 = null;
                    }
                }
            }
            if (gcwVarA2 != null) {
                abstractSet.add(gcwVarA2);
            }
            if (gcwVar2.isSuspend()) {
                ckl name2 = gcwVar2.getName();
                name2.getClass();
                Iterator it5 = ((Iterable) function1.invoke(name2)).iterator();
                while (it5.hasNext()) {
                    gcw gcwVarB = B((gcw) it5.next());
                    if (gcwVarB == null || !D(gcwVarB, gcwVar2)) {
                        gcwVarB = null;
                    }
                    if (gcwVarB != null) {
                        gcwVar4 = gcwVarB;
                        break;
                    }
                }
            }
            if (gcwVar4 != null) {
                abstractSet.add(gcwVar4);
            }
        }
    }

    public final void y(Set set, AbstractCollection abstractCollection, cnw cnwVar, Function1 function1) {
        gcw gcwVarH;
        rkr rkrVarA;
        s5h s5hVar;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ekr ekrVar = (ekr) it.next();
            if (C(ekrVar, function1)) {
                gcw gcwVarG = G(ekrVar, function1);
                gcwVarG.getClass();
                if (ekrVar.C()) {
                    gcwVarH = H(ekrVar, function1);
                    gcwVarH.getClass();
                } else {
                    gcwVarH = null;
                }
                if (gcwVarH != null) {
                    gcwVarH.k();
                    gcwVarG.k();
                }
                x9l x9lVar = this.n;
                x9lVar.getClass();
                s5h s5hVar2 = new s5h(x9lVar, ofj.d, gcwVarG.k(), gcwVarG.getVisibility(), gcwVarH != null, ekrVar.getName(), gcwVarG.c(), null, ew3.DECLARATION, false, null);
                vmh vmhVar = gcwVarG.i;
                vmhVar.getClass();
                y9a y9aVar = y9a.b;
                s5hVar2.y0(vmhVar, y9aVar, p(), null, y9aVar);
                hkr hkrVarZ = c0f.z(s5hVar2, gcwVarG.getAnnotations(), false, gcwVarG.c());
                hkrVarZ.n = gcwVarG;
                hkrVarZ.x0(s5hVar2.getType());
                if (gcwVarH != null) {
                    List listX = gcwVarH.x();
                    listX.getClass();
                    lc20 lc20Var = (lc20) CollectionsKt.firstOrNull(listX);
                    if (lc20Var == null) {
                        throw new AssertionError("No parameter found for " + gcwVarH);
                    }
                    rkrVarA = c0f.A(s5hVar2, gcwVarH.getAnnotations(), lc20Var.getAnnotations(), false, gcwVarH.getVisibility(), gcwVarH.c());
                    rkrVarA.n = gcwVarH;
                } else {
                    rkrVarA = null;
                }
                s5hVar2.v0(hkrVarZ, rkrVarA, null, null);
                s5hVar = s5hVar2;
            } else {
                s5hVar = null;
            }
            if (s5hVar != null) {
                abstractCollection.add(s5hVar);
                if (cnwVar != null) {
                    cnwVar.add(ekrVar);
                    return;
                }
                return;
            }
        }
    }

    public final Collection z() {
        boolean z = this.p;
        x9l x9lVar = this.n;
        if (z) {
            Collection collectionC = x9lVar.f().c();
            collectionC.getClass();
            return collectionC;
        }
        Object obj = this.b.b;
        x9lVar.getClass();
        Collection collectionC2 = x9lVar.f().c();
        collectionC2.getClass();
        return collectionC2;
    }
}
