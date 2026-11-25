package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w2a {
    public static tfg a(b1l b1lVar, vok vokVar) {
        double dB;
        double dB2;
        b1lVar.getClass();
        vokVar.getClass();
        ArrayList arrayList = new ArrayList();
        int iD = b1lVar.d() / 250;
        int i = 1;
        if (iD < 1) {
            iD = 1;
        }
        int i2 = 0;
        boolean z = iD > 1;
        Iterator it = b1lVar.c.iterator();
        while (it.hasNext()) {
            z0l z0lVar = (z0l) it.next();
            boolean zB = z0lVar.b();
            List list = z0lVar.a;
            if (zB) {
                ArrayList arrayList2 = new ArrayList();
                a aVarK = ixr.k(iD, ixr.l(i2, list.size() - i));
                int i3 = aVarK.b;
                int i4 = aVarK.c;
                int i5 = aVarK.d;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        y0l y0lVar = (y0l) list.get(i3);
                        if (z) {
                            vie vieVar = y0lVar.a;
                            y0l y0lVar2 = (y0l) CollectionsKt.W(i3 - iD, list);
                            dB2 = b(vieVar, y0lVar2 != null ? y0lVar2.a : null);
                        } else {
                            dB2 = y0lVar.c;
                        }
                        double d = y0lVar.b;
                        vie vieVar2 = y0lVar.a;
                        n3l n3lVar = vieVar2.d;
                        arrayList2.add(new t2a(d, n3lVar != null ? n3lVar.a : 0.0d, dB2, vokVar, new lcw(vieVar2.b, vieVar2.c), null));
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                        it = it;
                    }
                } else {
                    it = it;
                }
                y0l y0lVar3 = (y0l) CollectionsKt.f0(list);
                if (y0lVar3 != null) {
                    vie vieVar3 = y0lVar3.a;
                    if (z) {
                        t2a t2aVar = (t2a) CollectionsKt.f0(arrayList2);
                        dB = b(vieVar3, t2aVar != null ? (vie) t2aVar.i.getValue() : null);
                    } else {
                        dB = y0lVar3.c;
                    }
                    double d2 = dB;
                    double d3 = y0lVar3.b;
                    n3l n3lVar2 = vieVar3.d;
                    arrayList2.add(new t2a(d3, n3lVar2 != null ? n3lVar2.a : 0.0d, d2, vokVar, new lcw(vieVar3.b, vieVar3.c), null));
                }
                arrayList.add(isg.c0(arrayList2));
            } else {
                arrayList.add(isg.c0(y9a.b));
                it = it;
            }
            it = it;
            i = 1;
            i2 = 0;
        }
        return isg.c0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    public static double b(vie vieVar, vie vieVar2) {
        double d;
        if (vieVar2 != null) {
            n3l n3lVar = vieVar2.d;
            if (n3lVar == null) {
                d = 0.0d;
            } else {
                n3l n3lVar2 = vieVar.d;
                n3l n3lVar3 = n3lVar2 != null ? new n3l(n3lVar2.a - n3lVar.a) : null;
                if (n3lVar3 != null) {
                    d = n3lVar3.a;
                } else {
                    d = 0.0d;
                }
            }
            double dB = vieVar.b(vieVar2) / 0.001d;
            if (dB > 0.0d) {
                return (d * 100.0d) / dB;
            }
        }
        return 0.0d;
    }
}
