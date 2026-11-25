package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class o7b {
    public static final List a = Collections.unmodifiableList(Arrays.asList(Double.valueOf(0.0d), Double.valueOf(5.0d), Double.valueOf(10.0d), Double.valueOf(25.0d), Double.valueOf(50.0d), Double.valueOf(75.0d), Double.valueOf(100.0d), Double.valueOf(250.0d), Double.valueOf(500.0d), Double.valueOf(750.0d), Double.valueOf(1000.0d), Double.valueOf(2500.0d), Double.valueOf(5000.0d), Double.valueOf(7500.0d), Double.valueOf(10000.0d)));

    public static double[] a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Double.isNaN(((Double) it.next()).doubleValue())) {
                k530.l("invalid bucket boundary: NaN");
                return null;
            }
        }
        for (int i = 1; i < list.size(); i++) {
            int i2 = i - 1;
            if (((Double) list.get(i2)).doubleValue() >= ((Double) list.get(i)).doubleValue()) {
                StringBuilder sb = new StringBuilder("Bucket boundaries must be in increasing order: ");
                sb.append(list.get(i2));
                ea20.m(sb, " >= ", list.get(i));
                return null;
            }
        }
        if (!list.isEmpty()) {
            if (((Double) list.get(0)).doubleValue() == Double.NEGATIVE_INFINITY) {
                k530.l("invalid bucket boundary: -Inf");
                return null;
            }
            if (((Double) list.get(list.size() - 1)).doubleValue() == Double.POSITIVE_INFINITY) {
                k530.l("invalid bucket boundary: +Inf");
                return null;
            }
        }
        return list.stream().mapToDouble(new n7b()).toArray();
    }
}
