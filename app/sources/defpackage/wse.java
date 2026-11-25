package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wse {
    public static double a(tfg tfgVar) {
        double dC0;
        Iterator it = tfgVar.b.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            double[][] dArr = ((cuq) it.next()).a;
            if (dArr.length < 2) {
                dC0 = 0.0d;
            } else {
                ArrayList arrayList = new ArrayList(dArr.length);
                for (double[] dArr2 : dArr) {
                    arrayList.add(new l010(dArr2[fg9.LATITUDE.ordinal()], dArr2[fg9.LONGITUDE.ordinal()]));
                }
                dC0 = CollectionsKt.C0(CollectionsKt.S0(arrayList, new m1e((byte) 27)));
            }
            d += dC0;
        }
        return d;
    }
}
