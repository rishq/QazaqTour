package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h59 implements Function0 {
    public final /* synthetic */ byte b;
    public final w59 c;

    public /* synthetic */ h59(w59 w59Var, byte b) {
        this.b = b;
        this.c = w59Var;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fd  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        eh8 eh8VarH;
        Class<?> clsS;
        fvc fvcVar;
        byte b = this.b;
        w59 w59Var = this.c;
        switch (b) {
            case 0:
                jn4 jn4Var = peu.a;
                ekr ekrVarI = w59Var.I();
                cfh cfhVar = w59Var.i;
                hvo hvoVarB = peu.b(ekrVarI);
                if (!(hvoVarB instanceof zch)) {
                    if (hvoVarB instanceof xch) {
                        return ((xch) hvoVarB).l;
                    }
                    if ((hvoVarB instanceof ych) || (hvoVarB instanceof adh)) {
                        return null;
                    }
                    k530.a();
                    return null;
                }
                zch zchVar = (zch) hvoVarB;
                emr emrVar = zchVar.m;
                z79 z79Var = zchVar.l;
                z5c z5cVar = odh.a;
                jch jchVarB = odh.b(emrVar, zchVar.o, zchVar.p, true);
                if (jchVarB == null) {
                    return null;
                }
                if (z79Var.b() != ew3.FAKE_OVERRIDE) {
                    eh8 eh8VarH2 = z79Var.h();
                    if (eh8VarH2 == null) {
                        doj.a(1);
                        throw null;
                    }
                    if (w69.l(eh8VarH2)) {
                        eh8 eh8VarH3 = eh8VarH2.h();
                        if (w69.m(eh8VarH3, ln4.CLASS) || w69.m(eh8VarH3, ln4.ENUM_CLASS)) {
                            x9l x9lVar = (x9l) eh8VarH2;
                            LinkedHashSet linkedHashSet = sc5.a;
                            if (w69.l(x9lVar)) {
                                LinkedHashSet linkedHashSet2 = sc5.a;
                                jn4 jn4VarF = y69.f(x9lVar);
                                if (CollectionsKt.O(jn4VarF != null ? jn4VarF.e() : null, linkedHashSet2)) {
                                    if (w69.l(z79Var.h())) {
                                        fvcVar = z79Var.A;
                                        if (!((fvcVar == null && fvcVar.getAnnotations().u0(abh.a)) ? true : z79Var.getAnnotations().u0(abh.a))) {
                                            if (odh.d(emrVar)) {
                                                eh8VarH = z79Var.h();
                                                if (eh8VarH instanceof x9l) {
                                                    clsS = xa20.q((x9l) eh8VarH);
                                                } else {
                                                    clsS = cfhVar.s();
                                                }
                                            }
                                        }
                                    } else if (odh.d(emrVar)) {
                                        eh8VarH = z79Var.h();
                                        if (eh8VarH instanceof x9l) {
                                            clsS = xa20.q((x9l) eh8VarH);
                                        } else {
                                            clsS = cfhVar.s();
                                        }
                                    }
                                }
                            }
                        } else if (w69.l(z79Var.h())) {
                            fvcVar = z79Var.A;
                            if (!((fvcVar == null && fvcVar.getAnnotations().u0(abh.a)) ? true : z79Var.getAnnotations().u0(abh.a))) {
                                if (odh.d(emrVar)) {
                                    eh8VarH = z79Var.h();
                                    if (eh8VarH instanceof x9l) {
                                        clsS = xa20.q((x9l) eh8VarH);
                                    } else {
                                        clsS = cfhVar.s();
                                    }
                                }
                            }
                        } else if (odh.d(emrVar)) {
                            eh8VarH = z79Var.h();
                            if (eh8VarH instanceof x9l) {
                                clsS = xa20.q((x9l) eh8VarH);
                            } else {
                                clsS = cfhVar.s();
                            }
                        }
                    } else if (w69.l(z79Var.h())) {
                        fvcVar = z79Var.A;
                        if (!((fvcVar == null && fvcVar.getAnnotations().u0(abh.a)) ? true : z79Var.getAnnotations().u0(abh.a))) {
                            if (odh.d(emrVar)) {
                                eh8VarH = z79Var.h();
                                if (eh8VarH instanceof x9l) {
                                    clsS = xa20.q((x9l) eh8VarH);
                                } else {
                                    clsS = cfhVar.s();
                                }
                            }
                        }
                    } else if (odh.d(emrVar)) {
                        eh8VarH = z79Var.h();
                        if (eh8VarH instanceof x9l) {
                            clsS = xa20.q((x9l) eh8VarH);
                        } else {
                            clsS = cfhVar.s();
                        }
                    }
                    clsS = cfhVar.s().getEnclosingClass();
                } else if (odh.d(emrVar)) {
                    clsS = cfhVar.s().getEnclosingClass();
                } else {
                    eh8VarH = z79Var.h();
                    if (eh8VarH instanceof x9l) {
                        clsS = xa20.q((x9l) eh8VarH);
                    } else {
                        clsS = cfhVar.s();
                    }
                }
                if (clsS == null) {
                    return null;
                }
                try {
                    return clsS.getDeclaredField(jchVarB.w);
                } catch (NoSuchFieldException unused) {
                    return null;
                }
            case 1:
                cfh cfhVar2 = w59Var.i;
                String str = w59Var.j;
                String str2 = w59Var.k;
                cfhVar2.getClass();
                str.getClass();
                str2.getClass();
                alk alkVarE = cfh.b.e(str2);
                if (alkVarE != null) {
                    String str3 = (String) alkVarE.b().get(1);
                    ekr ekrVarR = cfhVar2.R(Integer.parseInt(str3));
                    if (ekrVarR != null) {
                        return ekrVarR;
                    }
                    StringBuilder sbU = u.u("Local property #", str3, " not found in ");
                    sbU.append(cfhVar2.s());
                    throw new zo6(sbU.toString());
                }
                Collection collectionU = cfhVar2.U(ckl.e(str));
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionU) {
                    if (Intrinsics.f(peu.b((ekr) obj).q(), str2)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sbW = rr4.w("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
                    sbW.append(cfhVar2);
                    throw new zo6(sbW.toString());
                }
                if (arrayList.size() == 1) {
                    return (ekr) CollectionsKt.x0(arrayList);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList) {
                    zt8 visibility = ((ekr) obj2).getVisibility();
                    Object arrayList2 = linkedHashMap.get(visibility);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(visibility, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                TreeMap treeMap = new TreeMap(new lff((byte) 10));
                treeMap.putAll(linkedHashMap);
                Collection collectionValues = treeMap.values();
                collectionValues.getClass();
                List list = (List) CollectionsKt.c0(collectionValues);
                if (list.size() == 1) {
                    return (ekr) CollectionsKt.U(list);
                }
                String strB0 = CollectionsKt.b0(cfhVar2.U(ckl.e(str)), "\n", null, null, x4h.h, 30);
                StringBuilder sbW2 = rr4.w("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
                sbW2.append(cfhVar2);
                sbW2.append(CoreConstants.COLON_CHAR);
                sbW2.append(strB0.length() == 0 ? " no members found" : "\n".concat(strB0));
                throw new zo6(sbW2.toString());
            default:
                return w59Var.v().getReturnType();
        }
    }
}
