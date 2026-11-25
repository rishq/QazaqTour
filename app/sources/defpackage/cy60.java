package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cy60 {
    public static final qm60 a;
    public static final qm60 b;
    public static final qm60 c;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        rc2Var.s("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        a = rc2Var.s("measurement.audience.refresh_event_count_filters_timestamp", false);
        b = rc2Var.s("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        c = rc2Var.s("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }
}
