package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class q5r {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(n5r.DEFAULT, 0);
        map.put(n5r.VERY_LOW, 1);
        map.put(n5r.HIGHEST, 2);
        for (n5r n5rVar : map.keySet()) {
            a.append(((Integer) b.get(n5rVar)).intValue(), n5rVar);
        }
    }

    public static int a(n5r n5rVar) {
        Integer num = (Integer) b.get(n5rVar);
        if (num != null) {
            return num.intValue();
        }
        qfu.h(n5rVar, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static n5r b(int i) {
        n5r n5rVar = (n5r) a.get(i);
        if (n5rVar != null) {
            return n5rVar;
        }
        k530.l(fbu.f(i, "Unknown Priority for value "));
        return null;
    }
}
