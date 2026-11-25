package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d5x implements ycl {
    public final /* synthetic */ float a;

    public d5x(float f) {
        this.a = f;
    }

    @Override // defpackage.ycl
    public final nok b(ook ookVar, List list, long j) {
        Integer numValueOf;
        int iH;
        int i;
        int iG;
        ArrayList arrayList = (ArrayList) list;
        List list2 = (List) arrayList.get(0);
        List list3 = (List) arrayList.get(1);
        List list4 = (List) arrayList.get(2);
        int iN = ookVar.N(this.a);
        List list5 = list3;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
        Iterator it = list5.iterator();
        while (it.hasNext()) {
            arrayList2.add(((znk) it.next()).S(e96.b(0, b96.h(j), 0, 0, 13)));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            numValueOf = Integer.valueOf(((jdq) it2.next()).b);
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((jdq) it2.next()).b);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        if (b96.d(j)) {
            iH = (b96.h(j) - iIntValue) - iN;
            if (iH < 0) {
                iH = 0;
            }
        } else {
            iH = Integer.MAX_VALUE;
        }
        List list6 = list4;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list6));
        Iterator it3 = list6.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((znk) it3.next()).S(e96.b(0, iH, 0, 0, 13)));
            arrayList2 = arrayList2;
        }
        Integer num = null;
        Iterator it4 = arrayList2.iterator();
        Iterator it5 = arrayList3.iterator();
        ArrayList arrayList4 = new ArrayList(Math.min(jz4.q(10, arrayList2), jz4.q(10, arrayList3)));
        while (it4.hasNext() && it5.hasNext()) {
            arrayList4.add(Integer.valueOf(Math.max(swi.B((jdq) it4.next()), swi.B((jdq) it5.next()))));
        }
        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
        int i2 = 0;
        for (Object obj : arrayList4) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            int iIntValue2 = ((Number) obj).intValue();
            arrayList5.add(Integer.valueOf(Math.max((iIntValue2 - swi.B((jdq) arrayList2.get(i2))) + ((jdq) arrayList2.get(i2)).c, (iIntValue2 - swi.B((jdq) arrayList3.get(i2))) + ((jdq) arrayList3.get(i2)).c)));
            i2 = i3;
        }
        if (b96.c(j)) {
            int iG2 = (b96.g(j) - CollectionsKt.D0(arrayList5)) / (arrayList5.size() + 1);
            if (iG2 < 0) {
                iG2 = 0;
            }
            i = iG2;
        } else {
            i = 0;
        }
        int size = ((arrayList5.size() + 1) * i) + CollectionsKt.D0(arrayList5);
        if (b96.d(j)) {
            iG = b96.h(j);
        } else {
            Iterator it6 = arrayList3.iterator();
            if (it6.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((jdq) it6.next()).b);
                while (it6.hasNext()) {
                    Integer numValueOf4 = Integer.valueOf(((jdq) it6.next()).b);
                    if (numValueOf3.compareTo(numValueOf4) < 0) {
                        numValueOf3 = numValueOf4;
                    }
                }
                num = numValueOf3;
            }
            iG = e96.g(iIntValue + iN + (num != null ? num.intValue() : 0), j);
        }
        List<znk> list7 = list2;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, list7));
        for (znk znkVar : list7) {
            if (iG < 0) {
                img.a("width must be >= 0");
            }
            int i4 = i;
            arrayList6.add(znkVar.S(e96.h(iG, iG, 0, Integer.MAX_VALUE)));
            i = i4;
        }
        return ook.w0(ookVar, iG, e96.f(size, j), new x2i(i, arrayList5, arrayList4, arrayList2, arrayList3, arrayList6, iG));
    }
}
