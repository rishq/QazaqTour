package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g0d {
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a A[SYNTHETIC] */
    public final List a(ArrayList arrayList, List list, double d, double d2) {
        g0d g0dVar;
        double d3;
        double d4;
        Iterator it;
        if (arrayList.isEmpty()) {
            return y9a.b;
        }
        List<gf00> listB0 = CollectionsKt.B0(arrayList, new ne6((Object) new ne6((Object) new ms7((byte) 20), (byte) 6), (byte) 7));
        ArrayList arrayList2 = new ArrayList();
        for (gf00 gf00Var : listB0) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                g0dVar = this;
                d3 = d;
                d4 = d2;
                if (arrayList2.isEmpty()) {
                    arrayList2.add(gf00Var);
                    break;
                    break;
                }
                it = arrayList2.iterator();
                do {
                    if (it.hasNext()) {
                        arrayList2.add(gf00Var);
                        break;
                        break;
                    }
                } while (!g0dVar.b((gf00) it.next(), gf00Var, d3, d4));
            } else {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        g0dVar = this;
                        d3 = d;
                        d4 = d2;
                        if (arrayList2.isEmpty()) {
                            arrayList2.add(gf00Var);
                            break;
                        }
                        it = arrayList2.iterator();
                        do {
                            if (it.hasNext()) {
                                arrayList2.add(gf00Var);
                                break;
                                break;
                            }
                        } while (!g0dVar.b((gf00) it.next(), gf00Var, d3, d4));
                    } else {
                        g0dVar = this;
                        d3 = d;
                        d4 = d2;
                        if (!g0dVar.b((gf00) it2.next(), gf00Var, d3, d4)) {
                            this = g0dVar;
                            d = d3;
                            d2 = d4;
                        }
                    }
                }
            }
            this = g0dVar;
            d = d3;
            d2 = d4;
        }
        return arrayList2;
    }

    public final boolean b(gf00 gf00Var, gf00 gf00Var2, double d, double d2) {
        int i;
        c9k c9kVar = gf00Var.i;
        int[] iArr = f0d.a;
        int i2 = iArr[c9kVar.ordinal()];
        int i3 = 10;
        if (i2 != 1) {
            i = (i2 == 2 || i2 == 3) ? 20 : 19;
        } else {
            i = 10;
        }
        int i4 = iArr[gf00Var2.i.ordinal()];
        if (i4 != 1) {
            i3 = (i4 == 2 || i4 == 3) ? 20 : 19;
        }
        vie vieVarB = gf00Var.b();
        double d3 = vieVarB.b;
        vie vieVarC = vieVarB.c(((double) i) * fik.b(d3, d3, d2), d);
        vie vieVarB2 = gf00Var2.b();
        double d4 = vieVarB2.b;
        vie vieVarC2 = vieVarB2.c(((double) i3) * fik.b(d4, d4, d2), d);
        return vieVarC.b(vieVarC2) < (fik.b(vieVarC.b, vieVarC2.b, d2) / 1000.0d) * ((double) ((i + i3) + 14));
    }
}
