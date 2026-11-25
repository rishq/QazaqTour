package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class qje {
    public static final vie a(double[] dArr) {
        if (dArr.length >= 2) {
            return new vie(dArr[1], dArr[0], dArr.length > 2 ? new n3l(dArr[2]) : null);
        }
        throw new IllegalStateException(("Unexpected size for GeoJSON coordinate array, size " + dArr.length).toString());
    }

    public static final ArrayList b(List list) {
        List<double[][]> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (double[][] dArr : list2) {
            ArrayList arrayList2 = new ArrayList(dArr.length);
            for (double[] dArr2 : dArr) {
                arrayList2.add(a(dArr2));
            }
            arrayList.add(new oje(arrayList2));
        }
        return arrayList;
    }

    public static final ArrayList c(List list) {
        if (list.size() != 1) {
            throw new IllegalStateException(("Polygon has " + list.size() + " coordinate arrays, expected 1").toString());
        }
        Object[] objArr = (Object[]) CollectionsKt.U(list);
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(a((double[]) obj));
        }
        return arrayList;
    }
}
