package defpackage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class gbw implements Function1 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ gbw(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c410 c410VarB;
        agr agrVar;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                fw3 fw3Var = (fw3) obj;
                fw3Var.getClass();
                vmh type = ((lc20) fw3Var.x().get(((lc20) obj2).h)).getType();
                type.getClass();
                return type;
            case 1:
                s39 s39Var = (s39) obj2;
                b410 b410Var = (b410) obj;
                t310 t310Var = b410Var.a;
                z6h z6hVar = b410Var.b;
                Set set = z6hVar.f;
                if (set != null && set.contains(t310Var.q0())) {
                    return s39Var.A(z6hVar);
                }
                vcw vcwVarH = t310Var.H();
                vcwVarH.getClass();
                LinkedHashSet<t310> linkedHashSet = new LinkedHashSet();
                z7j.E(vcwVarH, vcwVarH, linkedHashSet, set);
                int iA = rjk.a(jz4.q(10, linkedHashSet));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (t310 t310Var2 : linkedHashSet) {
                    if (set == null || !set.contains(t310Var2)) {
                        Set set2 = z6hVar.f;
                        c410VarB = pk5.B(t310Var2, z6hVar, s39Var, s39Var.C(t310Var2, z6h.a(z6hVar, null, false, set2 != null ? nuv.g(t310Var, set2) : luv.b(t310Var), null, 47)));
                    } else {
                        c410VarB = t410.l(t310Var2, z6hVar);
                    }
                    linkedHashMap.put(t310Var2.f(), c410VarB);
                }
                m410 m410Var = new m410(new s2x(linkedHashMap, (byte) 1));
                List upperBounds = t310Var.getUpperBounds();
                upperBounds.getClass();
                ptv ptvVarQ = s39Var.Q(m410Var, upperBounds, z6hVar);
                if (ptvVarQ.b.isEmpty()) {
                    return s39Var.A(z6hVar);
                }
                if (ptvVarQ.b.j == 1) {
                    return (vmh) CollectionsKt.w0(ptvVarQ);
                }
                k530.l("Should only be one computed upper bound if no need to intersect all bounds");
                return null;
            case 2:
                ((String) obj).getClass();
                return Integer.valueOf(((AtomicInteger) ((z930) obj2).d).getAndIncrement());
            case 3:
                vmh vmhVar = (vmh) obj2;
                ((z9l) obj).getClass();
                return vmhVar;
            default:
                c720 c720Var = (c720) obj;
                c720Var.getClass();
                ((v820) obj2).k.getClass();
                LocalDate localDateNow = LocalDate.now();
                localDateNow.getClass();
                ArrayList arrayList = c720Var.a;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((a720) it.next()).b));
                }
                List listA0 = CollectionsKt.A0(arrayList2);
                agr agrVar2 = new agr(localDateNow.getYear(), localDateNow.getMonthValue());
                if (listA0.isEmpty()) {
                    agrVar = agrVar2;
                } else {
                    int iIntValue = ((Number) CollectionsKt.U(listA0)).intValue();
                    ArrayList arrayListA = c720Var.a(iIntValue);
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayListA));
                    Iterator it2 = arrayListA.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Integer.valueOf(((a720) it2.next()).c));
                    }
                    Iterator it3 = arrayList3.iterator();
                    if (!it3.hasNext()) {
                        ea20.f();
                        return null;
                    }
                    int iIntValue2 = ((Number) it3.next()).intValue();
                    while (it3.hasNext()) {
                        int iIntValue3 = ((Number) it3.next()).intValue();
                        if (iIntValue2 > iIntValue3) {
                            iIntValue2 = iIntValue3;
                        }
                    }
                    agrVar = new agr(iIntValue, iIntValue2);
                }
                return new bgr(agrVar, agrVar2);
        }
    }
}
