package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uw60 {
    public static final qm60 a;
    public static final qm60 b;
    public static final qm60 c;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        a = rc2Var.s("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        b = rc2Var.s("measurement.defensively_copy_bundles_validate_default_params", true);
        c = rc2Var.s("measurement.set_default_event_parameters_with_backfill.service", false);
    }
}
