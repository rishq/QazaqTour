package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nt5 extends vbh {
    public static nt5 g;

    public static synchronized nt5 k0() {
        nt5 nt5Var;
        nt5Var = g;
        if (nt5Var == null) {
            nt5Var = new nt5();
            g = nt5Var;
        }
        return nt5Var;
    }

    @Override // defpackage.vbh
    public final String C() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // defpackage.vbh
    public final String J() {
        return "experiment_app_start_ttid";
    }
}
