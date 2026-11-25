package defpackage;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d4f implements c4f {
    public final ArrayList a;

    public d4f() {
        this.a = new ArrayList();
    }

    @Override // defpackage.c4f
    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, "UTF-8")}, 2)));
    }

    public void b(double d) {
        Double dValueOf = Double.valueOf(d);
        ArrayList arrayList = this.a;
        arrayList.add(dValueOf);
        int size = arrayList.size() - 60;
        if (size > 0) {
            arrayList.subList(0, size).clear();
        }
    }

    public double c() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Double.POSITIVE_INFINITY;
        }
        double dMax = Math.max(0.0d, Math.min(1.0d, 0.8d));
        List listA0 = CollectionsKt.A0(arrayList);
        return ((Number) listA0.get(Math.min(listA0.size() - 1, gmk.a(dMax * ((double) (listA0.size() - 1)))))).doubleValue();
    }

    public d4f(ArrayList arrayList) {
        this.a = arrayList;
    }
}
