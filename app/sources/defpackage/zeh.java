package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zeh {
    public final p510 a;
    public final ArrayList b;
    public final double c;

    public zeh(ArrayList arrayList) {
        int size;
        double d;
        if (arrayList.size() < 2) {
            k530.l("polyline must have at least 2 points");
            throw null;
        }
        Iterator it = arrayList.iterator();
        double d2 = 0.0d;
        while (it.hasNext()) {
            d2 += ((pig) it.next()).b;
        }
        this.c = Math.cos(((d2 / ((double) arrayList.size())) * 3.141592653589793d) / 180.0d);
        int i = 1;
        ArrayList arrayList2 = new ArrayList(arrayList.size() - 1);
        int size2 = arrayList.size() - 1;
        int i2 = 0;
        while (i2 < size2) {
            int i3 = i2 + 1;
            arrayList2.add(new yeh(((pig) arrayList.get(i2)).b, ((pig) arrayList.get(i2)).c, ((pig) arrayList.get(i3)).b, ((pig) arrayList.get(i3)).c, ((pig) arrayList.get(i2)).a, ((pig) arrayList.get(i3)).a));
            i2 = i3;
            i = i;
        }
        int i4 = i;
        this.b = arrayList2;
        Iterator it2 = arrayList2.iterator();
        it2.getClass();
        double dSqrt = 0.0d;
        while (it2.hasNext()) {
            Object next = it2.next();
            next.getClass();
            yeh yehVar = (yeh) next;
            double d3 = (yehVar.d - yehVar.b) * this.c;
            double d4 = yehVar.c - yehVar.a;
            dSqrt += Math.sqrt((d4 * d4) + (d3 * d3));
        }
        double d5 = 8.98311174991017E-6d;
        double dCeil = Math.ceil(dSqrt / 8.98311174991017E-6d);
        if (Math.abs(dCeil) <= Double.MAX_VALUE) {
            size = arrayList2.size() + ((int) dCeil) + 1;
        } else {
            size = arrayList2.size() + 1;
        }
        ArrayList arrayList3 = new ArrayList(size);
        Iterator it3 = arrayList2.iterator();
        int i5 = 0;
        while (it3.hasNext()) {
            int i6 = i5 + 1;
            yeh yehVar2 = (yeh) it3.next();
            double d6 = yehVar2.d;
            double d7 = yehVar2.a;
            double d8 = yehVar2.c;
            double d9 = d5;
            double d10 = yehVar2.b;
            ArrayList arrayList4 = arrayList2;
            Iterator it4 = it3;
            double d11 = (d6 - d10) * this.c;
            double d12 = d8 - d7;
            int iMax = Math.max(i4, (int) Math.ceil(Math.sqrt((d12 * d12) + (d11 * d11)) / d9));
            if (iMax >= 0) {
                int i7 = 0;
                while (true) {
                    if (i7 != 0 || i5 <= 0) {
                        d = d10;
                        double d13 = ((double) i7) / ((double) iMax);
                        double d14 = (d12 * d13) + d7;
                        double dA = phd.a(yehVar2.d, d, d13, d);
                        ArrayList arrayListL = iz4.l(Integer.valueOf(i5));
                        if (i7 == 0 && i5 > 0) {
                            arrayListL.add(0, Integer.valueOf(i5 - 1));
                        }
                        if (i7 == iMax) {
                            i4 = 1;
                            if (i5 < arrayList4.size() - 1) {
                                arrayListL.add(Integer.valueOf(i6));
                            }
                        } else {
                            i4 = 1;
                        }
                        arrayList3.add(new veh(dA * this.c, d14, d14, dA, arrayListL));
                    } else {
                        d = d10;
                        i4 = 1;
                    }
                    if (i7 != iMax) {
                        i7++;
                        d10 = d;
                    }
                }
            } else {
                i4 = 1;
            }
            it3 = it4;
            i5 = i6;
            d5 = d9;
            arrayList2 = arrayList4;
        }
        this.a = z0v.x(0, arrayList3);
    }
}
