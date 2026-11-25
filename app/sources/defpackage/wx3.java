package defpackage;

import java.util.Comparator;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wx3 implements Comparator {
    public final /* synthetic */ double b;

    public wx3(double d) {
        this.b = d;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3 = ((x3h) ((IndexedValue) obj).b).c;
        obj3.getClass();
        double dDoubleValue = ((Double) obj3).doubleValue();
        double d = this.b;
        Double dValueOf = Double.valueOf(Math.abs(d - dDoubleValue));
        Object obj4 = ((x3h) ((IndexedValue) obj2).b).c;
        obj4.getClass();
        return dValueOf.compareTo(Double.valueOf(Math.abs(d - ((Double) obj4).doubleValue())));
    }
}
