package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class o310 {
    public static final o310 a = new o310();

    public static ArrayList a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList<vcw> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            vcw vcwVar = (vcw) it.next();
            if (!arrayList.isEmpty()) {
                for (vcw vcwVar2 : arrayList) {
                    if (vcwVar2 != vcwVar) {
                        vcwVar2.getClass();
                        vcwVar.getClass();
                        if (((Boolean) function2.invoke(vcwVar2, vcwVar)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [t210] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, t210] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v16, types: [vcw] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, vcw, vmh] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final vcw b(ArrayList arrayList) {
        vcw vcwVarA;
        LinkedHashSet linkedHashSetY;
        arrayList.size();
        ArrayList<vcw> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vcw vcwVar = (vcw) it.next();
            if (vcwVar.c0() instanceof iyg) {
                Collection collectionC = vcwVar.c0().c();
                collectionC.getClass();
                Collection<vmh> collection = collectionC;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, collection));
                for (vmh vmhVar : collection) {
                    vmhVar.getClass();
                    vcw vcwVarO0 = bb20.O0(vmhVar);
                    if (vcwVar.d0()) {
                        vcwVarO0 = vcwVarO0.h0(true);
                    }
                    arrayList3.add(vcwVarO0);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(vcwVar);
            }
        }
        n310 n310VarCombine = n310.START;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            n310VarCombine = n310VarCombine.combine((od10) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (vcw vcwVarH0 : arrayList2) {
            if (n310VarCombine == n310.NOT_NULL) {
                if (vcwVarH0 instanceof r0n) {
                    r0n r0nVar = (r0n) vcwVarH0;
                    vcwVarH0 = new r0n(r0nVar.c, r0nVar.d, r0nVar.e, r0nVar.f, r0nVar.g, true);
                }
                vcwVarH0.getClass();
                vcw vcwVarG = vs5.g(vcwVarH0, false);
                vcwVarH0 = (vcwVarG == null && (vcwVarG = isg.M(vcwVarH0)) == null) ? vcwVarH0.h0(false) : vcwVarG;
            }
            linkedHashSet.add(vcwVarH0);
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((vcw) it3.next()).a0());
        }
        Iterator it4 = arrayList4.iterator();
        vcw vcwVar2 = null;
        if (!it4.hasNext()) {
            k530.o("Empty collection can't be reduced.");
            return null;
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            t210 t210Var = (t210) it4.next();
            next = (t210) next;
            next.getClass();
            z930 z930Var = t210.c;
            t210Var.getClass();
            if (!next.isEmpty() || !t210Var.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) z930Var.c).values();
                collectionValues.getClass();
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    ch1 ch1Var = (ch1) next.b.get(iIntValue);
                    ch1 ch1Var2 = (ch1) t210Var.b.get(iIntValue);
                    ch1 ch1VarC = ch1Var == null ? ch1Var2 != null ? ch1Var2.c(ch1Var) : null : ch1Var.c(ch1Var2);
                    if (ch1VarC != null) {
                        arrayList5.add(ch1VarC);
                    }
                }
                next = z930.i(arrayList5);
            }
        }
        t210 t210Var2 = (t210) next;
        if (linkedHashSet.size() == 1) {
            vcwVarA = (vcw) CollectionsKt.w0(linkedHashSet);
        } else {
            ArrayList arrayListA = a(linkedHashSet, new mtw(2, this, o310.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z", 0, (byte) 6));
            arrayListA.isEmpty();
            zug zugVar = zug.INTERSECTION_TYPE;
            if (!arrayListA.isEmpty()) {
                Iterator it6 = arrayListA.iterator();
                if (!it6.hasNext()) {
                    k530.o("Empty collection can't be reduced.");
                    return null;
                }
                ?? next2 = it6.next();
                while (it6.hasNext()) {
                    vcw vcwVar3 = (vcw) it6.next();
                    next2 = (vcw) next2;
                    if (next2 != 0 && vcwVar3 != null) {
                        y210 y210VarC0 = next2.c0();
                        y210 y210VarC1 = vcwVar3.c0();
                        boolean z = y210VarC0 instanceof bvg;
                        if (z && (y210VarC1 instanceof bvg)) {
                            LinkedHashSet linkedHashSet2 = ((bvg) y210VarC0).b;
                            LinkedHashSet linkedHashSet3 = ((bvg) y210VarC1).b;
                            int i = avg.a[zugVar.ordinal()];
                            if (i == 1) {
                                linkedHashSetY = CollectionsKt.Y(linkedHashSet2, linkedHashSet3);
                            } else {
                                if (i != 2) {
                                    k530.a();
                                    return null;
                                }
                                linkedHashSet2.getClass();
                                linkedHashSet3.getClass();
                                linkedHashSetY = CollectionsKt.P0(linkedHashSet2);
                                oz4.w(linkedHashSetY, linkedHashSet3);
                            }
                            bvg bvgVar = new bvg(linkedHashSetY);
                            t210.c.getClass();
                            t210 t210Var3 = t210.d;
                            t210Var3.getClass();
                            next2 = isg.a0(oua.a(gua.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), t210Var3, bvgVar, y9a.b, false);
                        } else if (z) {
                            if (((bvg) y210VarC0).b.contains(vcwVar3)) {
                                next2 = vcwVar3;
                            }
                        } else if (!(y210VarC1 instanceof bvg) || !((bvg) y210VarC1).b.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                vcwVar2 = (vcw) next2;
            }
            if (vcwVar2 != null) {
                vcwVarA = vcwVar2;
            } else {
                a1n.b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new mtw(2, z0n.b, b1n.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z", 0, (byte) 7));
                arrayListA2.isEmpty();
                vcwVarA = arrayListA2.size() < 2 ? (vcw) CollectionsKt.w0(arrayListA2) : new iyg(linkedHashSet).a();
            }
        }
        return vcwVarA.j0(t210Var2);
    }
}
