package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rz60 {
    public static final qm60 a;
    public static final qm60 b;
    public static final qm60 c;
    public static final qm60 d;
    public static final qm60 e;
    public static final qm60 f;
    public static final qm60 g;
    public static final qm60 h;
    public static final qm60 i;
    public static final qm60 j;
    public static final qm60 k;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        a = rc2Var.s("measurement.rb.attribution.ad_campaign_info", false);
        b = rc2Var.s("measurement.rb.attribution.client.bundle_on_backgrounded", true);
        c = rc2Var.s("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        d = rc2Var.s("measurement.rb.attribution.client2", true);
        rc2Var.s("measurement.rb.attribution.dma_fix", true);
        e = rc2Var.s("measurement.rb.attribution.followup1.service", false);
        rc2Var.s("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f = rc2Var.s("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        g = rc2Var.s("measurement.rb.attribution.retry_disposition", false);
        h = rc2Var.s("measurement.rb.attribution.service", true);
        i = rc2Var.s("measurement.rb.attribution.enable_trigger_redaction", true);
        j = rc2Var.s("measurement.rb.attribution.uuid_generation", true);
        rc2Var.q(0L, "measurement.id.rb.attribution.retry_disposition");
        k = rc2Var.s("measurement.rb.attribution.improved_retry", true);
    }
}
