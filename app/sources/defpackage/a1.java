package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {
    public static final LinkedHashMap c;
    public final dyg a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (rg1 rg1Var : rg1.values()) {
            String javaTarget = rg1Var.getJavaTarget();
            if (linkedHashMap.get(javaTarget) == null) {
                linkedHashMap.put(javaTarget, rg1Var);
            }
        }
        c = linkedHashMap;
    }

    public a1(dyg dygVar) {
        this.a = dygVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    public static d7h b(a1 a1Var, d7h d7hVar, Iterable iterable) {
        boolean z;
        i5h i5hVar;
        z5t z5tVarK;
        i5h i5hVarA;
        Object objC;
        Object next;
        Pair pair;
        l730 l730VarJ;
        a1Var.getClass();
        iterable.getClass();
        dyg dygVar = a1Var.a;
        boolean z2 = dygVar.c;
        if (!z2) {
            ArrayList<i5h> arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (true) {
                z = false;
                i5h i5hVar2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (z2 || (i5hVar = (i5h) j5h.a().get(a1Var.d(next2))) == null) {
                    i5hVarA = null;
                } else {
                    evd evdVarD = a1Var.d(next2);
                    if (evdVarD == null || !j5h.b().containsKey(evdVarD)) {
                        z5tVarK = a1Var.k(next2);
                        if (z5tVarK == null) {
                            z5tVarK = ((zah) dygVar.d).a;
                        }
                    } else {
                        z5tVarK = (z5t) ((c1) dygVar.e).invoke(evdVarD);
                    }
                    if (z5tVarK == z5t.IGNORE) {
                        z5tVarK = null;
                    }
                    if (z5tVarK == null) {
                        i5hVarA = null;
                    } else {
                        i5hVarA = i5h.a(i5hVar, l730.a(i5hVar.b(), null, z5tVarK.isWarning(), 1));
                    }
                }
                if (i5hVarA != null) {
                    i5hVar2 = i5hVarA;
                } else {
                    if (((zah) dygVar.d).d || (objC = a1Var.c(next2, cbh.e())) == null) {
                        pair = null;
                    } else {
                        Iterator it2 = a1Var.f(next2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (a1Var.l(next) == null);
                        if (next == null) {
                            pair = null;
                        } else {
                            Iterable iterableA = a1Var.a(objC, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = iterableA.iterator();
                            while (it3.hasNext()) {
                                rg1 rg1Var = (rg1) c.get((String) it3.next());
                                if (rg1Var != null) {
                                    linkedHashSet.add(rg1Var);
                                }
                            }
                            if (linkedHashSet.contains(rg1.TYPE_USE)) {
                                linkedHashSet = nuv.h(nuv.e(rg1.TYPE_PARAMETER_BOUNDS, w52.a0(rg1.values())), linkedHashSet);
                            }
                            pair = new Pair(next, linkedHashSet);
                        }
                    }
                    if (pair != null) {
                        Object obj = pair.b;
                        Set set = (Set) pair.c;
                        z5t z5tVarK2 = a1Var.k(next2);
                        if (z5tVarK2 == null && (z5tVarK2 = a1Var.k(obj)) == null) {
                            z5tVarK2 = ((zah) dygVar.d).a;
                        }
                        if (!z5tVarK2.isIgnore()) {
                            obj.getClass();
                            l730 l730VarJ2 = a1Var.j(obj, false);
                            if (l730VarJ2 == null) {
                                Object objL = a1Var.l(obj);
                                if (objL != null) {
                                    z5t z5tVarK3 = a1Var.k(obj);
                                    if (z5tVarK3 == null) {
                                        z5tVarK3 = ((zah) dygVar.d).a;
                                    }
                                    if (z5tVarK3.isIgnore() || (l730VarJ = a1Var.j(objL, false)) == null) {
                                        l730VarJ2 = null;
                                    } else {
                                        l730VarJ2 = l730.a(l730VarJ, null, z5tVarK3.isWarning(), 1);
                                    }
                                } else {
                                    l730VarJ2 = null;
                                }
                            }
                            if (l730VarJ2 != null) {
                                i5hVar2 = new i5h(l730.a(l730VarJ2, null, z5tVarK2.isWarning(), 1), set, 28);
                            }
                        }
                    }
                }
                if (i5hVar2 != null) {
                    arrayList.add(i5hVar2);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(rg1.class);
                for (i5h i5hVar3 : arrayList) {
                    for (rg1 rg1Var2 : i5hVar3.c()) {
                        if (enumMap.containsKey(rg1Var2) && a1Var.h()) {
                            i5h i5hVar4 = (i5h) enumMap.get(rg1Var2);
                            if (i5hVar4 != null) {
                                l730 l730VarB = i5hVar4.b();
                                l730 l730VarB2 = i5hVar3.b();
                                if (!Intrinsics.f(l730VarB2, l730VarB) && (!l730VarB2.b() || l730VarB.b())) {
                                    i5hVar4 = (l730VarB2.b() || !l730VarB.b()) ? null : i5hVar3;
                                }
                                enumMap.put(rg1Var2, i5hVar4);
                            }
                        } else {
                            enumMap.put(rg1Var2, i5hVar3);
                        }
                    }
                }
                EnumMap enumMap2 = d7hVar != null ? new EnumMap(d7hVar.a()) : new EnumMap(rg1.class);
                for (Map.Entry entry : enumMap.entrySet()) {
                    rg1 rg1Var3 = (rg1) entry.getKey();
                    i5h i5hVar5 = (i5h) entry.getValue();
                    if (i5hVar5 != null) {
                        enumMap2.put(rg1Var3, i5hVar5);
                        z = true;
                    }
                }
                if (z) {
                    return new d7h(enumMap2);
                }
            }
        }
        return d7hVar;
    }

    public Iterable a(Object obj, boolean z) {
        hg1 hg1Var = (hg1) obj;
        hg1Var.getClass();
        Map mapD = hg1Var.d();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapD.entrySet()) {
            oz4.w(arrayList, (!z || Intrinsics.f((ckl) entry.getKey(), bbh.b)) ? ug1.m((z66) entry.getValue()) : y9a.b);
        }
        return arrayList;
    }

    public final Object c(Object obj, evd evdVar) {
        for (Object obj2 : f(obj)) {
            if (Intrinsics.f(d(obj2), evdVar)) {
                return obj2;
            }
        }
        return null;
    }

    public evd d(Object obj) {
        hg1 hg1Var = (hg1) obj;
        hg1Var.getClass();
        return hg1Var.e();
    }

    public Object e(Object obj) {
        hg1 hg1Var = (hg1) obj;
        hg1Var.getClass();
        x9l x9lVarD = y69.d(hg1Var);
        x9lVarD.getClass();
        return x9lVarD;
    }

    public Iterable f(Object obj) {
        zg1 annotations;
        hg1 hg1Var = (hg1) obj;
        hg1Var.getClass();
        x9l x9lVarD = y69.d(hg1Var);
        return (x9lVarD == null || (annotations = x9lVarD.getAnnotations()) == null) ? y9a.b : annotations;
    }

    public final boolean g(Object obj, evd evdVar) {
        Iterable iterableF = f(obj);
        if ((iterableF instanceof Collection) && ((Collection) iterableF).isEmpty()) {
            return false;
        }
        Iterator it = iterableF.iterator();
        while (it.hasNext()) {
            if (Intrinsics.f(d(it.next()), evdVar)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return false;
    }

    public final boolean i(Object obj) {
        obj.getClass();
        Object objC = c(obj, j2x.t);
        if (objC != null) {
            Iterable iterableA = a(objC, false);
            if (!(iterableA instanceof Collection) || !((Collection) iterableA).isEmpty()) {
                Iterator it = iterableA.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.f((String) it.next(), "TYPE")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final l730 j(Object obj, boolean z) {
        uen uenVar;
        evd evdVarD = d(obj);
        if (evdVarD == null) {
            return null;
        }
        z5t z5tVar = (z5t) ((c1) this.a.e).invoke(evdVarD);
        if (z5tVar.isIgnore()) {
            return null;
        }
        if (cbh.g().contains(evdVarD)) {
            uenVar = uen.NOT_NULL;
        } else if (cbh.h().contains(evdVarD)) {
            uenVar = uen.NULLABLE;
        } else if (cbh.b().contains(evdVarD)) {
            uenVar = uen.FORCE_FLEXIBILITY;
        } else {
            if (!evdVarD.equals(cbh.c())) {
                return null;
            }
            String str = (String) CollectionsKt.V(a(obj, false));
            if (str != null) {
                switch (str) {
                    case "MAYBE":
                    case "NEVER":
                        if (!str.equals("MAYBE")) {
                            return null;
                        }
                        uenVar = uen.NULLABLE;
                        break;
                    case "UNKNOWN":
                        uenVar = uen.FORCE_FLEXIBILITY;
                        break;
                    case "ALWAYS":
                        if (!str.equals("ALWAYS")) {
                            return null;
                        }
                        uenVar = uen.NOT_NULL;
                        break;
                    default:
                        return null;
                }
            } else {
                uenVar = uen.NOT_NULL;
            }
        }
        return new l730(uenVar, z5tVar.isWarning() || z);
    }

    public final z5t k(Object obj) {
        Iterable iterableA;
        String str;
        zah zahVar = (zah) this.a.d;
        z5t z5tVar = (z5t) zahVar.c.get(d(obj));
        if (z5tVar != null) {
            return z5tVar;
        }
        Object objC = c(obj, cbh.i());
        if (objC == null || (iterableA = a(objC, false)) == null || (str = (String) CollectionsKt.V(iterableA)) == null) {
            return null;
        }
        z5t z5tVar2 = zahVar.b;
        if (z5tVar2 != null) {
            return z5tVar2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return z5t.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return z5t.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return z5t.WARN;
        }
        return null;
    }

    public final Object l(Object obj) {
        Object objL;
        obj.getClass();
        if (!((zah) this.a.d).d) {
            if (CollectionsKt.O(d(obj), cbh.a()) || g(obj, cbh.d())) {
                return obj;
            }
            if (g(obj, cbh.f())) {
                Object objE = e(obj);
                ConcurrentHashMap concurrentHashMap = this.b;
                Object obj2 = concurrentHashMap.get(objE);
                if (obj2 != null) {
                    return obj2;
                }
                Iterator it = f(obj).iterator();
                do {
                    if (!it.hasNext()) {
                        objL = null;
                        break;
                    }
                    objL = l(it.next());
                } while (objL == null);
                if (objL != null) {
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(objE, objL);
                    return objPutIfAbsent == null ? objL : objPutIfAbsent;
                }
            }
        }
        return null;
    }
}
