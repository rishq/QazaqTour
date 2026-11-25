package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qt5 extends vbh {
    public static qt5 g;
    public static final Map h;

    static {
        pt5 pt5Var = new pt5();
        pt5Var.put(461L, "FIREPERF_AUTOPUSH");
        pt5Var.put(462L, "FIREPERF");
        pt5Var.put(675L, "FIREPERF_INTERNAL_LOW");
        pt5Var.put(676L, "FIREPERF_INTERNAL_HIGH");
        h = Collections.unmodifiableMap(pt5Var);
    }

    @Override // defpackage.vbh
    public final String C() {
        return "com.google.firebase.perf.LogSourceName";
    }
}
