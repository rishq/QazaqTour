package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mw60 {
    public static final qm60 a;
    public static final qm60 b;
    public static final qm60 c;
    public static final qm60 d;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        a = rc2Var.s("measurement.consent.stop_reset_on_storage_denied.client", true);
        b = rc2Var.s("measurement.consent.stop_reset_on_storage_denied.service", true);
        c = rc2Var.s("measurement.consent.scrub_audience_data_analytics_consent", true);
        d = rc2Var.s("measurement.consent.fix_first_open_count_from_snapshot", true);
    }
}
